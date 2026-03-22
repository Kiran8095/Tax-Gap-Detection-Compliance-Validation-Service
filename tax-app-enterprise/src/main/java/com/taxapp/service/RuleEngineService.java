package com.taxapp.service;

import java.math.BigDecimal;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

import com.taxapp.entity.Rule;
import com.taxapp.entity.Severity;
import com.taxapp.entity.Transaction;
import com.taxapp.entity.TransactionType;
import com.taxapp.repository.RuleRepository;

@Service
public class RuleEngineService {

    private final RuleRepository ruleRepo;
    private final ExceptionService exceptionService;

    public RuleEngineService(RuleRepository ruleRepo, ExceptionService exceptionService) {
        this.ruleRepo = ruleRepo;
        this.exceptionService = exceptionService;
    }

    public void executeRules(Transaction txn) throws JSONException {

        // ✅ Prevent null transaction crash
        if (txn == null) return;

        List<Rule> rules = ruleRepo.findByEnabledTrue();

        for (Rule rule : rules) {

            JSONObject config = new JSONObject(rule.getConfigJson());
            String ruleName = rule.getRuleName();

            // ================= High Value =================
            if ("HighValueTransaction".equals(ruleName)) {

                if (txn.getAmount() == null) continue;

                BigDecimal threshold = BigDecimal.valueOf(config.getDouble("threshold"));

                if (txn.getAmount() != null && threshold != null &&
                	    txn.getAmount().compareTo(threshold) > 0) {
                    exceptionService.logException(
                            txn.getTransactionId(),
                            txn.getCustomerId(),
                            ruleName,
                            Severity.HIGH,
                            "Transaction amount exceeds threshold of " + threshold
                    );
                }
            }

            // ================= Refund Validation =================
            else if ("RefundValidation".equals(ruleName)) {

                if (txn.getAmount() == null || txn.getTransactionType() == null) continue;

                BigDecimal threshold = BigDecimal.valueOf(1000);

                if (config.has("threshold")) {
                    threshold = BigDecimal.valueOf(config.getDouble("threshold"));
                }

                if (txn.getTransactionType() != null &&
                	    txn.getAmount() != null &&
                	    txn.getTransactionType() == TransactionType.REFUND &&
                	    txn.getAmount().compareTo(threshold) > 0) {

                    exceptionService.logException(
                            txn.getTransactionId(),
                            txn.getCustomerId(),
                            ruleName,
                            Severity.HIGH,
                            "Refund exceeds allowed threshold of " + threshold
                    );
                }
            }

            // ================= GST Slab =================
            else if ("GSTSlabViolation".equals(ruleName)) {

                if (txn.getAmount() == null || txn.getTaxRate() == null) continue;

                JSONArray slabs = config.getJSONArray("slabs");

                for (int i = 0; i < slabs.length(); i++) {

                    JSONObject slab = slabs.getJSONObject(i);

                    BigDecimal slabThreshold = BigDecimal.valueOf(slab.getDouble("threshold"));
                    BigDecimal requiredRate = BigDecimal.valueOf(slab.getDouble("requiredRate"));

                    if (txn.getAmount() != null && txn.getTaxRate() != null &&
                    	    txn.getAmount().compareTo(slabThreshold) > 0 &&
                    	    txn.getTaxRate().compareTo(requiredRate) < 0) {

                        exceptionService.logException(
                                txn.getTransactionId(),
                                txn.getCustomerId(),
                                ruleName,
                                Severity.MEDIUM,
                                "GST rate " + txn.getTaxRate()
                                        + " lower than required slab rate " + requiredRate
                                        + " for amount " + txn.getAmount()
                        );
                    }
                }
            }
        }
    }
}