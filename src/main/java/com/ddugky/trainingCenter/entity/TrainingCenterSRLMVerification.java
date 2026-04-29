package com.ddugky.trainingCenter.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "training_center_srlm_verification")
public class TrainingCenterSRLMVerification {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tc_srlm_id")
	private Long tcSrlmId;
	
	@Column(name = "tc_id")
	private int tcId;
	
	@Column(name="org_id")
	private String orgId;
	
	@Column(name="hr_id")
	private int hrId;
	
	@Column(name = "sanction_order")
	private String sanctionOrder;
	
	@Column(name="entity_code")
	private String entityCode;
	
	@Column(name = "imei_no")
	private String imeiNo;
	
	@Column(name = "tc_info_status")
	private String tcInfoStatus;
	
	@Column(name = "tc_info_remark")
	private String tcInfoRemark;
	
	@Column(name = "tc_infra_status")
	private String tcInfraStatus;
	
	@Column(name = "tc_infra_remark")
	private String tcInfraRemark;
	
	@Column(name = "tc_academic_status")
	private String tcAcademicStatus;
	
	@Column(name="tc_academic_remark")
	private String tcAcademicRemark;
	
	@Column(name="tc_toilet_status")
	private String tcToiletStatus;
	
	@Column(name="tc_toilet_remark")
	private String tcToiletRemark;	
	
	@Column(name="tc_desc_other_area_status")
	private String tcDescOtherAreaStatus;
	
	@Column(name="tc_desc_other_area_remark")
	private String tcDescOtherAreaRemark;	
	
	@Column(name="tc_learning_material_status")
	private String tcLearningMaterialStatus;
	
	@Column(name="tc_learning_material_remark")
	private String tcLearningMaterialRemark;	
	
	@Column(name="tc_gd_status")
	private String tcGdStatus;
	
	@Column(name="tc_gd_remark")
	private String tcGdRemark;	
	
	@Column(name="tc_ec_wiring_status")
	private String tcEcWiringStatus;
	
	@Column(name="tc_ec_wiring_remark")
	private String tcEcWiringRemark;	
	
	@Column(name="tc_signage_info_status")
	private String tcSignageInfoStatus;
	
	@Column(name="tc_signage_info_remark")
	private String tcSignageInfoRemark;	
	
	@Column(name="tc_ip_enable_status")
	private String tcIpEnableStatus;
	
	@Column(name="tc_ip_enable_remark")
	private String tcIpEnableRemark;	
	
	@Column(name="tc_common_equipment_status")
	private String tcCommonEquipmentStatus;
	
	@Column(name="tc_common_equipment_remark")
	private String tcCommonEquipmentRemark;	
	
	@Column(name="tc_support_infra_status")
	private String tcSupportInfraStatus;
	
	@Column(name="tc_support_infra_remark")
	private String tcSupportInfraRemark;	
	
	@Column(name="tc_standard_form_status")
	private String tcStandardFormStatus;
	
	@Column(name="tc_standard_form_remark")
	private String tcStandardFormRemark;	

	@Column(name = "created_on")
	private Date createdOn;

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "updated_on")
	private Date updatedOn;

	@Column(name = "updated_by")
	private String updatedBy;

	@Column(name = "latitude")
	private String latitude;

	@Column(name = "longitude")
	private String longitude;
	
	@Column(name = "tc_capacity_by_srlm")
	private int tcCapacityBySrlm;
	
	@Column(name = "capacity_remark")
	private String capacityRemark;
}
