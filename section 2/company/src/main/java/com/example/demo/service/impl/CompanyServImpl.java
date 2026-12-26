package com.example.demo.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.CompanyDto;
import com.example.demo.entity.Company;
import com.example.demo.exception.GlobalException;
import com.example.demo.exception.ResourceAlreadyExistsException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.CompanyMapper;
import com.example.demo.repository.CompanyRepository;
import com.example.demo.service.ICompanyService;

import io.micrometer.core.instrument.MeterRegistry;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Service("compserv")
@RequiredArgsConstructor
public class CompanyServImpl implements ICompanyService {

	private final CompanyRepository comprepo;
	
	private final Logger logger = LoggerFactory.getLogger(CompanyServImpl.class);
	
	private final MeterRegistry meterRegistry;
	
	private final StreamBridge streamBridge;
	
	@Override
	public void createCompany(CompanyDto companyDto) {
		
		if(companyDto.getCompanyName()=="") {
			throw new RuntimeException("Company name can't be blank");
		}
		
		Optional<Company> found = comprepo.findByCompanyName(companyDto.getCompanyName());
		if(found.isPresent()) {
			throw new ResourceAlreadyExistsException("Company","Name",companyDto.getCompanyName());
		}
		
		companyDto.setCommunicationSw(false);
		Company company = CompanyMapper.mapToCompany(companyDto, new Company());
		
		Company savedCompany = comprepo.save(company);
		if(savedCompany==null) {
			throw new GlobalException("Company "+company.getCompanyName()+" is not created");
		}
		meterRegistry.counter("company.operations","operation","created").increment();	 
		sendCommunication(savedCompany);
	}
	
	private void sendCommunication(Company company) {
		var companyDto = new CompanyDto(company.getCompanyId(),company.getCompanyName());
		logger.info("Sending Communication request for the details {} ",companyDto);
		boolean result  = streamBridge.send("sendCommunication-out-0", companyDto);
		logger.info("Is the Communication request triggered successfully?: {} ",result);
		
	}
	
	@Override
	public CompanyDto getCompanyById( Long companyId) {
		logger.info("CorrelationID in Company service {} ");
		Company result = comprepo.findById(companyId).orElseThrow(()-> new ResourceNotFoundException("Company", "ID", String.valueOf(companyId)));
		return CompanyMapper.mapToCompanyDto(result, new CompanyDto());
	}

	@Override
	public CompanyDto getCompanyByName( String companyName) {
		logger.info("CorrelationID in Company service {} ");				
		Company result = comprepo.findByCompanyName(companyName).orElseThrow(()-> new ResourceNotFoundException("Company", "Name", companyName));
		return CompanyMapper.mapToCompanyDto(result, new CompanyDto());
	}

	@Override
	public List<CompanyDto> getAllCompanies() {
		var list = comprepo.findAll();
		if(list.size() == 0) {
			throw new ResourceNotFoundException("Company", "List", null);
		}
		return list.stream().map(comp-> {
			CompanyDto compDto = new CompanyDto();
			return CompanyMapper.mapToCompanyDto(comp, compDto);
//			compDto.setCompanyId(comp.getCompanyId());
//			compDto.setCompanyName(comp.getCompanyName());
//			compDto.setCommunicationSw(comp.getCommunicationSw());
//			return compDto;
		}).collect(Collectors.toList());		
	}

	@Override
	public void updateCompany(CompanyDto companyDto) {
		if(companyDto.getCompanyName()=="") {
			throw new GlobalException("Company name can't be blank");
		}
		companyDto.setCommunicationSw(false);
		Company mappedCompany = CompanyMapper.mapToCompany(companyDto, new Company());
		Company savedCompany = comprepo.save(mappedCompany);
		if(savedCompany==null) {
			throw new GlobalException("Company "+companyDto.getCompanyName()+" is not updated");
		}
		meterRegistry.counter("company.operations","operation","updated").increment();
	}

	@Override
	@Transactional
	public boolean updateCommunicationStatus(Long companyId) {
		boolean isUpdated = false;
		if(companyId!=null) {
			Company company = comprepo.findById(companyId).orElseThrow(()-> new ResourceNotFoundException("Company", "ID", String.valueOf(companyId)));
			company.setCommunicationSw(true);
			logger.info("In updateCommunicationStatus() the company Object is {} ",company.toString());
			System.err.println("In updateCommunicationStatus() Object is  \n Id = "+company.getCompanyId()+"\n Name= "+company.getCompanyName()
						+"\n Status= "+company.getCommunicationSw()
					);
			comprepo.save(company);
			isUpdated= true;
		}
		
		return isUpdated;
		
	}

}
