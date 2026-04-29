package com.ddugky.SecurtiyConfig.JwtHelper;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.ddugky.helper.MyConstant;
import com.ddugky.login.TokenPayload;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;

@Component
public class JwtHelper {

	private static final Logger logger = LoggerFactory.getLogger(JwtHelper.class);

	// Generate JWT Token Start
	public String generatejwtToken(String loginId, TokenPayload payload) {
		Map<String, Object> claims = new HashMap<>();
		claims.put("payload", payload);
		return createToken(claims, loginId);
	}

	public String createToken(Map<String, Object> claims, String subject) {
		return Jwts.builder()
				.setClaims(claims)
				.setSubject(subject)
				.setIssuedAt(new Date())
				.setExpiration(new Date((new Date().getTime() + MyConstant.JWT_TOKEN_VALIDITY)))
				.signWith(Keys.hmacShaKeyFor(MyConstant.jwtSecret.getBytes(StandardCharsets.UTF_8)),
						SignatureAlgorithm.HS512)
				.compact();
	}

	public Claims extractAllClaims(String token) {
		Claims claims = null;
		try {
			claims = Jwts.parserBuilder()
					.setSigningKey(MyConstant.jwtSecret.getBytes(StandardCharsets.UTF_8)).build()
					.parseClaimsJws(token)
					.getBody();
		} catch (ExpiredJwtException ex) {
			claims = ex.getClaims();
		}
		return claims;
	}

	// retrieve userName from JWT token Start
	public String getUsernameFromToken(String token) {
		return getClaimFromToken(token);
	}

	public String getClaimFromToken(String token) {
		String claims = null;
		try {
			claims = Jwts.parserBuilder().setSigningKey(MyConstant.jwtSecret.getBytes(StandardCharsets.UTF_8)).build()
					.parseClaimsJws(token).getBody().getSubject();

		} catch (ExpiredJwtException e) {
			e.printStackTrace();
			System.err.println("Exp Token");
			throw new HandledException(HttpStatus.UNAUTHORIZED, "Token is Expired ");

		}
		return claims;
	}

	// validate token
	public Boolean validateToken(String authToken) {
		try {
			// Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(authToken);
			Jwts.parserBuilder().setSigningKey(MyConstant.jwtSecret.getBytes(StandardCharsets.UTF_8)).build()
					.parseClaimsJws(authToken);
			return true;

		} catch (MalformedJwtException e) {
			logger.error("Invalid JWT token: {}", e.getMessage());

		} catch (ExpiredJwtException e) {
			logger.error("JWT token is expired: {}", e.getMessage());
			throw new HandledException(HttpStatus.UNAUTHORIZED, "Token Expired");
		} catch (UnsupportedJwtException e) {
			logger.error("JWT token is unsupported: {}", e.getMessage());
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, "Illegal Argument");
		} catch (IllegalArgumentException e) {
			logger.error("JWT claims string is empty: {}", e.getMessage());
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, "Illegal Argument");
		}
		return false;
	}

	public String validateApiTokenType(String token) {
		try {
			// if(!isTokenExpired(token)) {
			return MyConstant.VALIDATED_JWT;
			// }
		} catch (SignatureException e) {
			return MyConstant.SIGNATURE_EXCEPTION;
		} catch (MalformedJwtException e) {
			return MyConstant.MALFORMED_JWT_EXCEPTION;
		} catch (ExpiredJwtException e) {
			return MyConstant.EXPIRED_JWT_EXCEPTION;
		} catch (UnsupportedJwtException e) {
			return MyConstant.UNSUPPORTED_JWT_EXCEPTION;
		} catch (IllegalArgumentException e) {
			return MyConstant.ILLEGAL_ARGUMENT_EXCEPTION;
		}
		// return MyConstant.JWT_EXCEPTION;
	}
	
	
	public Date getExpirationDateFromToken(String token) {
        return extractAllClaims(token).getExpiration();
    }

}
