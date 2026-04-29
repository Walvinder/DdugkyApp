package com.ddugky.helper;

public class MyConstant {


	public static final String jwtSecret = "sdjnfnjksdfjknsdfkjsndfkjndsfndsfkjnsdfjksdnfsierfiunsdfnjsdbfjisdnbfnbsdfjuibsdfjhdsfjkbsdfujbdfsisdfibsdfifs";

	public static final Long JWT_TOKEN_VALIDITY = (5 * 24 * 60 * 60 * 1000l); // 5 days
	
//	public static final Long JWT_TOKEN_VALIDITY = (15 * 60 * 1000l); // 15 minutes

	public static String UNAUTHORIZED = "UNAUTHORIZED";
	public static String ERROR = "error";
	public static String WENT_WRONG = "Something went wrong";
	public static String USER_ADDED = "User added";
	public static String USER_UPDATED = "User updated";
	public static String NOT_FOUND = "Not found";
	public static String SUCCESS = "Successfull";
	public static String FAILIURE = "Failed";

	// Response code
	public static String OK_200 = "200";
	public static String BAD_REQUEST_400 = "400";
	public static String UNAUTHORIZED_401 = "401";
	public static String NOT_FOUND_404 = "404";
	public static String METHOD_NOT_ALLOWED_405 = "405";
	public static String TOO_MANY_REQUEST_429 = "429";
	public static String INTERNAL_SERVER_ERROR_500 = "500";
	public static String BAD_GATEWAY_502 = "502";
	public static int INCOMPLETE_REQUEST_204 = 204;
	
	public static final String appVersionNameErr = "Please upgrade your app first.";
	public static final int appVersionCodeErr = 301;

	public static String LOGIN_STATUS = "Active";
	public static String FLAG_Y = "Y";
	public static String FLAG_N = "N";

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

	public static final String MYSA = "0";
	public static final String SAI = "1";
	public static final String SAI_ENTITY_CODE = "9999999";
	public static final String DUPLICATE_RECORD_ERROR = "23505";
	public static final String AADHAAR_URI = "http://10.246.24.204:8081/nrlm/uidai/validateaadhaar";
	public static final String SEND_MAIL_URL = "http://10.246.24.204:8081/nrlm/sendmail";
	public static final String SEND_SMS_URL = "http://10.246.24.204:8081/nrlm/sendsms";

	public static final String MORD = "0";
	public static final String ADMIN = "1";
	public static final String STATE = "2";
	public static final String STATE_ADMIN = "2";
	public static final String DISTRICT = "3";
	public static final String BLOCK = "4";
	public static final String VILLAGE = "5";

	public static byte[] encyp_key = "95674019".getBytes();

	///////////////////////////////////////////////////////////////////////////////////////////////////

	public static final Integer MAX_PASSWORD_EXPIRATION_DAYS = 100;
	public static final Integer MAX_LOGIN_ATTEMPT = 5;
	public static final Integer MAX_ATTEMPT_PER_MINUTE = 1;
	public static final Integer MAX_ACCOUNT_LOCKED_MINUTES = 15;
	public static final Integer MAX_SESSSION_TIME_OUT = 2880; // 15 min. on prod
	public static final String USER_LOGGED_IN = "Y";
	public static final String USER_STATUS = "Y";
	public static final Integer RESET_LOGIN_ATTEMPT = 0;
	public static final String LOGIN_URL = "/auth/login";
	public static final String FAILURE = "FAILURE";
	public static final String REFRESH_URL = "auth/refreshToken";
	public static final String USER_NOT_FOUND = "User Not Found";
	public static final String INVALID_USER_PASSWORD = "Invalid user/password";
	public static final String UNAUTHORIZED_TOKEN_MSG = "UnAuthorized Token";
	public static final String EXPIRED_TOKEN_MSG = "Token Expired !";
	public static final String NOT_EXPIRED_TOKEN_MSG = "Token Not Expired !";
	public static final Integer API_LIMIT_NO = 15;
	public static final Integer API_TIME_LIMIT = 1;

	public static final String FACILITATOR = "7";
	public static final String MOFPI = "8";
	public static final String ACTIVE = "Active";
	public static final String LOGGED = "Logged";
	public static final String LOCKED = "Locked";
	public static final String FAILED = "Failed";
	public static final String BLOCKED = "B";
	public static final Object NOT_AUTHORIZED = "N";
	public static final String SRLM_ROLES = "'354','357'";
	public static final String PROCESS_LEVEL_URI = "/nrlm/user/processlevel";
	public static final Integer CAPTCHA_EXP_TIME_IN_SEC = 10 * 60;
	public static final String BANK_LINKAGE = "BL";
	
	
	
	
	
	
	

}
