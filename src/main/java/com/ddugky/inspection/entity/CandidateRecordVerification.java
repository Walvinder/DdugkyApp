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
@Table(name = "ddugky_inspection_candidate_record_verification")
public class CandidateRecordVerification {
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
	
	@Column(name="poverty_proof_qid")
	private int povertyProofQid;
	
	@Column(name="poverty_proof")
	private String povertyProof;
	
	@Column(name="poverty_proof_remark")
	private String povertyProofRemark;
	
	@Column(name="poverty_proof_pia_remark")
	private String povertyProofPiaRemark;
	
	@Column(name="category_proof_qid")
	private int categoryProofQid;
	
	@Column(name="category_proof")
	private String categoryProof;
	
	@Column(name="category_proof_remark")
	private String categoryProofRemark;
	
	@Column(name="category_proof_pia_remark")
	private String categoryProofPiaRemark;
	
	@Column(name="minority_proof_qid")
	private int minorityProofQid;
	
	@Column(name="minority_proof")
	private String minorityProof;
	
	@Column(name="minority_proof_remark")
	private String minorityProofRemark;
	
	@Column(name="minority_proof_pia_remark")
	private String minorityProofPiaRemark;
	
	@Column(name="education_proof_qid")
	private int educationProofQid;
	
	@Column(name="education_proof")
	private String educationProof;
	
	@Column(name="education_proof_remark")
	private String educationProofRemark;
	
	@Column(name="education_proof_pia_remark")
	private String educationProofPiaRemark;
	
	@Column(name="pwd_proof_qid")
	private int pwdProofQid;
	
	@Column(name="pwd_proof")
	private String pwdProof;
	
	@Column(name="pwd_proof_remark")
	private String pwdProofRemark;
	
	@Column(name="pwd_proof_pia_remark")
	private String pwdProofPiaRemark;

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
	
	@Column(name="status")
	private int status;

}
