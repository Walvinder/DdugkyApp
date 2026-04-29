package com.ddugky.login;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ddugky.Entity.MstUserEntity;
import com.ddugky.Entity.MstUserRepository;
import com.ddugky.Entity.SaltPasswordRepository;
import com.ddugky.SecurtiyConfig.EncryptionUtil;
import com.ddugky.SecurtiyConfig.JwtHelper.AuthenticatedUser;
import com.ddugky.SecurtiyConfig.JwtHelper.HandledException;
import com.ddugky.SecurtiyConfig.JwtHelper.JwtHelper;
import com.ddugky.helper.MyConstant;
import com.ddugky.helper.Response;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/ddugkyapp")
public class LoginController {

	@Autowired
	private UserDetailsService userDetailsService;

	@Autowired
	private AuthenticationManager authManager;

	@Autowired
	private JwtHelper jwtHelper;

	@Autowired
	LoginServiceImpl loginServiceimpl;

	@Autowired
	LoginRepository repo;

	@Autowired
	EncryptionUtil enc;

	@Autowired
	MstUserRepository userRepo;

	@Autowired
	DdugkyDeviceDetailsRepository deviceRepo;

	@Autowired
    private TokenBlacklistService blacklistService;
	
	@Autowired
	SaltPasswordRepository saltrepo;
	
	
	@PostMapping("/get-nonce")
    public ResponseEntity<?> getNonce(@RequestBody Map<String, String> body) throws NoSuchAlgorithmException {
		LoginResponseDto response = new LoginResponseDto();
        String username = body.get("loginId");
        String nonce= "";
        boolean userFlag = repo.checkLoginId(username);
        if(userFlag) {
        	
        	nonce = loginServiceimpl.generateNonce(username);
        	response.setNonce(nonce);
            response.setResponseCode(HttpStatus.OK.value());
            response.setResponseDesc(HttpStatus.OK.name());
            
            String str = saltrepo.getNonceByLogin(username);
			String userPassword = userRepo.getPasswordById(username);
			String saltPassword = str + userPassword;
			String hashSaltPassword = hash(saltPassword);
			System.out.println("Password: " +hashSaltPassword);
            
        }else {
        	
            response.setResponseCode(HttpStatus.NOT_FOUND.value());
            response.setResponseDesc("Invalid user Id.");
        }

       
        return new ResponseEntity<LoginResponseDto>(response, HttpStatus.OK);
    }
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequest request) throws Exception {

		AuthenticatedUser auth = null;
		LoginResponseDto response = new LoginResponseDto(); // Main response On Login Request
		UserBasicInfoDetails userInfo = new UserBasicInfoDetails(); // User Basic Details
		TokenPayload payload = new TokenPayload();
		List<Map<String, Object>> levelList = new ArrayList<Map<String, Object>>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());

		String userId = "DDUGKYUSER";
		String password = "Test#123";
		String passwordHash = hash(password);

		boolean appStatusFlag = repo.appVersionStatus(request.getAppVersion());
		if (appStatusFlag) {
			// Getting Device Details
			DdugkyDeviceDetails deviceInstance = deviceRepo.getDeviceInstanceByLoginId(request.getLoginId());
			if (deviceInstance == null) {
				DdugkyDeviceDetails deviceObj = new DdugkyDeviceDetails();
				deviceObj.setLoginId(request.getLoginId());
				deviceObj.setImeiNo(request.getImeiNo());
				deviceObj.setStatus("Active");
				deviceObj.setDeviceName(request.getDeviceName());
				deviceObj.setCreatedBy("NIC");
				deviceObj.setCreatedOn(currentTimestamp);
				deviceRepo.save(deviceObj);
			}

			// This is for Google Playstore
			if (request.getLoginId().equals(userId)) {
				if (request.getPassword().equals(passwordHash)) {
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc("DDUGKYUSERDESC");
					return new ResponseEntity<LoginResponseDto>(response, HttpStatus.OK);
				}

			}

			String rateKey = request.getLoginId() + "_" + request.getImeiNo();

			if (loginServiceimpl.isBlocked(rateKey)) {
				response.setResponseDesc("Too many login attempts. Try after 5 seconds.");
				response.setResponseCode(HttpStatus.TOO_MANY_REQUESTS.value());
				return new ResponseEntity<LoginResponseDto>(response, HttpStatus.TOO_MANY_REQUESTS);
			}

			loginServiceimpl.registerAttempt(rateKey);

			MstUserEntity user = userRepo.getInstanceByLoginId(request.getLoginId())
					.orElseThrow(() -> new HandledException(HttpStatus.UNAUTHORIZED, "Invalid username or password"));

			// Check account lock
			if (loginServiceimpl.isLocked(user)) {
				if (user.getLastFailureAttemptOn() != null) {
					Date updatedDate = user.getLastFailureAttemptOn();
					Instant updatedInstant = updatedDate.toInstant();
					Instant currentInstant = currentTimestamp.toInstant();
					long resultTime = ChronoUnit.MINUTES.between(updatedInstant, currentInstant);
					response.setResponseDesc("Account locked due to multiple failed attempts. Try after " + (15 - resultTime)
							+ " minutes.");
					response.setResponseCode(HttpStatus.LOCKED.value());						
					return new ResponseEntity<LoginResponseDto>(response, HttpStatus.LOCKED);
				}

			}

			// Progressive delay
			if (user.getLoginAttempt() > 0) {
				try {
					Thread.sleep(user.getLoginAttempt() * 1000L);
				} catch (InterruptedException ignored) {
				}
			}

			try {
				
				String nonce = saltrepo.getNonceByLogin(request.getLoginId());
				String userPassword = userRepo.getPasswordById(request.getLoginId());
				String saltPassword = nonce + userPassword;
				String hashSaltPassword = hash(saltPassword);
				
				if(hashSaltPassword.equals(request.getPassword().trim())) {
				UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
						request.getLoginId(), userPassword);

				authManager.authenticate(authentication);
				saltrepo.deleteById(request.getLoginId(), nonce);
				
				}else {
					loginServiceimpl.loginFailed(user);
					response.setResponseDesc("Invalid username or password.");
					response.setResponseCode(HttpStatus.UNAUTHORIZED.value());
					return new ResponseEntity<LoginResponseDto>(response, HttpStatus.UNAUTHORIZED);
				}

			} catch (BadCredentialsException ex) {

				loginServiceimpl.loginFailed(user);

				response.setResponseDesc("Invalid username or password.");
				response.setResponseCode(HttpStatus.UNAUTHORIZED.value());
				return new ResponseEntity<LoginResponseDto>(response, HttpStatus.UNAUTHORIZED);
			}
			
			loginServiceimpl.loginSucceeded(user);

			auth = (AuthenticatedUser) userDetailsService.loadUserByUsername(request.getLoginId());

			// check level
			levelList = loginServiceimpl.getUserAssignLevels(request.getLoginId());

			if (levelList == null || levelList.size() == 0) {
				response.setResponseDesc("No Role Assigned. Contact your Nodal officer");
				response.setResponseCode(HttpStatus.UNPROCESSABLE_ENTITY.value());
				return new ResponseEntity<LoginResponseDto>(response, HttpStatus.UNPROCESSABLE_ENTITY);
			}

			List<String[]> userserBasicDetails = loginServiceimpl.getUserBasicDetails(auth.getLoginId());
			String[] useObj = userserBasicDetails.get(0);

			if (levelList.size() == 1) {
				payload.setLevelCd(useObj[1]);
				payload.setLoginId(useObj[3]);
				payload.setOrgId(useObj[4]);
				payload.setHrId(useObj[5]);
				payload.setEntityCode(useObj[6]);
				payload.setImeiNo(request.getImeiNo().trim());

				userInfo.setUserName(useObj[0]);
				userInfo.setLevelName(useObj[1]);
				userInfo.setUserDesignation(useObj[2]);

			}

			String token = jwtHelper.generatejwtToken(auth.getLoginId(), payload);

			if (token != null || "".equals(token)) {
				loginServiceimpl.updateLoginStatus(auth.getLoginId());
			}

			response.setAccessToken(enc.encryptNew(token));
			response.setResponseCode(HttpStatus.OK.value());

		} else {
			response.setResponseCode(MyConstant.appVersionCodeErr);
			response.setResponseDesc(MyConstant.appVersionNameErr);
		}

		return new ResponseEntity<LoginResponseDto>(response, HttpStatus.OK);

	}

	public String hash(String data) throws NoSuchAlgorithmException {
		MessageDigest digest = MessageDigest.getInstance("SHA-512");
		byte[] hashedBytes = digest.digest(data.getBytes());

		// Convert byte array to hex string
		StringBuilder hexString = new StringBuilder();
		for (byte b : hashedBytes) {
			String hex = Integer.toHexString(0xff & b);
			if (hex.length() == 1)
				hexString.append('0');
			hexString.append(hex);
		}
		return hexString.toString();
	}
	
	 @PostMapping("/logout")
	    public ResponseEntity<?> logout(HttpServletRequest request) throws Exception {
		 Response<Map<String, Object>> response = new Response<>();
	        String token = extractToken(request);
	        String decToken = enc.decryptNew(token);
	        Date expiryDate = jwtHelper.getExpirationDateFromToken(decToken);

	        blacklistService.blacklistToken(decToken, expiryDate);
	        
	        response.setResponseCode(HttpStatus.OK.value());
	        response.setResponseDesc("Logged out successfully.");
	        return new ResponseEntity<>(response, HttpStatus.OK);
	    }

	    private String extractToken(HttpServletRequest request) {
	        String header = request.getHeader("ddugkyappauth");
	        return header.substring(7);
	    }

}
