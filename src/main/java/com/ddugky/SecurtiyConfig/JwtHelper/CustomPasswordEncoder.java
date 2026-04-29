package com.ddugky.SecurtiyConfig.JwtHelper;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class CustomPasswordEncoder implements PasswordEncoder {

	@Override
	public String encode(CharSequence plainTextPassword) {
		// return BCrypt.hashpw(plainTextPassword.toString(),BCrypt.gensalt(10));
		return plainTextPassword.toString();
	}

	@Override
	public boolean matches(CharSequence rawPassword, String encodedPassword) {
		try {
			if (rawPassword == null || encodedPassword == null) {
				return false;
			}
			if (rawPassword.toString().equals(encodedPassword)) {
				return true;
			}
			return false;
			
		} catch (Exception e) {
			// catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	/*@SuppressWarnings("unused")
	private boolean bryptMatches(String plainPassword, String dbPassword) {
		try {
			if (BCrypt.checkpw(plainPassword, dbPassword)) {
				return true;
			}
		} catch (Exception e) {
			;
		}
		return false;
	}*/

}
