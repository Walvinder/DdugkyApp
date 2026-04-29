package com.ddugky.inspection.modal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InspectionRequest {
	private String appVersion;
	private int inspectionId;
	private String candidateId;
	private int batchId;	
	
	private int externalAssessmentQId;
	private String externalAssessment;
	private String externalAssessmentRemark;
	private String externalAssessmentPiaRemark;
	private int passedFailedQId;
	private String passedFailed;
	private String passedFailedRemark;
	private String passedFailedPiaRemark;
	private int receivedCertificateQId;
	private String receivedCertificate;
	private String receivedCertificateRemark;
	private String receivedCertificatePiaRemark;
	private int ojtJoinedQId;
	private String ojtJoined;
	private String ojtJoinedRemark;
	private String ojtJoinedPiaRemark;
	private int ojtCertificateReceivedQId;
	private String ojtCertificateReceived;
	private String ojtCertificateReceivedRemark;
	private String ojtCertificateReceivedPiaRemark;
	private int ojtEntitlementReceivedQId;
	private String ojtEntitlementReceived;
	private String ojtEntitlementReceivedRemark;
	private String ojtEntitlementReceivedPiaRemark;
	private String entitlementDetails;
	private int ojtVerificationQId;
	private String ojtVerification;
	private String ojtVerificationRemark;
	private String ojtVerificationPiaRemark;
	private int performanceEvaluationPlanQId;
	private String performanceEvaluationPlan;
	private String performanceEvaluationPlanRemark;
	private String performanceEvaluationPlanPiaRemark;
	private int gotOfferLetterQId;
	private String gotOfferLetter;
	private String gotOfferLetterRemark;
	private String gotOfferLetterPiaRemark;
	private int jobJoinedQId;
	private String jobJoined;
	private String jobJoinedRemark;
	private String jobJoinedPiaRemark;
	private int salaryQId;
	private double salary;
	private String salaryRemark;
	private String salaryPiaRemark;
	private int matchWithMinimumWagesOfTheStateQId;
	private String matchWithMinimumWagesOfTheState;
	private String matchWithMinimumWagesOfTheStateRemark;
	private String matchWithMinimumWagesOfTheStatePiaRemark;
	private int candidateCurrentStatusQId;
	private String candidateCurrentStatus;
	private String candidateCurrentStatusRemark;
	private String candidateCurrentStatusPiaRemark;
	private int pssAmountDisbursedToTheCandidateQId;
	private String pssAmountDisbursedToTheCandidate;
	private String pssAmountDisbursedToTheCandidateRemark;
	private String pssAmountDisbursedToTheCandidatePiaRemark;
	private int workingMonthNumbers;
	private String reasonForNotWorking;
	private String replacementActionByPia;

}
