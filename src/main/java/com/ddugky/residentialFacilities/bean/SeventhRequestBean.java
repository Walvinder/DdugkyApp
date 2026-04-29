package com.ddugky.residentialFacilities.bean;

import java.util.List;

import lombok.Data;
@Data
public class SeventhRequestBean {
	
	private Integer nonLivingId;
    private String appVersion;
	private String imeiNo;
	private int facilityId;
	private int trainingCentre;
	private String sanctionOrder;
	private String preparedFood;
	private double kitchenLength;
	private double kitchenWidth;
	private double kitchenArea;
	private String separateAreas;
	private Integer noOfSeats;
	private String washArea;
	private String tvAvailable;
	private double diningLength;
	private double diningWidth;
	private double diningArea;
	private double recreationLength;
	private double recreationWidth;
	private double recreationArea;
	private String receptionArea;
	private String preparedFoodFile;
	private String receptionAreaFile;
	private int sactionStatus;
	
	private String indoreGameName;
	private String indoreGameFile;
	List<SeventhRequestBean> finalArray;
	
	private double diningRecreationLength;
	private double diningRecreationWidth;
	private double diningRecreationArea;
	private String diningRecreationAreaFile;
	private String diningAreaFile;
	private String recreationAreaFile;

}
