package com.example.demo.functions;

import java.util.function.Function;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.demo.dto.CompanyMessageDto;

@Configuration
public class MessageFunctions {

	private final Logger logger = LoggerFactory.getLogger(MessageFunctions.class);

	@Bean
	Function<CompanyMessageDto, CompanyMessageDto> email() {

		return companyMessageDto -> {
			logger.info("Sending email with the details ", companyMessageDto.toString());
			return companyMessageDto;
		};
	}

	@Bean
	Function<CompanyMessageDto, Long> sms() {

		return companyMessageDto -> {
			logger.info("Sending sms with the details ", companyMessageDto.toString());
			return companyMessageDto.companyId();
		};
	}
}
