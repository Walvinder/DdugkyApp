package com.ddugky.SecurtiyConfig.JwtHelper;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AccountExpiredException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.CredentialsExpiredException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.ddugky.helper.MyConstant;
import com.ddugky.login.LoginRequest;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class CustomControllerAdvice extends ResponseEntityExceptionHandler {

	//@Inject
	//private RequestContext<JwtRequest> requestContext;

	@Autowired
	private JwtHelper jwtUtil;

	@ExceptionHandler(HttpClientErrorException.class)
	public final ResponseEntity<ExceptionResponse> httpClientErrorException(HttpClientErrorException ex,
			HttpServletRequest request) {
		return new ResponseEntity<ExceptionResponse>(new ExceptionResponse(), HttpStatus.UNAUTHORIZED);
	}

//	@ExceptionHandler(HandledException.class)
//	public final ResponseEntity<ExceptionResponse> handleHandledException(HandledException ex,
//			HttpServletRequest httpRequest) throws Exception {
//		String message = ex.getMessage();
//		ExceptionResponse exceptionResponse = new ExceptionResponse(ex.getCode().value(), new Date(),
//				httpRequest.getRequestURI(), message, ex.getCode().name());
//		return new ResponseEntity<ExceptionResponse>(exceptionResponse, ex.getCode());
//	}
	
	
    @ExceptionHandler(HandledException.class)
    public final ResponseEntity<ExceptionResponse> handleHandledException(HandledException ex , HttpServletRequest httpRequest){
    	String message = ex.getMessage();
    	List<FieldError> errs = ex.getErrors();
    	ExceptionResponse exceptionResponse = null;
    	if(message != null && !message.equals("")) {
    		exceptionResponse = new ExceptionResponse(ex.getCode().value(),new Date(),httpRequest.getRequestURI(),message,ex.getCode().name());
    	}
    	else if(errs != null && errs.size() != 0) {
    		Map<String, String> messages = new HashMap<>(errs.size());
    		for (FieldError fieldError : errs) {
//    			if (fieldError.getDefaultMessage() != null) {
    				messages.put(fieldError.getField(), fieldError.getDefaultMessage());
//    			}
    		}
    		exceptionResponse = new ExceptionResponse(ex.getCode().value(),new Date(),httpRequest.getRequestURI(),messages,ex.getCode().name());
    	}
		
        return new ResponseEntity<ExceptionResponse>(exceptionResponse, ex.getCode());
    }

	/*
	 * @ExceptionHandler(CustomExceptionHandler.class) public final
	 * ResponseEntity<Object> handleCustomException(CustomExceptionHandler ex,
	 * WebRequest request) throws Exception { //ex.printStackTrace();
	 * System.out.println(ex.getMessage()); //ExceptionResponse exceptionResponse =
	 * new ExceptionResponse(new Date(), ex.getMessage(),
	 * request.getDescription(false)); //return new
	 * ResponseEntity(exceptionResponse,HttpStatus.NOT_FOUND); return
	 * handleExceptionInternal(ex, "CustomExceptionHandler", new HttpHeaders(),
	 * HttpStatus.UNAUTHORIZED, request); //return new
	 * ResponseEntity<Object>("Wrong Credentials",HttpStatus.NOT_FOUND); }
	 */
	@ExceptionHandler(InternalAuthenticationServiceException.class)
	public final ResponseEntity<ExceptionResponse> handleInternalAuthenticationServiceException(
			InternalAuthenticationServiceException ex, HttpServletRequest httpRequest) throws Exception {
		// String message = "Invalid login";
		ExceptionResponse exceptionResponse = new ExceptionResponse(HttpStatus.UNAUTHORIZED.value(), new Date(),
				httpRequest.getRequestURI(), ex.getMessage(), HttpStatus.UNAUTHORIZED.name());
		return new ResponseEntity<ExceptionResponse>(exceptionResponse, HttpStatus.UNAUTHORIZED);
	}

	@ExceptionHandler(AccountExpiredException.class)
	public final ResponseEntity<ExceptionResponse> handleAccountExpiredException(AccountExpiredException ex,
			HttpServletRequest httpRequest) throws Exception {
		String message = "User is logged in from other device";
		ExceptionResponse exceptionResponse = new ExceptionResponse(HttpStatus.UNAUTHORIZED.value(), new Date(),
				httpRequest.getRequestURI(), message, HttpStatus.UNAUTHORIZED.name());
		return new ResponseEntity<ExceptionResponse>(exceptionResponse, HttpStatus.UNAUTHORIZED);
	}

	@ExceptionHandler(LockedException.class)
	public final ResponseEntity<ExceptionResponse> handleLockedException(LockedException ex, WebRequest request,
			HttpServletRequest httpRequest) throws Exception {
		String message = "User Account is locked";
		ExceptionResponse exceptionResponse = new ExceptionResponse(HttpStatus.UNAUTHORIZED.value(), new Date(),
				httpRequest.getRequestURI(), message, HttpStatus.UNAUTHORIZED.name());
		return new ResponseEntity<ExceptionResponse>(exceptionResponse, HttpStatus.UNAUTHORIZED);
	}

	@SuppressWarnings("null")
	@ExceptionHandler(CredentialsExpiredException.class)
	public final ResponseEntity<ExceptionResponse> handleCredentialsExpiredException(CredentialsExpiredException ex,
			HttpServletRequest httpRequest) throws Exception {
		String message = "User credentials are expired";
		LoginRequest lr = null;

		//lr = requestContext.getRequestBody();
		message = jwtUtil.createToken(null, lr.getLoginId());

		ExceptionResponse exceptionResponse = new ExceptionResponse(HttpStatus.EXPECTATION_FAILED.value(), new Date(),
				httpRequest.getRequestURI(), message, HttpStatus.EXPECTATION_FAILED.name());
		return new ResponseEntity<ExceptionResponse>(exceptionResponse, HttpStatus.EXPECTATION_FAILED);
	}

	@ExceptionHandler(DisabledException.class)
	public final ResponseEntity<ExceptionResponse> handleDisabledException(DisabledException ex,
			HttpServletRequest httpRequest) throws Exception {
		String message = "User is blocked.Contact to administrator";
		ExceptionResponse exceptionResponse = new ExceptionResponse(HttpStatus.UNAUTHORIZED.value(), new Date(),
				httpRequest.getRequestURI(), message, HttpStatus.UNAUTHORIZED.name());
		return new ResponseEntity<ExceptionResponse>(exceptionResponse, HttpStatus.UNAUTHORIZED);
	}

	@ExceptionHandler(AuthenticationException.class)
	public final ResponseEntity<ExceptionResponse> handleAuthenticationException(AuthenticationException ex,
			HttpServletRequest httpRequest) throws Exception {
		String message = ex.getMessage();
		ExceptionResponse exceptionResponse = new ExceptionResponse(HttpStatus.UNAUTHORIZED.value(), new Date(),
				httpRequest.getRequestURI(), message, HttpStatus.UNAUTHORIZED.name());
		return new ResponseEntity<ExceptionResponse>(exceptionResponse, HttpStatus.UNAUTHORIZED);
	}

	@ExceptionHandler(BadCredentialsException.class)
	public final ResponseEntity<ExceptionResponse> handleBadCredentialsException(BadCredentialsException ex,
			HttpServletRequest httpRequest) throws Exception {
		String message = "";
		// ex.printStackTrace();
		if (ex.getMessage().equals(MyConstant.USER_NOT_FOUND)) {
			message = MyConstant.USER_NOT_FOUND;
		} else {
			//Jwtrequest lr = requestContext.getRequestBody();

		//	int remAttempt = 5;
			
			message = MyConstant.INVALID_USER_PASSWORD;

			// int remAttempt = loginService.remainingAttempt(lr.getLoginId()); Used To
			// check login Attempt

//			if (remAttempt == 0) {
//				message = "Account is locked for 10 minutes";
//			} else {
//				message = "Remaining Attempt left " + remAttempt;
//			}
		}

		ExceptionResponse exceptionResponse = new ExceptionResponse(HttpStatus.UNAUTHORIZED.value(), new Date(),
				httpRequest.getRequestURI(), HttpStatus.UNAUTHORIZED.name(), message);
 
		return new ResponseEntity<ExceptionResponse>(exceptionResponse, HttpStatus.UNAUTHORIZED);
	}

	@ExceptionHandler(MalformedJwtException.class)
	public final ResponseEntity<ExceptionResponse> handleTokenException(MalformedJwtException ex,
			HttpServletRequest httpRequest) throws Exception {
		String message = "Malformed Token";
		ExceptionResponse exceptionResponse = new ExceptionResponse(HttpStatus.UNAUTHORIZED.value(), new Date(),
				httpRequest.getRequestURI(), message, HttpStatus.UNAUTHORIZED.name());
		return new ResponseEntity<ExceptionResponse>(exceptionResponse, HttpStatus.UNAUTHORIZED);
	}

	@ExceptionHandler(UsernameNotFoundException.class)
	public final ResponseEntity<ExceptionResponse> handleUsernameNotFoundException(UsernameNotFoundException ex,
			HttpServletRequest httpRequest) throws Exception {
		String message = "User not found";
		ExceptionResponse exceptionResponse = new ExceptionResponse(HttpStatus.UNAUTHORIZED.value(), new Date(),
				httpRequest.getRequestURI(), message, HttpStatus.UNAUTHORIZED.name());
		return new ResponseEntity<ExceptionResponse>(exceptionResponse, HttpStatus.UNAUTHORIZED);

	}

	/*
	 * @ExceptionHandler(InternalAuthenticationServiceException.class) public final
	 * ResponseEntity<Object> handleException(InternalAuthenticationServiceException
	 * ex, WebRequest request) throws Exception {
	 * 
	 * //ExceptionResponse exceptionResponse = new ExceptionResponse(new Date(),
	 * ex.getMessage(), request.getDescription(false)); //return new
	 * ResponseEntity(exceptionResponse,HttpStatus.NOT_FOUND); return new
	 * ResponseEntity<Object>("Authentication Error",HttpStatus.UNAUTHORIZED); }
	 */
	@ExceptionHandler(NullPointerException.class)
	public final ResponseEntity<ExceptionResponse> handleException(NullPointerException ex,
			HttpServletRequest httpRequest) throws Exception {
		String message = ex.getMessage();
		ExceptionResponse exceptionResponse = new ExceptionResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),
				new Date(), httpRequest.getRequestURI(), message, HttpStatus.INTERNAL_SERVER_ERROR.name());
		return new ResponseEntity<ExceptionResponse>(exceptionResponse, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	@ExceptionHandler(ExpiredJwtException.class)
	public final ResponseEntity<ExceptionResponse> handleExpiredJwtException(ExpiredJwtException ex,
			HttpServletRequest httpRequest) throws Exception {
		String message = "Token Expired!";
		ExceptionResponse exceptionResponse = new ExceptionResponse(HttpStatus.UNAUTHORIZED.value(), new Date(),
				httpRequest.getRequestURI(), message, HttpStatus.UNAUTHORIZED.name());
		return new ResponseEntity<ExceptionResponse>(exceptionResponse, HttpStatus.UNAUTHORIZED);
	}

	@ExceptionHandler(JwtException.class)
	public final ResponseEntity<ExceptionResponse> handleJwtException(JwtException ex, HttpServletRequest httpRequest)
			throws Exception {
		String message = ex.getMessage();
		ExceptionResponse exceptionResponse = new ExceptionResponse(HttpStatus.UNAUTHORIZED.value(), new Date(),
				httpRequest.getRequestURI(), message, HttpStatus.UNAUTHORIZED.name());
		return new ResponseEntity<ExceptionResponse>(exceptionResponse, HttpStatus.UNAUTHORIZED);
	}

}
