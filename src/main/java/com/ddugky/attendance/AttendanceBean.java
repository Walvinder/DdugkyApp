package com.ddugky.attendance;

import java.util.List;
import java.util.Map;

import lombok.Data;
@Data
public class AttendanceBean {
	private int batchId;
	private int trainerCode;
	private String batchRegNo;
	private String candidateId;
	private String attandanceFlag;
	private String attendanceType;
	private String checkIn;
	private String checkOut;
	private String attandanceDate;
	private String totalHours;
	private String candidateName;
	private String appVersion;
	private String login;
	private String imeiNo;
	private String orgId;
	private String hrId;
	private String entityCode;
	private String latitute;
	private String longitute;
	private String address;
	private List<Map<String, Object>> data;

}
