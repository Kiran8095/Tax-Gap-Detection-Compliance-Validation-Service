package com.taxapp.service;



import java.math.BigDecimal;



import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;

import org.mockito.junit.jupiter.MockitoExtension;


import com.taxapp.entity.TaxResult;
import com.taxapp.entity.Transaction;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class TaxGapServiceTest {

    @InjectMocks
    private TaxGapService taxGapService;

    @Test
    void shouldCalculateTaxGap() {
        Transaction txn = new Transaction();
        txn.setAmount(BigDecimal.valueOf(1000));
        txn.setTaxRate(BigDecimal.valueOf(10));

        TaxResult gap = taxGapService.computeTaxGap(txn);

        assertNotNull(gap);
    }

    @Test
    void shouldHandleZeroAmount() {
        Transaction txn = new Transaction();
        txn.setAmount(BigDecimal.ZERO);
        txn.setTaxRate(BigDecimal.ZERO);

        TaxResult result = taxGapService.computeTaxGap(txn);

        assertNotNull(result);
        assertEquals(BigDecimal.ZERO, result.getExpectedTax());
    }
}
