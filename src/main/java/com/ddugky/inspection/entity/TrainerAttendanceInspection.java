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
@Table(name = "ddugky_inspection_trainer_attendance")
public class TrainerAttendanceInspection {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
	
	@Column(name = "inspection_id")
	private int inspectionId;
	
	@Column(name="trainer_code")
	private int trainerCode;

    @Column(name="trainer_attendance_match_qid")
    private int trainerAttendanceMatchQid;

    @Column(name="trainer_attendance_match")
    private String trainerAttendanceMatch;

    @Column(name="trainer_attendance_match_remark")
    private String trainerAttendanceMatchRemark;

    @Column(name="trainer_attendance_match_pia_remark")
    private String trainerAttendanceMatchPiaRemark;

    @Column(name="trainer_counselling_arranged_qid")
    private int trainerCounsellingArrangedQid;

    @Column(name="trainer_counselling_arranged")
    private String trainerCounsellingArranged;

    @Column(name="trainer_counselling_arranged_remark")
    private String trainerCounsellingArrangedRemark;

    @Column(name="trainer_counselling_arranged_pia_remark")
    private String trainerCounsellingArrangedPiaRemark;

    @Column(name="trainer_entry_exit_aclp_qid")
    private int trainerEntryExitAclpQid;

    @Column(name="trainer_entry_exit_aclp")
    private String trainerEntryExitAclp;

    @Column(name="trainer_entry_exit_aclp_remark")
    private String trainerEntryExitAclpRemark;

    @Column(name="trainer_entry_exit_aclp_pia_remark")
    private String trainerEntryExitAclpPiaRemark;
    
    @Column(name="replacement_arrangement_qid")
    private Integer replacementArrangementQid;

    @Column(name="replacement_arrangement")
    private String replacementArrangement;

    @Column(name="replacement_arrangement_remark")
    private String replacementArrangementRemark;

    @Column(name="replacement_arrangement_pia_remark")
    private String replacementArrangementPiaRemark;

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
