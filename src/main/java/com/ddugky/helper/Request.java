package com.ddugky.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Request {
	private String loginId;
	private String password;
	private String appVersion;
	private String orgCode;
	private String moduleCd;
	private String officialCode;
	private int batchId;
	private String imeiNo;
	private String entityCode;
	private String isFaceRegistered;
	private String tcId;
	private String roomType;
	private int roomNo;
	private String sanctionOrder;
	
	private String stateCode;
	private String districtCode;
	private String blockCode;
	private String gpCode;
	private Integer facilityId;
	private Integer livingRoomId;
	private Integer rfToiletId;
	private Integer indoorId;
	private String toiletType;
	private String ulbCode;
	private String lgdDistrictCode;
	

	private Integer captiveEmpanelmentId;
	private String prnNo;
	private int trainingCenterId;
	private int ojtId;
	private String candidateId;
	private int inspectionId;
	private int previousInspectionId;
	private int subjectId;
	private int trainerCode;
	private String subject;
	private String finalRemark;
}
