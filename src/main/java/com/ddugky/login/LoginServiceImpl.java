package com.ddugky.login;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.ddugky.Entity.MstUserEntity;
import com.ddugky.Entity.MstUserRepository;
import com.ddugky.Entity.SaltPasswordEntity;
import com.ddugky.Entity.SaltPasswordRepository;
import com.ddugky.SecurtiyConfig.JwtHelper.AuthenticatedUser;
import com.ddugky.SecurtiyConfig.JwtHelper.HandledException;
import com.ddugky.helper.MyConstant;

@Service
public class LoginServiceImpl implements UserDetailsService {

	@Autowired
	LoginRepository loginRepo;

	@Autowired
	MstUserRepository userRepo;
	
	@Autowired
	SaltPasswordRepository saltrepo;

	@Override
	public UserDetails loadUserByUsername(String loginId) {
		boolean enabled = false; // user active/BLock
		boolean accountNonExpired = true;
		boolean credentialNonExpired = true;
		boolean accountNonLocked = true;

		try {

			Object[] user = null;

			List<Object[]> optionalUser = loginRepo.getUserbyLoginId(loginId.toUpperCase());

			if (optionalUser == null || optionalUser.size() == 0) {
				throw new HandledException(HttpStatus.NOT_FOUND, "Invalid user/password");
			} else {

				user = optionalUser.get(0);

				if (user[3] != null && user[3].toString().equals(MyConstant.BLOCKED)) {
					enabled = false;
				} else if (user[3] != null && user[3].toString().equals(MyConstant.NOT_AUTHORIZED)) {
					throw new HandledException(HttpStatus.UNAUTHORIZED,
							"User is not authorized. Contact to Administrator");
				} else {
					enabled = true;
				}

				if (user[4] != null && user[4].toString().equals(MyConstant.LOCKED)) {
					accountNonLocked = false;
				} else {
					accountNonLocked = true;
				}

				if (user[5] != null) {
					long pwdDiffDays = (new Date().getTime()
							- new SimpleDateFormat("yyyy-MM-dd").parse(user[7].toString()).getTime())
							/ (24 * 60 * 60 * 1000);

					if (pwdDiffDays > MyConstant.MAX_PASSWORD_EXPIRATION_DAYS) {
						credentialNonExpired = false;
					} else {
						credentialNonExpired = true;
					}
				} else {
					credentialNonExpired = true;
				}

				return new AuthenticatedUser(user[0].toString(), user[1].toString(), user[2].toString(),
						accountNonExpired, accountNonLocked, credentialNonExpired, enabled, user[6].toString());
			}

		} catch (BadCredentialsException e) {
			e.printStackTrace();
			throw new BadCredentialsException("Invalid user name/ Password");
		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}

	}

	public void updateLoginStatus(String loginId) {

		loginRepo.updateLoginStatus(loginId);

	}

	public List<Map<String, Object>> getUserAssignLevels(String loginId) {
		List<Map<String, Object>> levelList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> lvlList = loginRepo.getUserAssignedLevels(loginId);
			if (lvlList != null && lvlList.size() != 0) {

				levelList = lvlList.stream().map(l -> {
					Map<String, Object> m = new HashMap<String, Object>();
					m.put("levelCd", l[0].toString());
					m.put("levelName", l[1].toString());
					return m;
				}).collect(Collectors.toList());
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return levelList;

	}

	public List<String[]> getUserBasicDetails(String loginId) {
		List<String[]> userBasicDetails = loginRepo.getUserBasicDetails(loginId);
		return userBasicDetails;

	}

	public void loginSucceeded(MstUserEntity user) {
		user.setLoginAttempt(0);
		user.setLoginStatus(MyConstant.LOGGED);
		user.setLastSuccessAttemptOn(Timestamp.from(Instant.now()));
		userRepo.save(user);

	}

	public void loginFailed(MstUserEntity user) {

		int attempts = user.getLoginAttempt() + 1;
		user.setLoginAttempt(attempts);

		if (attempts >= MyConstant.MAX_LOGIN_ATTEMPT) {
			user.setLoginStatus(MyConstant.LOCKED);
			user.setLastFailureAttemptOn(Timestamp.from(Instant.now()));
		}

		userRepo.save(user);
	}

	public boolean isLocked(MstUserEntity user) {

		if (user.getLoginStatus().equals(MyConstant.LOCKED)) {

			if (user.getLastFailureAttemptOn() == null)
				return true;
			Date lockTime = user.getLastFailureAttemptOn();
			LocalDateTime localDateTime = lockTime.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
			LocalDateTime unlockTime = localDateTime.plusMinutes(MyConstant.MAX_ACCOUNT_LOCKED_MINUTES);

			if (LocalDateTime.now().isAfter(unlockTime)) {

				user.setLoginStatus(MyConstant.ACTIVE);
				user.setLoginAttempt(0);
				user.setLastFailureAttemptOn(null);
				userRepo.save(user);

				return false;
			}

			return true;
		}

		return false;
	}

	private final Map<String, Attempt> attempts = new ConcurrentHashMap<>();

	public boolean isBlocked(String key) {

		Attempt attempt = attempts.getOrDefault(key, new Attempt());

		if (attempt.getTimestamp().plusSeconds(5).isBefore(LocalDateTime.now())) {
			attempts.remove(key);
			return false;
		}

		return attempt.getCount() >= MyConstant.MAX_ATTEMPT_PER_MINUTE;
	}

	public void registerAttempt(String key) {

		Attempt attempt = attempts.getOrDefault(key, new Attempt());

		if (attempt.getTimestamp().plusSeconds(5).isBefore(LocalDateTime.now())) {
			attempt = new Attempt();
		}

		attempt.increment();
		attempts.put(key, attempt);
	}

	static class Attempt {
		private int count = 0;
		private LocalDateTime timestamp = LocalDateTime.now();

		void increment() {
			count++;
		}

		int getCount() {
			return count;
		}

		LocalDateTime getTimestamp() {
			return timestamp;
		}
	}

	public String generateNonce(String username) {
		String nonce = UUID.randomUUID().toString();
		SaltPasswordEntity instance = saltrepo.getById(username);
		
		if(instance == null) {
			SaltPasswordEntity obj = new SaltPasswordEntity();
			obj.setNonce(nonce);
			obj.setLoginId(username);
			saltrepo.save(obj);
			
		}else {
			instance.setNonce(nonce);
			saltrepo.save(instance);
		}		
		
		return nonce;
	}
}
