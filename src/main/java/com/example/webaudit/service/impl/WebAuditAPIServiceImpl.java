package com.example.webaudit.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.webaudit.entity.AuditReport;
import com.example.webaudit.repository.WebAuditAPIRepository;
import com.example.webaudit.service.WebAuditAPIService;


@Service
public class WebAuditAPIServiceImpl implements WebAuditAPIService {
	
	
	private final WebAuditAPIRepository repository;
	
	
	public WebAuditAPIServiceImpl(WebAuditAPIRepository rep) {
		
		repository = rep;
	}

	public boolean logicalDelete(Long id) {
		
		if(repository.existsById(id))
		{
		  repository.logicalDelete(id);
		  return true;
		}
		
		return false;
		
	}

	public List<AuditReport> filterByDomainName(String DomainName) {
		
		return repository.findByDomainName(DomainName);
	}
	
	public AuditReport findByIdScan(Long id)
	
	{
		
		if(repository.existsById(id))
		
			return repository.findById(id).orElse(null); 
		
		return null;
		
		
	}

	
	public AuditReport createScan(AuditReport scan) {
		
		return repository.save(scan);
	}

	
	public AuditReport putScan(AuditReport scan) {
		
		AuditReport existing = repository.findById(scan.getId()).get();
		if(existing != null) {
			
			existing.setMissingImages(scan.getMissingImages());
			existing.setDomainName(scan.getDomainName());
			existing.setTotalPages(scan.getTotalPages());   // ✅
			existing.setBrokenLinkCount(scan.getBrokenLinkCount());
			existing.setMissingImages(scan.getMissingImages());
			return repository.save(existing);
			
		}
		
	        return null;
		      
	}

}
