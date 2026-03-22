package com.taxapp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.Map;

import jakarta.persistence.*;

@Entity
@Data
@Table(name = "rules")
public class Rule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ruleId;

    private String ruleName;
    @Column(columnDefinition = "LONGTEXT")
    private String configJson;
    @Enumerated(EnumType.STRING)
    private Severity severity;
    private boolean enabled;
    public Rule() {
		
	}
	public Rule(String ruleName, Severity severity, boolean enabled, String configJson) {
        this.ruleName = ruleName;
        this.severity = severity;
        this.enabled = enabled;
        this.configJson = configJson;
    }
	public Long getRuleId() {
		return ruleId;
	}
	public void setRuleId(Long ruleId) {
		this.ruleId = ruleId;
	}
	public String getRuleName() {
		return ruleName;
	}
	public void setRuleName(String ruleName) {
		this.ruleName = ruleName;
	}
	public String getConfigJson() {
		return configJson;
	}
	public void setConfigJson(String configJson) {
		this.configJson = configJson;
	}
	public boolean isEnabled() {
		return enabled;
	}
	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
	
}
