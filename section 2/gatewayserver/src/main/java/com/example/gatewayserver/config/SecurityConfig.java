package com.example.gatewayserver.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

	@Bean
	SecurityWebFilterChain securityFilterChain(ServerHttpSecurity serverHttpSecurity) {
	
		serverHttpSecurity.authorizeExchange(exchange -> 
			
				exchange.pathMatchers(HttpMethod.GET).permitAll()
					.pathMatchers("/trainingtracker/company/**").authenticated()
					.pathMatchers("/trainingtracker/department/**").authenticated()
					.pathMatchers("/trainingtracker/designation/**").authenticated())
			.oauth2ResourceServer(oauth2ResourceServerSpec-> oauth2ResourceServerSpec.jwt(Customizer.withDefaults()));
		
		serverHttpSecurity.csrf(ServerHttpSecurity.CsrfSpec::disable);
		
		return serverHttpSecurity.build();
	}
}
