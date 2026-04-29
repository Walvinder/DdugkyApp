package com.ddugky.residentialFacilities.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NinthFormRequestBean {
	private String loginId;
    private String appVersion;
	private String imeiNo;
	private int facilityId;
	private int trainingCentre;
	private String sanctionOrder;
	private String hostelsSeparated;
	private String wardenCaretakerMale;
	private String wardenCaretakerFemale;
	private String securityGuards;
	private String maleDoctor;
	private String femaleDoctor;
	private String hostelsSeparatedFile;
	private String wardenCaretakerMaleFile;
	private String wardenCaretakerFemaleFile;
	private String securityGuardsFile;
	private String maleDoctorFile;
	private String femaleDoctorFile;

}
