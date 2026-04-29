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
@Table(name = "training_center_general_details")
public class TrainingCenterGeneralDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tc_general_id")
	private Long tcGeneralId;
	
	@Column(name = "tc_id")
	private int tcId;
	
	@Column(name = "section_no")
	private int sectionNo;
	
	@Column(name = "sanction_order")
	private String sanctionOrder;
	
	@Column(name = "sign_leakages")
	private String signLeakages;
	
	@Column(name = "sign_leakages_image")
	private String signLeakagesImage;
	
	@Column(name = "stairs_protection")
	private String stairsProtection;
	
	@Column(name = "stairs_protection_image")
	private String stairsProtectionImage;
	
	@Column(name = "ddu_conformance")
	private String dduConformance;
	
	@Column(name = "center_safety")
	private String centerSafety;
	
	@Column(name = "imei_no")
	private String imeiNo;
	
	@Column(name="org_id")
	private String orgId;
	
	@Column(name="hr_id")
	private int hrId;
	
	@Column(name="entity_code")
	private String entityCode;

	@Column(name = "created_on")
	private Date createdOn;

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "updated_on")
	private Date updatedOn;

	@Column(name = "updated_by")
	private String updatedBy;	

}
