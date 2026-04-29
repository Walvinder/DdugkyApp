package com.ddugky.SecurtiyConfig.JwtHelper;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class AuthenticatedUser implements UserDetails {

	private static final long serialVersionUID = 1L;

	private String password;
	private boolean isAccountNonExpired;
	private boolean isAccountNonLocked;
	private boolean isCredentialNonExpired;
	private boolean isEnabled;
	private String userToken;
	private String levelCd;
	private String userCd;
	private String loginId;

	public AuthenticatedUser() {

	}

	public AuthenticatedUser(String userCd, String loginId, String password, boolean isAccountNonExpired,
			boolean isAccountNonLocked, boolean isCredentialNonExpired, boolean isEnabled, String levelCd) {
		this.setUserCd(userCd);
		this.password = password;
		this.isAccountNonExpired = isAccountNonExpired;
		this.isAccountNonLocked = isAccountNonLocked;
		this.isCredentialNonExpired = isCredentialNonExpired;
		this.isEnabled = isEnabled;
		this.levelCd = levelCd;
		this.loginId = loginId;

	}

	@Override
	public String getPassword() {
		return this.password;
	}

	@Override
	public String getUsername() {
		return null;
	}

	@Override
	public boolean isAccountNonExpired() { // AccountExpiredException
		return this.isAccountNonExpired;
	}

	@Override
	public boolean isAccountNonLocked() { // LockedException
		return this.isAccountNonLocked;
	}

	@Override
	public boolean isCredentialsNonExpired() { // CredentialsExpiredException
		return this.isCredentialNonExpired;
	}

	@Override
	public boolean isEnabled() {
		return this.isEnabled;
	}

	public String getUserToken() {
		return userToken;
	}

	public void setUserToken(String userToken) {
		this.userToken = userToken;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return null;
	}

	public String getUserCd() {
		return userCd;
	}

	public void setUserCd(String userCd) {
		this.userCd = userCd;
	}

	@Override
	public String toString() {
		return "AuthenticatedUser [password=" + password + ", isAccountNonExpired=" + isAccountNonExpired
				+ ", isAccountNonLocked=" + isAccountNonLocked + ", isCredentialNonExpired=" + isCredentialNonExpired
				+ ", isEnabled=" + isEnabled + ", userToken=" + userToken + ", userCd=" + userCd + ", loginId="
				+ loginId + "]";
	}

	public String getLevelCd() {
		return levelCd;
	}

	public void setLevelCd(String levelCd) {
		this.levelCd = levelCd;
	}

	public String getLoginId() {
		return loginId;
	}

	public void setLoginId(String loginId) {
		this.loginId = loginId;
	}

}
