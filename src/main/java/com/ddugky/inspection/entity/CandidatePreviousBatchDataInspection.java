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
@Table(name = "ddugky_previous_batch_candidate_data_inspection")
public class CandidatePreviousBatchDataInspection {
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

	@Column(name = "external_assessment_qid")
	private int externalAssessmentQId;
	
	@Column(name = "external_assessment")
	private String externalAssessment;
	
	@Column(name = "external_assessment_remark")
	private String externalAssessmentRemark;
	
	@Column(name = "external_assessment_pia_remark")
	private String externalAssessmentPiaRemark;
	
	@Column(name = "passed_failed_qid")
	private int passedFailedQId;

	@Column(name = "passed_failed")
	private String passedFailed;
	
	@Column(name = "passed_failed_remark")
	private String passedFailedRemark;
	
	@Column(name = "passed_failed_pia_remark")
	private String passedFailedPiaRemark;
	
	@Column(name = "received_certificate_qid")
	private int receivedCertificateQId;
	
	@Column(name = "received_certificate")
	private String receivedCertificate;

	@Column(name = "received_certificate_remark")
	private String receivedCertificateRemark;
	
	@Column(name = "received_certificate_pia_remark")
	private String receivedCertificatePiaRemark;

	@Column(name = "ojt_joined_qid")
	private int ojtJoinedQId;

	@Column(name = "ojt_joined")
	private String ojtJoined;

	@Column(name = "ojt_joined_remark")
	private String ojtJoinedRemark;

	@Column(name = "ojt_joined_pia_remark")
	private String ojtJoinedPiaRemark;
	
	@Column(name = "ojt_certificate_received_qid")
	private int ojtCertificateReceivedQId;
	
	@Column(name = "ojt_certificate_received")
	private String ojtCertificateReceived;
	
	@Column(name = "ojt_certificate_received_remark")
	private String ojtCertificateReceivedRemark;
	
	@Column(name = "ojt_certificate_received_pia_remark")
	private String ojtCertificateReceivedPiaRemark;
	
	@Column(name = "ojt_entitlement_received_qid")
	private int ojtEntitlementReceivedQId;
	
	@Column(name = "ojt_entitlement_received")
	private String ojtEntitlementReceived;
	
	@Column(name = "ojt_entitlement_received_remark")
	private String ojtEntitlementReceivedRemark;
	
	@Column(name = "ojt_entitlement_received_pia_remark")
	private String ojtEntitlementReceivedPiaRemark;
	
	@Column(name = " entitlement_details")
	private String  entitlementDetails;
	
	@Column(name = "ojt_verification_qid")
	private int ojtVerificationQId;
	
	@Column(name = "ojt_verification")
	private String ojtVerification;
	
	@Column(name = "ojt_verification_remark")
	private String ojtVerificationRemark;
	
	@Column(name = "ojt_verification_pia_remark")
	private String ojtVerificationPiaRemark;
	
	@Column(name = "performance_evaluation_plan_qid")
	private int performanceEvaluationPlanQId;
	
	@Column(name = "performance_evaluation_plan")
	private String performanceEvaluationPlan;
	
	@Column(name = "performance_evaluation_plan_remark")
	private String performanceEvaluationPlanRemark;
	
	@Column(name = "performance_evaluation_plan_pia_remark")
	private String performanceEvaluationPlanPiaRemark;
	
	@Column(name = "got_offer_letter_qid")
	private int gotOfferLetterQId;
	
	@Column(name = "got_offer_letter")
	private String gotOfferLetter;
	
	@Column(name = "got_offer_letter_remark")
	private String gotOfferLetterRemark;
	
	@Column(name = "got_offer_letter_pia_remark")
	private String gotOfferLetterPiaRemark;
	
	@Column(name = "job_joined_qid")
	private int jobJoinedQId;
	
	@Column(name = "job_joined")
	private String jobJoined;
	
	@Column(name = "job_joined_remark")
	private String jobJoinedRemark;
	
	@Column(name = "job_joined_pia_remark")
	private String jobJoinedPiaRemark;
	
	@Column(name = "salary_qid")
	private int salaryQId;
	
	@Column(name = "salary")
	private double salary;
	
	@Column(name = "salary_remark")
	private String salaryRemark;
	
	@Column(name = "salary_pia_remark")
	private String salaryPiaRemark;
	
	@Column(name = "match_with_Minimum_wages_of_the_state_qid")
	private int matchWithMinimumWagesOfTheStateQId;
	
	@Column(name = "match_with_Minimum_wages_of_the_state")
	private String matchWithMinimumWagesOfTheState;
	
	@Column(name = "match_with_Minimum_wages_of_the_state_remark")
	private String matchWithMinimumWagesOfTheStateRemark;
	
	@Column(name = "match_with_Minimum_wages_of_the_state_pia_remark")
	private String matchWithMinimumWagesOfTheStatePiaRemark;
	
	@Column(name = "candidate_current_status_qid")
	private int candidateCurrentStatusQId;
	
	@Column(name = "candidate_current_status")
	private String candidateCurrentStatus;
	
	@Column(name = "candidate_current_status_remark")
	private String candidateCurrentStatusRemark;
	
	@Column(name = "candidate_current_status_pia_remark")
	private String candidateCurrentStatusPiaRemark;
	
	@Column(name = "pss_amount_disbursed_to_the_candidate_qid")
	private int pssAmountDisbursedToTheCandidateQId;
	
	@Column(name = "pss_amount_disbursed_to_the_candidate")
	private String pssAmountDisbursedToTheCandidate;
	
	@Column(name = "pss_amount_disbursed_to_the_candidate_remark")
	private String pssAmountDisbursedToTheCandidateRemark;
	
	@Column(name = "pss_amount_disbursed_to_the_candidate_pia_remark")
	private String pssAmountDisbursedToTheCandidatePiaRemark;
	
	@Column(name = "working_month_no")
	private int workingMonthNumbers;
	
	@Column(name = "reason_for_not_working")
	private String reasonForNotWorking;
	
	@Column(name = "replacement_action_by_pia")
	private String replacementActionByPia;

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
