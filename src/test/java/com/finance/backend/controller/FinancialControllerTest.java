package com.finance.backend.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class FinancialControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void testGetRecords() {

        ResponseEntity<String> response = restTemplate.getForEntity(
                "/records?userId=1",
                String.class
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }
}