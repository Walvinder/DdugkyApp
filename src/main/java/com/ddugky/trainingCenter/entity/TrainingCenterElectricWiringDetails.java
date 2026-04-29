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
@Table(name = "training_center_electric_wire_details")
public class TrainingCenterElectricWiringDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tc_ec_wire_id")
	private Long tcElectricWireId;
	
	@Column(name = "tc_id")
	private int tcId;
	
	@Column(name = "section_no")
	private int sectionNo;
	
	@Column(name = "sanction_order")
	private String sanctionOrder;
	
	@Column(name = "wire_security")
	private String wireSecurity;
	
	@Column(name = "wire_security_image")
	private String wireSecurityImage;
	
	@Column(name = "switch_board")
	private String switchBoard;
	
	@Column(name = "switch_board_image")
	private String switchBoardImage;
	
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
