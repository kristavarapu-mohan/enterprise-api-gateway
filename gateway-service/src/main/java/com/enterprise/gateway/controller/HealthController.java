package com.enterprise.gateway.controller;

//import org.springframework.beans.factory.annotation.Autowired;

//import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.enterprise.gateway.dto.ApiResponse;
import com.enterprise.gateway.dto.HealthResponse;
import com.enterprise.gateway.service.HealthService;

@RestController
public class HealthController {
//	@GetMapping("/Health")
//	public Map<String,String> health(){
//		return Map.of(
//				"status" , "UP",
//				"application" , "Enterprise API Gateway",
//				"version" , "1.0.0" 
//				);
//	}
	
//	@Autowired
//	public HealthService healthService;
	
//	@GetMapping("/Health")
//	public HealthResponse health(){
//		return healthService.getHealth();
//	}
	
	//constructor injection
	private final HealthService healthService;
	
	public HealthController(HealthService healthService) {
		this.healthService = healthService;
	}
	
	 @GetMapping("/health")
	 public ApiResponse<HealthResponse> health(){
		 return new ApiResponse<>(
				 true,
				 "Application is running successfully",
				 healthService.getHealth()
				 );
	 }
}
