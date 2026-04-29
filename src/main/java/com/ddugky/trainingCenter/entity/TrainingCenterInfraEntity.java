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
@Table(name = "training_center_infra")
public class TrainingCenterInfraEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tc_infra_id")
	private Long tcInfraId;
	
	@Column(name = "tc_id")
	private int tcId;
	
	@Column(name = "section_no")
	private int sectionNo;
	
	@Column(name = "sanction_order")
	private String sanctionOrder;
	
	@Column(name = "building_ownership")
	private String buildingOwnership;
	
	@Column(name = "building_area")
	private String buildingArea;
	
	@Column(name = "building_roof")
	private String buildingRoof;
	
	@Column(name = "rccpcc")
	private String rccpcc;
	
	@Column(name = "self_declaration")
	private String selfDeclaration;
	
	@Column(name="building_plan")
	private String buildingPlan;
	
	@Column(name="roof_ceiling")
	private String roofCeiling;
	
	@Column(name="wall_images")
	private String wallImage;
	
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
