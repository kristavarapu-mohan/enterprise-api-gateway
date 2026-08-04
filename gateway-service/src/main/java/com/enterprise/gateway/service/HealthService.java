package com.enterprise.gateway.service;

//import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.enterprise.gateway.config.GatewayProperties;
import com.enterprise.gateway.dto.HealthResponse;

@Service
public class HealthService {
//	@Value("${gateway.application-name}")
//	private String applicationName;
//	
//	@Value("${gateway.version}")
//	private String version;
//	
//	@Value("${gateway.owner}")
//	private String owner;
	
	//System.out.println(owner);
	
	private final GatewayProperties properties;
	
	public HealthService(GatewayProperties properties) {
		this.properties = properties; 
	}
	
	public HealthResponse getHealth() {
		 return new HealthResponse(
	                "UP",
	                properties.getApplicationName(),
	                properties.getVersion()
	        );
	}
}
