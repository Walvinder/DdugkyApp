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
@Table(name = "inspection_previous_batch_candidate_details")
public class DueDiligencePreviousBatchCandidates {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private long id;
	
	@Column(name = "inspection_id")
	private int inspectionId;
	
	@Column(name="batch_id")
	private int batchId;
	
	@Column(name="candidate_id")
	private String candidateId;
	
	@Column(name="candidate_name")
	private String candidateName;
	
	@Column(name="roll_No")
	private int rollNo;
	
	@Column(name="mobile_no")
	private String mobileNo;
	
	@Column(name="state_name")
	private String stateName;

	@Column(name = "level_cd")
	private String levelCd;
	
	@Column(name="org_id")
	private String orgId;
	
	@Column(name="hr_id")
	private int hrId;
	
	@Column(name="entity_code")
	private String entityCode;
	
	@Column(name="created_on")
	private Timestamp createdOn;
	
	@Column(name="created_by")
	private String createdBy;
	
	@Column(name="updated_on")
	private Timestamp updatedOn;
	
	@Column(name="updated_by")
	private String updatedBy;
}
