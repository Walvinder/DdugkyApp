package com.ddugky.SecurtiyConfig ;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {


	@Override
	public void commence(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, AuthenticationException ex)
			throws IOException, ServletException {
			System.out.println(ex.getMessage());
			//String reqbody = httpServletRequest.getReader().lines().collect(Collectors.joining(System.lineSeparator()));
			//httpServletRequest.getParameter("")
		//	System.out.println("Request Body"+ reqbody);
		 	System.out.println("Authentication Entry Point");
			httpServletResponse.setContentType(MediaType.APPLICATION_JSON_VALUE);
	        httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

	        final Map<String, Object> body = new HashMap<>();
	        body.put("responseCode", HttpServletResponse.SC_UNAUTHORIZED);
	        body.put("responseDesc", HttpStatus.UNAUTHORIZED.name());

	        final ObjectMapper mapper = new ObjectMapper();
	        mapper.writeValue(httpServletResponse.getOutputStream(), body);
	}


}
