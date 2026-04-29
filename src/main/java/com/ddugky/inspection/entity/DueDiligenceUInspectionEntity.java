package com.ddugky.inspection.entity;

import java.sql.Timestamp;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "assign_due_diligence_inspection")
public class DueDiligenceUInspectionEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "inspection_id")
	private Long inspectionId;
	
	@Column(name="inspection_code")
	private String inspectionCode;
	
	@Column(name="inspection_date")
	private LocalDate inspectionDate;
	
	@Column(name="extended_inspection_date")
	private LocalDate extendedInspectionDate;
	
	@Column(name="training_center_id")
	private int trainingCenterId;
	
	@Column(name="sanction_order")
	private String sanctionOrder;
	
	@Column(name="prn_registration_no")
	private String prnRegistrationNo;
	
	@Column(name="inspection_type")
	private String inspectionType;
	
	@Column(name="inspector_id")
	private String inspectorId;
	
	@Column(name="inspection_status")
	private String inspectionStatus;
	
	@Column(name="org_id")
	private String orgId;
	
	@Column(name="hr_id")
	private Integer hrId;
	
	@Column(name="entity_code")
	private String entityCode;
	
	@Column(name="level_cd")
	private String levelCd;
	
	@Column(name="created_on")
	private Timestamp createdOn;
	
	@Column(name="created_by")
	private String createdBy;
	
	@Column(name="updated_on")
	private Timestamp updatedOn;
	
	@Column(name="updated_by")
	private String updatedBy;
	
	@Column(name="remarks")
	private String remarks;

}
