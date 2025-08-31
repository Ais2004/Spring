package com.backnd.backnd.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RuleDto {

    @JsonProperty("SlNo")
    private int slNo;

    @JsonProperty("Condition")
    private String condition;

    @JsonProperty("SrcParam")
    private String srcParameter;

    @JsonProperty("TrgParam")
    private String trgParameter;

    @JsonProperty("Criteria")
    private String criteria;

    @JsonProperty("Operator")
    private String operator;

    @JsonProperty("Strength")
    private int strength;

    @JsonProperty("checked")
    private boolean checked;

    // Default constructor
    public RuleDto() {}

    // All-args constructor
    public RuleDto(int slNo, String condition, String srcParameter, String trgParameter,
                   String criteria, String operator, int strength, boolean checked) {
        this.slNo = slNo;
        this.condition = condition;
        this.srcParameter = srcParameter;
        this.trgParameter = trgParameter;
        this.criteria = criteria;
        this.operator = operator;
        this.strength = strength;
        this.checked = checked;
    }

    // Getters & Setters
    public int getSlNo() { return slNo; }
    public void setSlNo(int slNo) { this.slNo = slNo; }

    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }

    public String getSrcParameter() { return srcParameter; }
    public void setSrcParameter(String srcParameter) { this.srcParameter = srcParameter; }

    public String getTrgParameter() { return trgParameter; }
    public void setTrgParameter(String trgParameter) { this.trgParameter = trgParameter; }

    public String getCriteria() { return criteria; }
    public void setCriteria(String criteria) { this.criteria = criteria; }

    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }

    public int getStrength() { return strength; }
    public void setStrength(int strength) { this.strength = strength; }

    public boolean isChecked() { return checked; }
    public void setChecked(boolean checked) { this.checked = checked; }

    @Override
    public String toString() {
        return "RuleDto{" +
                "slNo=" + slNo +
                ", condition='" + condition + '\'' +
                ", srcParameter='" + srcParameter + '\'' +
                ", trgParameter='" + trgParameter + '\'' +
                ", criteria='" + criteria + '\'' +
                ", operator='" + operator + '\'' +
                ", strength=" + strength +
                ", checked=" + checked +
                '}';
    }

    // Convert RuleDto to CSV line
    public String toCsvLine() {
        return String.join(",",
            "Rule" + slNo,
            condition,
            srcParameter,
            trgParameter,
            String.valueOf(criteria),
            String.valueOf(operator),
            String.valueOf(strength),
            String.valueOf(checked)
        );
    }
}
