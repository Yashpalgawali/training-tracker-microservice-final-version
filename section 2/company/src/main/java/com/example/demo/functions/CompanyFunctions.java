package com.example.demo.functions;

import java.util.function.Consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.demo.service.ICompanyService;

@Configuration
public class CompanyFunctions {

    private static final Logger log = LoggerFactory.getLogger(CompanyFunctions.class);

    @Bean
    Consumer<Long> updateCommunication(ICompanyService compServ){
    	return companyId -> {
    		log.info("Updating communication status for the Company ID {} ",companyId.toString());
    		boolean result = compServ.updateCommunicationStatus(companyId);
    		log.info("Result from updateCommunicationStatus() {} ",result);
    	};
    }
}
