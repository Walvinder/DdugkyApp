package com.ddugky.ojtPlan;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class OJTPlanRequest {
	private Long ojtPlanId;
	private Long ojtPlanConfirmationId;
	private Long ojtPlanCompletionId;

	private String piaName;
	private String sanctionOrderDate;

	private String scheme;

	private String stateCode;

	private String sanctionOrder;
	private Long noOfCandidatesInBatch;

	private String natureOfOjt;
	private Integer employerId;
	private Long batchId;
	private Integer noOfCandidatesForOjt;
	private Long noOfCandidates;

	private Integer batchSize;

	private String totalOjtDurationInHours;

	private String stipend;

	private String errorMsg;

	private String ojtLetterFileName;
	private String ojtConfirmationDate;
	private String dateOfAcceptance;
	private String candidateId;
	private Integer workPlaceId;
	//private MultipartFile ojtLetterFile;

	private Long trainingCenterId;
	private String ojtEndDate;
	private String grade;
	private String ojtStartDate;
	private String ojtCertificateIssueDate;
	//private MultipartFile ojtCompletionCertificateFile;

	private String department;
	private String supervisorName;

	private String isDailyAttendanceRecorded;
	private String isOjtConductedSameDomain;
	private String isOjtConductedAclp;
	private String isCandidateAvailable;
	private String  batchOjtStartDate;
	private String  batchOjtEndDate;
	
	private String piaCode;
	private int employeersId;
	private String month;
	private String fatherName;
	private String districtCode;
	private String trainingStartDate;
	private String trainingEndDate;
	private String verificationDate;
	private String verificationTime;
	private String candidateAvailable;
	private String reason;
	private String status;
	private String ojtStartByCandidate;
	private String todayActivity;
	private String previousActivity;
	private String isFieldLevelSupervisorNominated;
	private String supervisorInteractionTimeCount;
	private String areYouGivenSufficientInstument;
	private String areYouGivenEnoughMaterials;
	private String eligibleStipend;
	private String stipendGetting;
	private String bordingAndLoadingFacilities;
	private int candidateRollNo;
	private String latitude;
	private String longitude;
	private String verificationImage;
	private MultipartFile verificationVideo;
	private String appVersion;
	private String fieldLevelSupervisorNominatedRemark;
	private String youGivenSufficientInstumentRemark;
	private String youGivenEnoughMaterialsRemark;
	private String bordingAndLoadingFacilitiesRemark;
	private String stipendRemark;
	private String isStipendSame;
	
}
