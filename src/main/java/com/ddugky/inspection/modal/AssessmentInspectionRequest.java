package com.ddugky.inspection.modal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentInspectionRequest {
	private String appVersion;
	private int inspectionId;
	private String candidateId;
	private int batchId;
	private int presentAssessmentQid;
	private String presentAssessment;
	private String presentAssessmentRemark;
	private String presentAssessmentPiaRemark;
	private int cameraVerifiedQid;
	private String cameraVerified;
	private String cameraVerifiedRemark;
	private String cameraVerifiedPiaRemark;
	private int seriousnessQid;
	private String seriousness;
	private String seriousnessRemark;
	private String seriousnessPiaRemark;
	private int malpracticesObservedQid;
	private String malpracticesObserved;
	private String malpracticesObservedRemark;
	private String malpracticesObservedPiaRemark;
	private int actualAndRevaluationMarksQid;
	private String actualAndRevaluationMarks;
	private String actualAndRevaluationMarksRemark;
	private String actualAndRevaluationMarksPiaRemark;
	private int retestMarksDifferenceQid;
	private String retestMarksDifference;
	private String retestMarksDifferenceRemark;
	private String retestMarksDifferencePiaRemark;

}
