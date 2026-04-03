package com.finance.backend.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.finance.backend.model.FinancialRecord;
import com.finance.backend.model.RecordType;
import com.finance.backend.model.Role;
import com.finance.backend.model.User;
import com.finance.backend.repo.FinancialRecordRepository;
import com.finance.backend.repo.UserRepository;

@Service
public class FinancialService {

	@Autowired
	private FinancialRecordRepository rRepo;

	@Autowired
	private UserRepository uRepo;

	public FinancialRecord createRecord(FinancialRecord record, Long userId) {

		User user = uRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

		if (user.getRole() == Role.VIEWER) {
			throw new RuntimeException("Viewer cannot create records");
		}

		record.setCreatedBy(user);

		return rRepo.save(record);
	}

	public List<FinancialRecord> getRecords(Long userId) {

		User user = uRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

		if (user.getRole() == Role.ADMIN) {
			return rRepo.findAll();
		}

		return rRepo.findByCreatedById(userId);
	}

	public void deleteRecord(Long recordId, Long userId) {

		User user = uRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

		FinancialRecord record = rRepo.findById(recordId).orElseThrow(() -> new RuntimeException("Record not found"));

		if (user.getRole() != Role.ADMIN) {
			throw new RuntimeException("Only admin can delete records");
		}

		rRepo.delete(record);
	}
	
	public Map<String, Object> getDashboardSummary(Long userId){
		User u = uRepo.findById(userId).orElseThrow(()->new RuntimeException("User Not Found.."));
		List<FinancialRecord> records;
		if(u.getRole()==Role.ADMIN) {
			records=rRepo.findAll();
		}else {
			records=rRepo.findByCreatedById(userId);
		}
		
		 double totalIncome = 0;
		 double totalExpense = 0;
		 
		 for (FinancialRecord fr : records) { 
			if(fr.getType()==RecordType.INCOME) {
				totalIncome+=fr.getAmount();
			}else {
				totalExpense+=fr.getAmount();
			}
		}
		 double netBalance = totalIncome - totalExpense;
		 
		 Map<String, Double> categoryTotals = new HashMap<>();
		 for (FinancialRecord r : records) {
			 categoryTotals.put(r.getCategory(), categoryTotals.getOrDefault(r.getCategory(), 0.0)+r.getAmount());
		}
		 
		 List<FinancialRecord> recent = records.stream()
		            .sorted((a, b) -> b.getDate().compareTo(a.getDate()))
		            .limit(5)
		            .toList();
	
		 
		 Map<String, Object> result = new HashMap<>();
		    result.put("totalIncome", totalIncome);
		    result.put("totalExpense", totalExpense);
		    result.put("netBalance", netBalance);
		    result.put("categoryWiseTotals", categoryTotals);
		    result.put("recentTransactions", recent);

		    return result;
	}
	public List<FinancialRecord> filterRecords(Long userId,RecordType type,String category,LocalDate startDate,LocalDate endDate) {
	    User user = uRepo.findById(userId)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    List<FinancialRecord> records;

	    if (user.getRole() == Role.ADMIN) {
	        records = rRepo.findAll();
	    } else {
	        records = rRepo.findByCreatedById(userId);
	    }

	    return records.stream()
	            .filter(r -> type == null || r.getType() == type)
	            .filter(r -> category == null || r.getCategory().equalsIgnoreCase(category))
	            .filter(r -> startDate == null || !r.getDate().isBefore(startDate))
	            .filter(r -> endDate == null || !r.getDate().isAfter(endDate))
	            .toList();
	}
}