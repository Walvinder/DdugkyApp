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
@Table(name = "training_center_availability_support_infra")
public class TcAvailabilitySupportInfrasructure {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tc_suprt_infra_id")
	private Long tcSupportInfraId;
	
	@Column(name = "tc_id")
	private int tcId;
	
	@Column(name = "section_no")
	private int sectionNo;
	
	@Column(name = "sanction_order")
	private String sanctionOrder;
		
	@Column(name = "imei_no")
	private String imeiNo;
	
	@Column(name="org_id")
	private String orgId;
	
	@Column(name="hr_id")
	private int hrId;
	
	@Column(name="entity_code")
	private String entityCode;
	
	@Column(name="drinking_water")
	private String drinkingWater;
	
	@Column(name="drinking_water_image")
	private String drinkingWaterImage;
	
	@Column(name="fire_fighting_equipment")
	private String fireFightingEquipment;
	
	@Column(name="fire_fighting_equipment_image")
	private String fireFightingEquipmentImage;
	
	@Column(name="first_aid_kit")
	private String firstAidKit;
	
	@Column(name="first_aid_kit_image")
	private String firstAidKitImage;

	@Column(name = "created_on")
	private Date createdOn;

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "updated_on")
	private Date updatedOn;

	@Column(name = "updated_by")
	private String updatedBy;

}
