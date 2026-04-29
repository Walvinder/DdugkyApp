package com.ddugky.residentialFacility.requestEntity;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;
@Data
public class FifthAndEighthFormRequest {

	private int facilityId ;
	private String type ;
	private int lights ;
	private String flooring ;
	private String runningWater ;
	
	private MultipartFile proofFloor;
	private MultipartFile proofLight;
	
	List<FifthAndEighthFormRequest> finalArray;
	
	// EIght Form Request
	private String indoreGameName ;
	private MultipartFile indoreGameFile;
	
	
}
