package com.finance.backend.service;

import com.finance.backend.model.*;
import com.finance.backend.repo.FinancialRecordRepository;
import com.finance.backend.repo.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FinancialServiceTest {

    @Mock
    private FinancialRecordRepository recordRepo;

    @Mock
    private UserRepository userRepo;

    @InjectMocks
    private FinancialService financialService;

    public FinancialServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateRecord_success() {

        User user = new User();
        user.setId(1L);
        user.setRole(Role.ADMIN);

        FinancialRecord record = new FinancialRecord();
        record.setAmount(1000);

        when(userRepo.findById(1L)).thenReturn(Optional.of(user));
        when(recordRepo.save(any())).thenReturn(record);

        FinancialRecord result = financialService.createRecord(record, 1L);

        assertNotNull(result);
        verify(recordRepo, times(1)).save(record);
    }
}