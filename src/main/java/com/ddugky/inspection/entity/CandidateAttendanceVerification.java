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
@Table(name = "ddugky_batch_candidate_attendance_verification")
public class CandidateAttendanceVerification {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private long id;

	@Column(name = "inspection_id")
	private int inspectionId;

	@Column(name = "batch_id")
	private int batchId;

	@Column(name = "candidate_id")
	private String candidateId;
	
	@Column(name="biomatric_attendance_qid")
	private int biomatricAttendanceQid;
	
	@Column(name="biomatric_attendance")
	private String biomatricAttendance;
	
	@Column(name="biomatric_attendance_remark")
	private String biomatricAttendanceRemark;
	
	@Column(name="biomatric_attendance_pia_remark")
	private String biomatricAttendancePiaRemark;
	
	@Column(name="attendance_counselling_qid")
	private int attendanceCounsellingQid;
	
	@Column(name="attendance_counselling")
	private String attendanceCounselling;
	
	@Column(name="attendance_counselling_remark")
	private String attendanceCounsellingRemark;
	
	@Column(name="attendance_counselling_pia_remark")
	private String attendanceCounsellingPiaRemark;
	
	@Column(name="regularly_attend_qid")
	private int regularlyAttendQid;
	
	@Column(name="regularly_attend")
	private String regularlyAttend;
	
	@Column(name="regularly_attend_remark")
	private String regularlyAttendRemark;
	
	@Column(name="regularly_attend_pia_remark")
	private String regularlyAttendPiaRemark;

	@Column(name = "level_cd")
	private String levelCd;
	
	@Column(name="org_id")
	private String orgId;
	
	@Column(name="hr_id")
	private int hrId;
	
	@Column(name="entity_code")
	private String entityCode;

	@Column(name = "created_on")
	private Timestamp createdOn;

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "updated_on")
	private Timestamp updatedOn;

	@Column(name = "updated_by")
	private String updatedBy;
	
	@Column(name = "status")
	private int status;

}
