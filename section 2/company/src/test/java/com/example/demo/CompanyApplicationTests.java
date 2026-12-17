package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.lang.reflect.Field;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.entity.Company;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@SpringBootTest
class CompanyApplicationTests {

	 private Company company;

	    @BeforeEach
	    void setUp() {
	        company = new Company();
	    }

	    @Test
	    void contextLoads() {
	    }

	    @Test
	    void testNoArgsConstructor() {
	        assertNotNull(company);
	        assertNull(company.getCompanyId());
	        assertNull(company.getCompanyName());
	    }

	    @Test
	    void testAllArgsConstructor() {
	        Company company = new Company(1L, "ABC Technologies");

	        assertEquals(1L, company.getCompanyId());
	        assertEquals("ABC Technologies", company.getCompanyName());
	    }
	    
	    @Test
	    void testAllArgsConstructors() {
	        Company company = new Company(1L, "ABC Technologies",true);

	        assertEquals(1L, company.getCompanyId());
	        assertEquals("ABC Technologies", company.getCompanyName());
	        assertEquals(true,true);
	    }

	    @Test
	    void testGettersAndSetters() {
	        company.setCompanyId(10L);
	        company.setCompanyName("TidyHomz");

	        assertEquals(10L, company.getCompanyId());
	        assertEquals("TidyHomz", company.getCompanyName());
	    }

	    @Test
	    void testEntityAnnotation() {
	        //assertNotNull(Company.class.getAnnotation(Entity.class));
	    	assertNotNull(Company.class.getAnnotation(Entity.class));
	    }

	    @Test
	    void testTableAndUniqueConstraint() {
	    	Table table = Company.class.getAnnotation(Table.class);

	        assertNotNull(table);
	        assertEquals("tbl_company", table.name());

	        assertEquals(1, table.uniqueConstraints().length);

	        assertArrayEquals(
	            new String[]{"companyName"},
	            table.uniqueConstraints()[0].columnNames()
	        );
	    }

	    @Test
	    void testCompanyIdMapping() throws Exception {
	        Field field = Company.class.getDeclaredField("companyId");

	        assertNotNull(field.getAnnotation(Id.class));

	        GeneratedValue generatedValue =
	                field.getAnnotation(GeneratedValue                                                                                     .class);

	        assertEquals(GenerationType.AUTO, generatedValue.strategy());

	        SequenceGenerator sequence =
	                field.getAnnotation(SequenceGenerator.class);

	        assertNotNull(sequence);
	        assertEquals("company_seq", sequence.name());
	        assertEquals(1, sequence.allocationSize());
	    }

}
