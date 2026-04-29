package com.ddugky.fieldVarification.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CaptiveEmpanelmentVerificationBean {  

    private String appVersion;
    private String loginId;
    private String captiveEmpanelmentId;
    private String prnNo;

    @JsonProperty("Organization")
    private List<RemarkItem> organization;

    @JsonProperty("Finance")
    private List<RemarkItem> finance;

    @JsonProperty("Training")
    private List<RemarkItem> training;

    @JsonProperty("TrainingInfra")
    private List<RemarkItem> trainingInfra;

    @JsonProperty("Certification")
    private List<RemarkItem> certification;

    @JsonProperty("Placement")
    private List<RemarkItem> placement;

    @JsonProperty("FieldVisit")
    private List<RemarkItem> fieldVisit;
}
