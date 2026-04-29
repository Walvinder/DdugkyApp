package com.ddugky.residentialFacilities.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResidentialQteamVerificationBean {
	private String loginId;
    private String appVersion;
	private String imeiNo;
	private int trainingCentre;
	private String sanctionOrder;
    private String basicInfoStatus;
    private String basicInfoRemark;
	private String infraComplianceStatus;
	private String infraComplianceRemark;
	private String livingAreaInfoStatus;
	private String livingAreaInfoRemark;
	private String toiletStatus;
	private String toiletRemark;
	private String nonLivingAreaStatus;
	private String nonLivingAreaRemark;
	private String indoorGameStatus;
	private String indoorGameRemark;
	private String rfAvailableStatus;
	private String rfAvailableRemark;
	private String supportFacilityAvailableStatus;
	private String supportFacilityAvailableRemark;
	private Integer facilityId;
	private String addToiletStatus;
	private String addToiletRemark;
	private String latitude;
	private String longitude;

}
