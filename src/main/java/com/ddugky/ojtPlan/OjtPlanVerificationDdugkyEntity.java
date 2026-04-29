package com.ddugky.ojtPlan;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "ojt_plan_verification_ddugky", schema = "public")
public class OjtPlanVerificationDdugkyEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ojt_plan_verification_ddugky_id")
	private Long ojtPlanVerificationDdugkyId;

	@Column(name = "ojt_plan_id")
	private Long ojtPlanId;

	@Column(name = "sanction_order")
	private String sanctionOrder;

	@Column(name = "pia_code")
	private String piaCode;

	@Column(name = "training_center_id")
	private Long trainingCenterId;

	@Column(name = "batch_id")
	private Long batchId;

	@Column(name = "workplace_id")
	private int workplaceId;

	@Column(name = "employeers_id")
	private int employeersId;

	@Column(name = "month")
	private String month;

	@Column(name = "candidate_id")
	private String candidateId;

	@Column(name = "father_name")
	private String fatherName;

	@Column(name = "district_code")
	private String districtCode;

	@Column(name = "training_start_date")
	private LocalDate trainingStartDate;

	@Column(name = "training_end_date")
	private LocalDate trainingEndDate;

	@Column(name = "ojt_start_date")
	private LocalDate ojtStartDate;

	@Column(name = "ojt_end_date")
	private LocalDate ojtEndDate;

	@Column(name = "verification_date")
	private LocalDate verificationDate;

	@Column(name = "verification_time")
	private String verificationTime;

	@Column(name = "candidate_available")
	private String candidateAvailable;

	@Column(name = "reason")
	private String reason;

	@Column(name = "ojt_start_by_candidate")
	private String ojtStartByCandidate;

	@Column(name = "today_activity")
	private String todayActivity;

	@Column(name = "previous_activity")
	private String previousActivity;

	@Column(name = "is_field_level_supervisor_nominated")
	private String isFieldLevelSupervisorNominated;

	@Column(name = "supervisor_interaction_time_count")
	private String supervisorInteractionTimeCount;

	@Column(name = "are_you_given_sufficient_instument")
	private String areYouGivenSufficientInstument;

	@Column(name = "are_you_given_enough_materials")
	private String areYouGivenEnoughMaterials;

	@Column(name = "eligible_stipend")
	private String eligibleStipend;

	@Column(name = "stipend_getting")
	private String stipendGetting;

	@Column(name = "bording_and_loading_facilities")
	private String bordingAndLoadingFacilities;

	@Column(name = "candidate_roll_no")
	private int candidateRollNo;

	@Column(name = "latitude")
	private String latitude;

	@Column(name = "longitude")
	private String longitude;

	@Column(name = "verification_image")
	private String verificationImage;
	
	@Column(name = "verification_video")
	private String verificationVideo;
	
	@Column(name = "status")
	private String status;

	@Column(name = "hr_id")
	private String hrId;

	@Column(name = "org_id")
	private String orgId;

	@Column(name = "entity_code")
	private String entityCode;

	@CreationTimestamp
	private LocalDateTime created_on = LocalDateTime.now();

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "updated_on")
	private LocalDateTime updatedOn;

	@Column(name = "updated_by")
	private String updatedBy;
	
	@Column(name = "field_level_supervisor_nominated_remark")
	private String fieldLevelSupervisorNominatedRemark;
	
	@Column(name = "you_given_sufficient_instument_remark")
	private String youGivenSufficientInstumentRemark;
	
	@Column(name = "you_given_enough_materials_remark")
	private String youGivenEnoughMaterialsRemark;
	
	@Column(name = "bording_and_loading_facilities_remark")
	private String bordingAndLoadingFacilitiesRemark;
	
	@Column(name = "stipend_remark")
	private String stipendRemark;
	
	@Column(name = "is_stipend_same")
	private String isStipendSame;
}
