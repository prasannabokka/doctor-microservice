package com.abc.demo.DoctorApp;

import org.springframework.boot.SpringApplication;

import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient

public class DoctorAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(DoctorAppApplication.class, args);
	}
	@LoadBalanced
	@Bean
	public RestTemplate template()
	{
		return new RestTemplate();
	}
	
/*	
	@Bean
	public WebClient webclient()
	{
		return WebClient.builder().build();
	}
	*/
}
