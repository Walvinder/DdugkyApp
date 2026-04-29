package com.ddugky.helper;

public class JwtConstant {
	
	public static final String jwtSecret = "sdjnfnjksdfjknsdfkjsndfkjndsfndsfkjnsdfjksdnfsierfiunsdfnjsdbfjisdnbfnbsdfjuibsdfjhdsfjkbsdfujbdfsisdfibsdfifs";
	//public static final Long JWT_TOKEN_VALIDITY = 30 * 24 * 60 * 60L;
	public static final Long JWT_TOKEN_VALIDITY = (24 * 60 * 60 * 1000L); // 15 minutes
	
	public static final String AUTHORIZATION_HDR = "Authorization";
	public static final String TOKEN_STARTS_WITH = "Bearer ";

	public static final String SIGNATURE_EXCEPTION = "SignatureException";
	public static final String MALFORMED_JWT_EXCEPTION = "MalformedJwtException";
	public static final String EXPIRED_JWT_EXCEPTION = "ExpiredJwtException";
	public static final String UNSUPPORTED_JWT_EXCEPTION = "UnsupportedJwtException";
	public static final String ILLEGAL_ARGUMENT_EXCEPTION = "IllegalArgumentException";
	public static final String JWT_EXCEPTION = "JWTException";
	public static final String VALIDATED_JWT = "ValidatedJWT";

	public static final String VALIDATE_TOKEN_URL = "http://AUTH-SERVICE/auth/validateToken";


}
