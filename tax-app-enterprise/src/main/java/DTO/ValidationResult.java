package DTO;

import com.taxapp.entity.Severity;

public class ValidationResult {
    private final boolean valid;
    private final String ruleName;
    private final Severity severity;
    private final String reason;

    public ValidationResult(boolean valid, String ruleName, Severity severity, String reason) {
        this.valid = valid;
        this.ruleName = ruleName;
        this.severity = severity;
        this.reason = reason;
    }

    public boolean isValid() { return valid; }
    public String getRuleName() { return ruleName; }
    public Severity getSeverity() { return severity; }
    public String getReason() { return reason; }
}
