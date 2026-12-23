package com.example.webaudit.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.webaudit.entity.AuditReport;
import com.example.webaudit.service.WebAuditAPIService;


@WebMvcTest(WebAuditAPIController.class)
class WebAuditAPIControllerTest {
	@Autowired
	private  MockMvc mockMvc ;
	
	@MockitoBean
	private WebAuditAPIService scanService;

	@Test
	void getScanById_found_returns200() throws Exception {
		
		AuditReport s = new AuditReport();
		s.setId(1L);
		s.setDomainName("google.com");
		s.setTotalPages(20);
		
		when(scanService.findByIdScan(21L)).thenReturn(s);
		
		mockMvc.perform(get("/api/scan/21"))
		        .andExpect(status().isOk())
		        .andExpect(jsonPath("$.domainName").value("google.com"))
		        .andExpect(jsonPath("$.totalPages").value(20));
		
		
			   
		
	}
	
	@Test
	void getSearchByDomainName_found_returns200() throws Exception {
		
		AuditReport s1= new AuditReport();
		s1.setDomainName("google.com");
		s1.setTotalPages(30);
		
		AuditReport s2= new AuditReport();
		s2.setDomainName("google.com");
		s2.setTotalPages(20);
		
		when(scanService.filterByDomainName("google.com")).thenReturn(new ArrayList<>(List.of(s2,s1)));
		
		mockMvc.perform(get("/api/scan/search/google.com").param("orderBy", "numsPages"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$[0].totalPages").value(20))
		.andExpect(jsonPath("$[1].totalPages").value(30));
	     
				
		
	}
	
	@Test
	void getScanById_NotFound_returns404() throws Exception{
		
		when(scanService.findByIdScan(2L)).thenReturn(null);
		
		mockMvc.perform(get("/api/scan/2")).andExpect(status().isNotFound());
		
		
	}
	
	@Test
	void deleteScanId_success_returns200() throws Exception{
		
		
		
		when(scanService.logicalDelete(1L)).thenReturn(true);
		
		mockMvc.perform(delete("/api/scan/1")).andExpect(status().isOk());
		
	}
	
	@Test
	void deletedScanId_NotFound_returns404() throws Exception{
		
		
		when(scanService.logicalDelete(20L)).thenReturn(false);
		
		mockMvc.perform(delete("/api/scan/20")).andExpect(status().isNotFound());
	}
	
	
	}
	

	

