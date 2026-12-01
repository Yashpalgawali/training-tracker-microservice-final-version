package com.example.demo.controller;

import java.util.List;
import java.util.concurrent.TimeoutException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.DepartmentContactInfo;
import com.example.demo.dto.DepartmentDto;
import com.example.demo.dto.ResponseDto;
import com.example.demo.service.IDepartmentService;

import io.github.resilience4j.retry.annotation.Retry;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api")
@RequiredArgsConstructor
public class DepartmentController {

	private final IDepartmentService deptserv;

	private final DepartmentContactInfo departmentContactInfo;
	
	private final Logger logger = LoggerFactory.getLogger(DepartmentController.class);
	
	@Value("${build.version}")
	private String buildVersion;
	
	@PostMapping("/")
	public ResponseEntity<ResponseDto> createDepartment(@Valid @RequestBody DepartmentDto deptDto) {
		deptserv.createDepartment(deptDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(HttpStatus.CREATED.toString() , "The Department "+deptDto.getDepartmentName()+" is created successfully"));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<DepartmentDto> getDepartmentById(@PathVariable Long id) {
		
		logger.debug("inside getDepartmentById() in department service correlationId {}");
		var dept = deptserv.getDepartmentbyId(id);
		return ResponseEntity.status(HttpStatus.OK).body(dept);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<DepartmentDto>> getAllDepartments() {
		logger.debug("inside getAllDepartments() in department service correlationId {}");
		var deptList = deptserv.getAllDepartments();
		return ResponseEntity.status(HttpStatus.OK).body(deptList);
	}
	
	@GetMapping("/company/{companyid}")
	public ResponseEntity<List<DepartmentDto>> getDepartmentByCompanyId(@PathVariable Long companyid) {
		logger.debug("inside getDepartmentById() in department service correlationId {}");
		var dept = deptserv.getDepartmentbyCompanyId(companyid);
		return ResponseEntity.status(HttpStatus.OK).body(dept);
	}
	
	@PutMapping("/")
	public ResponseEntity<ResponseDto> updateDepartment(@Valid @RequestBody DepartmentDto deptDto) {
		deptserv.createDepartment(deptDto);
		return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(HttpStatus.OK.toString() , "The Department "+deptDto.getDepartmentName()+" is updated successfully"));
	}

	@GetMapping("/contact-info")
	public ResponseEntity<DepartmentContactInfo> getDepartmentByContactinfo() {
		logger.debug("Invoked getDepartmentByContactinfo() in departmentcontroller ");
		return ResponseEntity.status(HttpStatus.OK).body(departmentContactInfo);
	}
	
	@Retry(name = "getBuildinfo", fallbackMethod = "getBuildInfoFallback")
	@GetMapping("/build-info")
	public ResponseEntity<String> getBuildInfo() throws TimeoutException{
		logger.debug("Invoked getBuildInfo() in departmentcontroller ");
//		throw new TimeoutException("build info is not available");
//		throw new NullPointerException("build info is not available");
		return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
	}
	
	public ResponseEntity<String> getBuildInfoFallback(Throwable throwable) {
		logger.debug("Invoked getDepartmentByContactinfo() in departmentcontroller ");
		return ResponseEntity.status(HttpStatus.OK).body("0.9");
	}
	
}
