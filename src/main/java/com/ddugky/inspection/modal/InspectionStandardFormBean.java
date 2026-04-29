package com.ddugky.inspection.modal;

import java.util.List;
import java.util.Map;

import lombok.Data;

@Data
public class InspectionStandardFormBean {

	private String appVersion;
	private int inspectionId;
    private int questionId;
    private String answer;
    private String remark;
    private String piaRemark;
    private int trainingCenterId;
    private List<Map<String, Object>> questionsDetails;

}