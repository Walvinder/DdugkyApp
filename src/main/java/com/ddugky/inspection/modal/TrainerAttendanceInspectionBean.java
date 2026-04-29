package com.ddugky.inspection.modal;

import lombok.Data;

@Data
public class TrainerAttendanceInspectionBean {
	private String appVersion;
	private int inspectionId;
	private int trainerCode;

	private int trainerAttendanceMatchQid;
	private String trainerAttendanceMatch;
	private String trainerAttendanceMatchRemark;
	private String trainerAttendanceMatchPiaRemark;

	private int trainerCounsellingArrangedQid;
	private String trainerCounsellingArranged;
	private String trainerCounsellingArrangedRemark;
	private String trainerCounsellingArrangedPiaRemark;

	private int trainerEntryExitAclpQid;
	private String trainerEntryExitAclp;
	private String trainerEntryExitAclpRemark;
	private String trainerEntryExitAclpPiaRemark;
	
	private int replacementArrangementQid;
	private String replacementArrangement;
	private String replacementArrangementRemark;
	private String replacementArrangementPiaRemark;
}
