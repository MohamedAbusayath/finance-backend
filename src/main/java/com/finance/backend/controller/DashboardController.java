package com.finance.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.finance.backend.service.FinancialService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {
	
	@Autowired
    private FinancialService fSer;
	
    @GetMapping
    public ResponseEntity<?> getDashboard(@RequestParam Long userId) {
        return ResponseEntity.ok(fSer.getDashboardSummary(userId));
    }
}
