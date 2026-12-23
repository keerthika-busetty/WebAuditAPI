package com.example.webaudit.service;

import java.util.List;

import com.example.webaudit.entity.AuditReport;



public interface WebAuditAPIService {
	
	public boolean logicalDelete(Long id);
	
	public List<AuditReport> filterByDomainName(String DomainName);
	
	public AuditReport findByIdScan(Long id);
	
	public AuditReport createScan(AuditReport scan);
	
	public AuditReport putScan(AuditReport scan);
	
	

}
