package com.ddugky.inspection.modal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecordVerificationRequest {
	private String appVersion;
	private int inspectionId;
	private String candidateId;
	private int batchId;
	private int povertyProofQid;
	private String povertyProof;
	private String povertyProofRemark;
	private String povertyProofPiaRemark;
	private int categoryProofQid;
	private String categoryProof;
	private String categoryProofRemark;
	private String categoryProofPiaRemark;
	private int minorityProofQid;
	private String minorityProof;
	private String minorityProofRemark;
	private String minorityProofPiaRemark;
	private int educationProofQid;
	private String educationProof;
	private String educationProofRemark;
	private String educationProofPiaRemark;
	private int pwdProofQid;
	private String pwdProof;
	private String pwdProofRemark;
	private String pwdProofPiaRemark;
	
	private int biomatricAttendanceQid;
	private String biomatricAttendance;
	private String biomatricAttendanceRemark;
	private String biomatricAttendancePiaRemark;
	private int attendanceCounsellingQid;
	private String attendanceCounselling;
	private String attendanceCounsellingRemark;
	private String attendanceCounsellingPiaRemark;
	private int regularlyAttendQid;
	private String regularlyAttend;
	private String regularlyAttendRemark;
	private String regularlyAttendPiaRemark;

}
