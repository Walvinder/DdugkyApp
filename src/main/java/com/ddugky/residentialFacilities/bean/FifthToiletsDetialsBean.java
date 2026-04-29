package com.ddugky.residentialFacilities.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FifthToiletsDetialsBean {
	private String loginId;
    private String appVersion;
	private String imeiNo;
	private int facilityId;
	private int trainingCentre;
	private String sanctionOrder;
	private String type;
	private int lights;
	private String flooring;
	private String runningWater;
	private String runningWaterFile;
	private String proofFloor;
	private String proofLight;
}
