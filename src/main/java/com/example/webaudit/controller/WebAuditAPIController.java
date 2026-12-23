package com.example.webaudit.controller;


import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.webaudit.entity.AuditReport;
import com.example.webaudit.service.WebAuditAPIService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/scan")

public class WebAuditAPIController {
	
	
	private final WebAuditAPIService webAPIService;
	
	public WebAuditAPIController(WebAuditAPIService webAPIService)
	{
		this.webAPIService = webAPIService;
		
	}
	
	@PostMapping("/create")
	public ResponseEntity<AuditReport> createScan(@Valid @RequestBody AuditReport scan) {
		
		return ResponseEntity.ok(webAPIService.createScan(scan));
	}
	
	@PutMapping("/post")
	public ResponseEntity<AuditReport> updateScan(@Valid @RequestBody AuditReport scan) {
		
		AuditReport updated = webAPIService.putScan(scan);
	    if (updated != null) {
	        return ResponseEntity.ok(updated);
	    }
	    return ResponseEntity.notFound().build(); 
	}
	
	
	
	
	@GetMapping("/{id}")
	public  ResponseEntity<AuditReport> GetScanById(@PathVariable Long id) {
		
		
		AuditReport scan = webAPIService.findByIdScan(id);
		if(scan != null)
		     return ResponseEntity.ok(scan);
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}
	
	@GetMapping("/search/{domainName}")
	public  ResponseEntity<List<AuditReport>> GetScanBydomainName(@PathVariable String domainName,@RequestParam String orderBy) {
		
		List<String> valid = Arrays.asList("numsPages","domainName","BrokenLink","missingImages");
		if (!valid.contains(orderBy)) return ResponseEntity.badRequest().build();
		List<AuditReport> scanLis = webAPIService.filterByDomainName(domainName);
		if(scanLis != null)
		{
			
		   switch(orderBy) {
			   
		   case "numsPages" :
			     scanLis.sort(Comparator.comparing(AuditReport::getTotalPages));
			     break;
		   case "domainName" :
		    	  scanLis.sort(Comparator.comparing(AuditReport::getDomainName));
		    	  break;
		   case "BrokenLink":
				   scanLis.sort(Comparator.comparing(AuditReport::getBrokenLinkCount));
				   break;
		   default : scanLis.sort(Comparator.comparing(AuditReport::getId));
		              break;
			
		}
		   return ResponseEntity.ok(scanLis);
		}
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}
	
	
	@DeleteMapping("/{id}")
	public  ResponseEntity<Void> DeleteScanById(@PathVariable Long id) {
		
		
		
		if(webAPIService.logicalDelete(id))
		     return ResponseEntity.ok().build();
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}

}
