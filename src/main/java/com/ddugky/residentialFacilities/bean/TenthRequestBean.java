package com.ddugky.residentialFacilities.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TenthRequestBean {
	private String loginId;
    private String appVersion;
	private String imeiNo;
	private int facilityId;
	private int trainingCentre;
	private String sanctionOrder;
	
	private String safeDrinking;
	private String firstAidKit;
	private String fireFighting;
	private String biometricDevice;
	private String powerBackup;
	private String grievanceRegister;
	private String powerBackupFile;
	private String safeDrinkingFile;
	private String firstAidKitFile;
	private String fireFightingFile;
	private String biometricDeviceFile;
	private String grievanceRegisterFile;

}
