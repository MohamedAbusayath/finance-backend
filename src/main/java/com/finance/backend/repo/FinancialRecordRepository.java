package com.finance.backend.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finance.backend.model.FinancialRecord;
import com.finance.backend.model.RecordType;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {

	List<FinancialRecord> findByCreatedById(Long userId);
	
	List<FinancialRecord> findByType(RecordType type);

	List<FinancialRecord> findByCategory(String category);

	List<FinancialRecord> findByDateBetween(LocalDate start, LocalDate end);

	List<FinancialRecord> findByCreatedByIdAndType(Long userId, RecordType type);

	
}
