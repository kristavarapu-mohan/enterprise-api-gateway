package com.enterprise.gateway.filter;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//OncePerRequestFilter - it ensures runs only once per request
@Component
public class LoggingFilter extends OncePerRequestFilter {
	
	private static final Logger log = LoggerFactory.getLogger(LoggingFilter.class);
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
//		System.out.println("====================================");
//		System.out.println("Incoming Request");
//		System.out.println("Method : " + request.getMethod());
//		System.out.println("URI    : " + request.getRequestURI());
//		System.out.println("====================================");
		
		log.debug("Request Headers: {}", request.getHeaderNames());
		
		log.info("Request {} {}", request.getMethod(),request.getRequestURI());
		//due to this we can reach the controller
		filterChain.doFilter(request, response);
		
		log.info("Response status: {}", response.getStatus());
		
		
//		System.out.println("Response Status : " + (response).getStatus());
//		System.out.println("====================================");

	}
}
