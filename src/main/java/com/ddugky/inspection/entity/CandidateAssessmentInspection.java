package com.ddugky.inspection.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "ddugky_batch_candidate_assessment_verification")
public class CandidateAssessmentInspection {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private long id;

	@Column(name = "inspection_id")
	private int inspectionId;

	@Column(name = "batch_id")
	private int batchId;

	@Column(name = "candidate_id")
	private String candidateId;
	
	@Column(name="present_assessment_qid")
	private int presentAssessmentQid;
	
	@Column(name="present_assessment")
	private String presentAssessment;
	
	@Column(name="present_assessment_remark")
	private String presentAssessmentRemark;
	
	@Column(name="present_assessment_pia_remark")
	private String presentAssessmentPiaRemark;
	
	@Column(name="camera_verified_qid")
	private int cameraVerifiedQid;
	
	@Column(name="camera_verified")
	private String cameraVerified;
	
	@Column(name="camera_verified_remark")
	private String cameraVerifiedRemark;
	
	@Column(name="camera_verified_pia_remark")
	private String cameraVerifiedPiaRemark;
	
	@Column(name="seriousness_qid")
	private int seriousnessQid;
	
	@Column(name="seriousness")
	private String seriousness;
	
	@Column(name="seriousness_remark")
	private String seriousnessRemark;
	
	@Column(name="seriousness_pia_remark")
	private String seriousnessPiaRemark;
	
	@Column(name="malpractices_observed_qid")
	private int malpracticesObservedQid;
	
	@Column(name="malpractices_observed")
	private String malpracticesObserved;
	
	@Column(name="malpractices_observed_remark")
	private String malpracticesObservedRemark;
	
	@Column(name="malpractices_observed_pia_remark")
	private String malpracticesObservedPiaRemark;
	
	@Column(name="actual_and_revaluation_marks_difference_qid")
	private int actualAndRevaluationMarksQid;
	
	@Column(name="actual_and_revaluation_marks_difference")
	private String actualAndRevaluationMarks;
	
	@Column(name="actual_and_revaluation_marks_difference_remark")
	private String actualAndRevaluationMarksRemark;
	
	@Column(name="actual_and_revaluation_marks_difference_pia_remark")
	private String actualAndRevaluationMarksPiaRemark;
	
	@Column(name="retest_marks_difference_qid")
	private int retestMarksDifferenceQid;
	
	@Column(name="retest_marks_difference")
	private String retestMarksDifference;
	
	@Column(name="retest_marks_difference_remark")
	private String retestMarksDifferenceRemark;
	
	@Column(name="retest_marks_difference_pia_remark")
	private String retestMarksDifferencePiaRemark;

	@Column(name = "level_cd")
	private String levelCd;
	
	@Column(name="org_id")
	private String orgId;
	
	@Column(name="hr_id")
	private int hrId;
	
	@Column(name="entity_code")
	private String entityCode;

	@Column(name = "created_on")
	private Timestamp createdOn;

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "updated_on")
	private Timestamp updatedOn;

	@Column(name = "updated_by")
	private String updatedBy;
	
	@Column(name = "status")
	private int status;
}
