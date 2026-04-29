package com.ddugky.SecurtiyConfig;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Map;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ddugky.Entity.AccessLogEntity;
import com.ddugky.Entity.AccessLogRepository;
import com.ddugky.SecurtiyConfig.JwtHelper.AuthenticatedUser;
import com.ddugky.SecurtiyConfig.JwtHelper.ExceptionResponse;
import com.ddugky.SecurtiyConfig.JwtHelper.HandledException;
import com.ddugky.SecurtiyConfig.JwtHelper.JwtHelper;
import com.ddugky.SecurtiyConfig.JwtHelper.LoginVo;
import com.ddugky.helper.Response;
import com.ddugky.login.TokenBlacklistService;
import com.ddugky.login.TokenPayload;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	@Autowired
	private JwtHelper jwthelper;

	@Autowired
	UserDetailsService userDetailsService;

	@Autowired
	EncryptionUtil enc;
	
	@Autowired
	private AccessLogRepository accessLogRepository;

	@Autowired
	private TokenBlacklistService blacklistService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		Response<Map<String, Object>> customResponse = new Response<>();

		String requestHeader = request.getHeader("ddugkyappauth");
		String userName = null;
		String jwtToken = null;
		String decJwtToken = null;
		TokenPayload payload = new TokenPayload();
		long startTime = System.currentTimeMillis();
        String username = "ANONYMOUS";

		if (requestHeader != null && requestHeader.startsWith("Bearer")) {
			
			

			try {

				jwtToken = requestHeader.substring(7);

				decJwtToken = enc.decryptNew(jwtToken);

				if (blacklistService.isBlacklisted(decJwtToken)) {
					response.setContentType(MediaType.APPLICATION_JSON_VALUE);
					response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
					
					customResponse.setResponseCode(HttpStatus.UNAUTHORIZED.value());
					customResponse.setResponseDesc("Token Expired");
					
					ObjectMapper mapper = new ObjectMapper();
				    mapper.writeValue(response.getOutputStream(), customResponse);
					return;
				}

				userName = this.jwthelper.getUsernameFromToken(decJwtToken);

			} catch (ExpiredJwtException e) {

				response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
				response.getWriter().write("Token Expired");
				return;

			} catch (HandledException e) {
				e.printStackTrace();

				ExceptionResponse ex = new ExceptionResponse(e.getCode().value(), new Date(), request.getRequestURI(),
						e.getMessage(), e.getCode().toString());
				response.setContentType(MediaType.APPLICATION_JSON_VALUE);
				response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
				final ObjectMapper mapper = new ObjectMapper();
				mapper.writeValue(response.getOutputStream(), ex);
				throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, "Exception Occurs ");
				
			} catch (Exception e) {
				e.printStackTrace();

				ExceptionResponse ex = new ExceptionResponse(HttpStatus.UNPROCESSABLE_ENTITY.value(), new Date(),
						request.getRequestURI(), e.getMessage(), "Exception Occurs");
				response.setContentType(MediaType.APPLICATION_JSON_VALUE);
				response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
				final ObjectMapper mapper = new ObjectMapper();
				mapper.writeValue(response.getOutputStream(), ex);
				throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, "Exception Occurs ");
			}

		} else {
			// System.err.println("Token not received / Login request");

		}

		if (userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {

			AuthenticatedUser auth = (AuthenticatedUser) this.userDetailsService.loadUserByUsername(userName);

			ModelMapper modelMapper = new ModelMapper();
			Claims claims = jwthelper.extractAllClaims(decJwtToken);

			payload = modelMapper.map(claims.get("payload"), TokenPayload.class);

			LoginVo loginVo = new LoginVo(payload.getLoginId(), payload.getLevelCd(), payload.getLevelRoleCd(),
					payload.getOrgId(), payload.getHrId(), payload.getInstitute(), payload.getTraingCenterCode(),
					payload.getEntityCode());

			Boolean validateToken = this.jwthelper.validateToken(decJwtToken);

			if (validateToken && loginVo.getLoginId().equals(userName)) {

				UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(loginVo,
						null, auth.getAuthorities());
				authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authentication);

			} else {
				System.err.println("Token is Invalid / Username is Incorrect");
			}
		}

		filterChain.doFilter(request, response);
		
		
		// ----------- ACCESS LOGGING ------------
        long duration = System.currentTimeMillis() - startTime;
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.isAuthenticated() 
                && !"anonymousUser".equals(authentication.getPrincipal())) {

            Object principal = authentication.getPrincipal();

            if (principal instanceof LoginVo) {
                LoginVo logvo = (LoginVo) principal;
                username = logvo.getLoginId() != null ? logvo.getLoginId() : "ANONYMOUS";
            } else if (principal instanceof UserDetails) {
                username = ((UserDetails) principal).getUsername();
            } else {
                username = principal.toString();
            }
        }

        // Save Access Log
        AccessLogEntity log = new AccessLogEntity();
        log.setUsername(username);
        log.setIpAddress(request.getRemoteAddr());
        log.setHttpMethod(request.getMethod());
        log.setRequestUri(request.getRequestURI());
        log.setResponseStatus(response.getStatus());
        log.setExecutionTime(duration);
        log.setTimestamp(LocalDateTime.now());

        accessLogRepository.save(log);

	}

}
