package com.finance.backend.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.finance.backend.model.FinancialRecord;
import com.finance.backend.model.RecordType;
import com.finance.backend.service.FinancialService;

@RestController
@RequestMapping("/records")
public class FinancialController {

    @Autowired
    private FinancialService fService;

    
    @PostMapping
    public ResponseEntity<?> createRecord(@RequestBody FinancialRecord record,@RequestParam Long userId) {
        return ResponseEntity.ok(fService.createRecord(record, userId));
    }

    
    @GetMapping
    public ResponseEntity<?> getRecords(@RequestParam Long userId) {
        return ResponseEntity.ok(fService.getRecords(userId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRecord(@PathVariable Long id,@RequestParam Long userId) {
        fService.deleteRecord(id, userId);
        return ResponseEntity.ok("Record deleted successfully");
    }
    @GetMapping("/filter")
    public ResponseEntity<?> filterRecords(
            @RequestParam Long userId,
            @RequestParam(required = false) RecordType type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {

        return ResponseEntity.ok(
            fService.filterRecords(
                userId,
                type,
                category,
                startDate != null ? LocalDate.parse(startDate) : null,
                endDate != null ? LocalDate.parse(endDate) : null
            )
        );
    }
}