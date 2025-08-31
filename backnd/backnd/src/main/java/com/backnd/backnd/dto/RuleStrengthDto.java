////package com.backnd.backnd.dto;
////
////import com.fasterxml.jackson.annotation.JsonProperty;
////
////public class RuleStrengthDto {
////
////    @JsonProperty("ruleNumber")
////    private int ruleNumber;
////
////    @JsonProperty("strength")
////    private int strength;
////
////    @JsonProperty("condition")
////    private String condition;
////
////    @JsonProperty("srcParam")
////    private String srcParam;
////
////    @JsonProperty("trgParam")
////    private String trgParam;
////
////    public RuleStrengthDto() {}
////
////    // Getters and setters
////    public int getRuleNumber() { return ruleNumber; }
////    public void setRuleNumber(int ruleNumber) { this.ruleNumber = ruleNumber; }
////
////    public int getStrength() { return strength; }
////    public void setStrength(int strength) { this.strength = strength; }
////
////    public String getCondition() { return condition; }
////    public void setCondition(String condition) { this.condition = condition; }
////
////    public String getSrcParam() { return srcParam; }
////    public void setSrcParam(String srcParam) { this.srcParam = srcParam; }
////
////    public String getTrgParam() { return trgParam; }
////    public void setTrgParam(String trgParam) { this.trgParam = trgParam; }
////}
//
//package com.backnd.backnd.dto;
//
//import com.fasterxml.jackson.annotation.JsonProperty;
//
//public class RuleStrengthDto {
//
//    @JsonProperty("profileId")
//    private Long profileId;        // Must include profileId to identify which profile to update
//
//    @JsonProperty("ruleNumber")
//    private int ruleNumber;
//
//    @JsonProperty("strength")
//    private int strength;
//
//    @JsonProperty("condition")
//    private String condition;
//
//    @JsonProperty("srcParam")
//    private String srcParam;
//
//    @JsonProperty("trgParam")
//    private String trgParam;
//
//    public RuleStrengthDto() {}
//
//    // Getters and Setters
//    public Long getProfileId() { return profileId; }
//    public void setProfileId(Long profileId) { this.profileId = profileId; }
//
//    public int getRuleNumber() { return ruleNumber; }
//    public void setRuleNumber(int ruleNumber) { this.ruleNumber = ruleNumber; }
//
//    public int getStrength() { return strength; }
//    public void setStrength(int strength) { this.strength = strength; }
//
//    public String getCondition() { return condition; }
//    public void setCondition(String condition) { this.condition = condition; }
//
//    public String getSrcParam() { return srcParam; }
//    public void setSrcParam(String srcParam) { this.srcParam = srcParam; }
//
//    public String getTrgParam() { return trgParam; }
//    public void setTrgParam(String trgParam) { this.trgParam = trgParam; }
//}
package com.backnd.backnd.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RuleStrengthDto {

    @JsonProperty("profileId")
    private Long profileId;   // Must match the profile in DB

    @JsonProperty("ruleNumber")
    private int ruleNumber;

    @JsonProperty("strength")
    private int strength;

    @JsonProperty("condition")
    private String condition;

    @JsonProperty("srcParam")
    private String srcParam;

    @JsonProperty("trgParam")
    private String trgParam;

    public RuleStrengthDto() {}

    // Getters and setters
    public Long getProfileId() { return profileId; }
    public void setProfileId(Long profileId) { this.profileId = profileId; }

    public int getRuleNumber() { return ruleNumber; }
    public void setRuleNumber(int ruleNumber) { this.ruleNumber = ruleNumber; }

    public int getStrength() { return strength; }
    public void setStrength(int strength) { this.strength = strength; }

    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }

    public String getSrcParam() { return srcParam; }
    public void setSrcParam(String srcParam) { this.srcParam = srcParam; }

    public String getTrgParam() { return trgParam; }
    public void setTrgParam(String trgParam) { this.trgParam = trgParam; }
}
