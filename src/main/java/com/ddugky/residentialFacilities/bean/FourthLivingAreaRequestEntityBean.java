package com.ddugky.residentialFacilities.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FourthLivingAreaRequestEntityBean {
	private String loginId;
    private String appVersion;
	private String imeiNo;
	private Integer facilityId;
    private int trainingCentre;
    private String sanctionOrder;
    
	private String roofType;
	private String falseCeiling;
	private Float ceilingHeight;
	private Float length;
	private Float width;
	private Float area;
	private Float windowArea;
	private String airConditioning;
	private Integer cot;
	private Integer mattress;
	private Integer bedSheet;
	private String storage;
	private String infoBoard;
	private Integer studentsPermitted;
	private Integer lights;
	private Integer fans;
	private String typeOfRoofFilePath;
	private String falseCeilingFilePath;
	private String ceilingHeightFilePath;
	private String areaFilePath;
	private String windowAreaFilePath;
	private String airConditioningFilePath;
	private String cotFilePath;
	private String mattressFilePath;
	private String bedSheetFilePath;
	private String storageFilePath;
	private String infoBoardFilePath;
	private String lightsFilePath;
	private String fansFilePath;

}
