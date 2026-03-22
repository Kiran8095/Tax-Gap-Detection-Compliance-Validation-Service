package DTO;

import com.taxapp.entity.TaxResult;
import com.taxapp.entity.Transaction;

public class TransactionResult {
    private Transaction transaction;
    private TaxResult taxResult;

    public TransactionResult(Transaction transaction, TaxResult taxResult) {
        this.transaction = transaction;
        this.taxResult = taxResult;
    }

    public Transaction getTransaction() {
        return transaction;
    }

    public TaxResult getTaxResult() {
        return taxResult;
    }
}

