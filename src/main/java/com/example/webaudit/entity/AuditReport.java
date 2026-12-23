package com.example.webaudit.entity;

import lombok.Data;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
@Data
public class AuditReport {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long id ;
	
	@NotEmpty
	private String domainName;
	
	@Min(0)
	private int totalPages;
	
	@NotNull
	private int brokenLinkCount;
	
	@NotNull
	private int missingImages;
	
	private boolean deleted;
	

}
