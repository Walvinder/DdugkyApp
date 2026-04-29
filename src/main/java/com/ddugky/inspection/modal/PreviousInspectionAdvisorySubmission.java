package com.ddugky.inspection.modal;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PreviousInspectionAdvisorySubmission {
	private String appVersion;
	private int previousInspectionId;
	private String candidateId;
	private int batchId;
	private int trainingCenterId;
	private int questionId;
	private String answer;
	private String remark;
	private String piaRemark;
	private String sactionName;
	private String sactionType;
	private String attachment;
	private int trainerCode;
	private String subject;
}
