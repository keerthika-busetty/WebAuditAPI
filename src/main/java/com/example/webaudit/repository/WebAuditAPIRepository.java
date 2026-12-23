package com.example.webaudit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.webaudit.entity.AuditReport;

import jakarta.transaction.Transactional;


@Repository
public interface WebAuditAPIRepository extends JpaRepository<AuditReport, Long> {
	
	@Modifying
	@Transactional
	@Query("update AuditReport set deleted = true where id = :id")
	
	public void logicalDelete(@Param("id") Long id);
	
	
	
	
	public List<AuditReport> findByDomainName(String domainName)
;
}
