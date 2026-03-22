package com.taxapp.service;





import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.taxapp.entity.Transaction;
import com.taxapp.repository.TaxResultRepository;
import com.taxapp.repository.TransactionRepository;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(MockitoExtension.class)
class ReportServiceTest {

    @Mock
    private TransactionRepository transactionRepo;

    @Mock
    private TaxResultRepository taxRepo;

    @InjectMocks
    private ReportService reportService;

    @Test
    void shouldGenerateReport() {
        Transaction txn = new Transaction();
        txn.setCustomerId("CUST1");

       // when(transactionRepo.findAll()).thenReturn(List.of(txn));

      

        var result = reportService.generateCustomerReport("CUST1");

        assertNotNull(result);
    }

    @Test
    void shouldHandleEmptyTransactions() {
       // when(transactionRepo.findAll()).thenReturn(List.of());

       

        var result = reportService.generateCustomerReport("CUST1");

        assertNotNull(result);
    }
}