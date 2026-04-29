package com.ddugky.residentialFacilities;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ddugky.helper.Request;
import com.ddugky.helper.Response;
import com.ddugky.residentialFacilities.bean.FifthToiletsDetialsBean;
import com.ddugky.residentialFacilities.bean.FirstFacilityRequestBean;
import com.ddugky.residentialFacilities.bean.FourthLivingAreaRequestEntityBean;
import com.ddugky.residentialFacilities.bean.NinthFormRequestBean;
import com.ddugky.residentialFacilities.bean.ResidentialFacilityToiletWashroomBean;
import com.ddugky.residentialFacilities.bean.ResidentialQteamVerificationBean;
import com.ddugky.residentialFacilities.bean.SecondInfrastructureDetailsBean;
import com.ddugky.residentialFacilities.bean.SeventhRequestBean;
import com.ddugky.residentialFacilities.bean.TenthRequestBean;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/ddugkyapp")
public class ResidentialFacilitiesController {
	@Autowired
	ResidentialFacilitiesService service;

	@Autowired
	ObjectMapper objectMapper;

	@PostMapping("/getStateList")
	public ResponseEntity<?> getStateList(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getStateList(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getDistrictList")
	public ResponseEntity<?> getDistrictList(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse resp) {
		Response<Map<String, Object>> response = service.getDistrictList(req, request, resp);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getBlockList")
	public ResponseEntity<?> getBlockList(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse resp) {
		Response<Map<String, Object>> response = service.getBlockList(req, request, resp);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getGPList")
	public ResponseEntity<?> getGPList(@RequestBody Request req, HttpServletRequest request, HttpServletResponse resp) {

		Response<Map<String, Object>> response = service.getGPList(req, request, resp);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getVillageList")
	public ResponseEntity<?> getVillageList(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse resp) {
		Response<Map<String, Object>> response = service.getVillageList(req, request, resp);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/ulbList")
	public ResponseEntity<?> getUlbList(@RequestBody Request location, HttpServletRequest req, HttpServletResponse res){
		Response<Map<String,Object>> response = service.getUlbList(location, req, res);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	
	@PostMapping("/wardList")
	public ResponseEntity<?> getWardList(@RequestBody Request location, HttpServletRequest req, HttpServletResponse res){
		Response<Map<String,Object>> response = service.getUlbWardList(location, req, res);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@PostMapping("/getResidentialFacilitiesList")
	public ResponseEntity<?> getResidentialFacilitiesList(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getResidentialFacilitiesList(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getRFQteamVerificationList")
	public ResponseEntity<?> getResidentialFacilitiesQteamVerificationList(@RequestBody Request req,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getResidentialFacilitiesQteamVerificationList(req, request,
				res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getRFSRLMVerification")
	public ResponseEntity<?> getRFSRLMVerificationList(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getRFSRLMVerificationDetailsList(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getRfBasicInformation")
	public ResponseEntity<?> getRfBasicInformationDetails(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getRfBasicInformationDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getRfInfraDetailsAndComliance")
	public ResponseEntity<?> getRfInfraDetailsAndComliance(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getRfInfraDetailsAndComliance(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getRfLivingAreaInformation")
	public ResponseEntity<?> getRfLivingAreaInformation(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getRfLivingAreaInformation(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/livingRoomListView")
	public ResponseEntity<?> livingRoomListView(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.livingRoomListView(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/deleteLivingRoom")
	public ResponseEntity<?> deleteLivingRoom(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.deleteLivingRoom(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getRfToiletRoomInformation")
	public ResponseEntity<?> getRfToiletRoomInformation(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getRfToiletRoomInformation(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/toiletRoomListView")
	public ResponseEntity<?> toiletRoomListView(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.toiletRoomListView(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/toiletSectionListView")
	public ResponseEntity<?> toiletSectionListView(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.toiletSectionListView(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/deleteToiletRoom")
	public ResponseEntity<?> deleteToiletRoom(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.deleteToiletRoom(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getRfNonLivingAreaInformation")
	public ResponseEntity<?> getRfNonLivingAreaInformation(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getRfNonLivingAreaInformation(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getRfIndoorGameDetails")
	public ResponseEntity<?> getRfIndoorGameDetails(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getRfIndoorGameDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/indoorGameListView")
	public ResponseEntity<?> indoorGameListView(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.indoorGameListView(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/deleteIndoorGame")
	public ResponseEntity<?> deleteIndoorGame(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.deleteIndoorGame(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/getResidentialFacilitiesAvailable")
	public ResponseEntity<?> getResidentialFacilitiesAvailable(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getResidentialFacilitiesAvailable(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/getRFSupportFacilitiesAvailable")
	public ResponseEntity<?> getRFSupportFacilitiesAvailable(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getRFSupportFacilitiesAvailable(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/getRFSectionStatus")
	public ResponseEntity<?> getRFSectionStatus(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getRFSectionStatus(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/getResidentialList")
	public ResponseEntity<?> getResidentialList(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getResidentialList(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/getToiletCountList")
	public ResponseEntity<?> getToiletCountList(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getToiletCountList(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	
	@PostMapping("/getToiletWashbasinDetails")
	public ResponseEntity<?> getToiletWashbasinDetails(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getToiletWashbasinDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	/*-------------------------------Insert APIs----------------------------------------*/
	
	@PostMapping("/saveInitialResidentialFacility")
	public ResponseEntity<?> saveInitialResidentialFacility(@RequestBody FirstFacilityRequestBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.saveInitialResidentialFacility(rfRequest, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertRfBasicInformation")
	public ResponseEntity<?> insertRfBasicInformation(@RequestBody FirstFacilityRequestBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.saveRfBasicInformation(rfRequest, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertRfInfraDetailsAndComliance")
	public ResponseEntity<?> insertRfInfraDetailsAndComliance(@RequestBody SecondInfrastructureDetailsBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.insertRfInfraDetailsAndComliance(rfRequest, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertRfLivingAreaInformation")
	public ResponseEntity<?> insertRfLivingAreaInformation(@RequestBody FourthLivingAreaRequestEntityBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.insertRfLivingAreaInformation(rfRequest, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertRfToiletRoomInformation")
	public ResponseEntity<?> insertRfToiletRoomInformation(@RequestBody FifthToiletsDetialsBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.insertRfToiletRoomInformation(rfRequest, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertRfNonLivingAreaInformation")
	public ResponseEntity<?> insertRfNonLivingAreaInformation(@RequestBody SeventhRequestBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.insertRfNonLivingAreaInformation(rfRequest, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertRfIndoorGameDetails")
	public ResponseEntity<?> insertRfIndoorGameDetails(@RequestBody SeventhRequestBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.insertRfIndoorGameDetails(rfRequest, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertResidentialFacilitiesAvailable")
	public ResponseEntity<?> insertResidentialFacilitiesAvailable(@RequestBody NinthFormRequestBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.insertResidentialFacilitiesAvailable(rfRequest, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertRFSupportFacilitiesAvailable")
	public ResponseEntity<?> insertRFSupportFacilitiesAvailable(@RequestBody TenthRequestBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.insertRFSupportFacilitiesAvailable(rfRequest, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/insertRFFinalSubmission")
	public ResponseEntity<?> insertRFFinalSubmission(@RequestBody Request rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.insertRFFinalSubmission(rfRequest, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/insertRFQteamVerification")
	public ResponseEntity<?> insertRFQteamVerification(@RequestBody ResidentialQteamVerificationBean req,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.insertRFQteamVerification(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/insertRFSrlmVerification")
	public ResponseEntity<?> insertRFSrlmVerification(@RequestBody ResidentialQteamVerificationBean req,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.insertRFSrlmVerification(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertRfToiletWashRoomDetail")
	public ResponseEntity<?> insertRfToiletWashRoomDetail(@RequestBody ResidentialFacilityToiletWashroomBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.insertRfToiletWashRoomDetail(rfRequest, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

}


