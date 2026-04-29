package com.ddugky.residentialFacility;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ddugky.helper.Response;
import com.ddugky.residentialFacility.requestEntity.FifthAndEighthFormRequest;
import com.ddugky.residentialFacility.requestEntity.FirstFacilityRequestEntity;
import com.ddugky.residentialFacility.requestEntity.FourthLivingAreaRequestEntity;
import com.ddugky.residentialFacility.requestEntity.NinthFormRequestEntity;
import com.ddugky.residentialFacility.requestEntity.QTeamAndSrlmDataRequest;
import com.ddugky.residentialFacility.requestEntity.SecondInfrastructureDetails;
import com.ddugky.residentialFacility.requestEntity.SeventhRequestEntity;
import com.ddugky.residentialFacility.requestEntity.TenthRequestEntity;
import com.ddugky.residentialFacility.requestEntity.ThirdConformanceOfStandard;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/ddugky")
public class ResidentialFacilityController {

	@Autowired

	ResidentialFacilityService residentialFacilityService;
	// 2. Save PDF file to disk
//	if (!file.isEmpty()) {
//		String fileName = System.currentTimeMillis() + "_" + StringUtils.cleanPath(file.getOriginalFilename());
//		Path filePath = Paths.get(uploadDir + File.separator + fileName);
//		Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
//
//		facility.setPdfFilePath(filePath.toString());
//	}

	// 3. Save to DB
	// Facility saved = facilityRepository.save(facility);

	@Autowired
	ObjectMapper objectMapper;

	/*
	 * @RequestParam("empLetterFile")
	 * 
	 * @RequestParam("policeVerificationFile")
	 */

	@PostMapping("/firstStep")
	public ResponseEntity<?> firstStepData(MultipartFile empLetterFile, MultipartFile policeVerificationFile,
			@RequestParam("facility") String facilityJson) throws JsonMappingException, JsonProcessingException {
		// 1. Parse JSON to Facility object
		FirstFacilityRequestEntity facility = objectMapper.readValue(facilityJson, FirstFacilityRequestEntity.class);

//			projectRegistrationFirstValidator.validate(req, errors);
//
//			if (errors.hasErrors()) {
//				throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, errors.getFieldErrors());
//			}

		Response<Map<String, Object>> response = residentialFacilityService.firstStepData(empLetterFile,
				policeVerificationFile, facility);

		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);

	}

	@PostMapping("/saveSecondStep")
	public ResponseEntity<?> secondStep(@Validated MultipartFile selfDeclaration, MultipartFile buildingPlan,
			MultipartFile photosBuilding, MultipartFile photosWalls, String secondForm, String facilityId)
			throws JsonMappingException, JsonProcessingException {
		// 1. Parse JSON to Facility object
		SecondInfrastructureDetails infrastructure = objectMapper.readValue(secondForm,
				SecondInfrastructureDetails.class);

		Response<Map<String, Object>> response = residentialFacilityService.secondStep(selfDeclaration, buildingPlan,
				photosBuilding, photosWalls, infrastructure, facilityId);

		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	/*
	 * @RequestParam(value = "leakagesProof", required = false)
	 * 
	 * @RequestParam(value = "conformanceDDUProof", required = false)
	 * 
	 * @RequestParam(value = "protectionStairsProof", required = false)
	 * 
	 * @RequestParam(value = "circulatingAreaProof", required = false)
	 * 
	 * @RequestParam(value = "corridorProof", required = false)
	 * 
	 * @RequestParam(value = "securingWiresDoneProof", required = false)
	 * 
	 * @RequestParam(value = "switchBoardsPanelBoardsProof", required = false)
	 * 
	 * @RequestParam(value = "hostelNameBoardproof", required = false)
	 * 
	 * @RequestParam(value = "studentEntitlementBoardproof", required = false)
	 * 
	 * @RequestParam(value = "contactDetailImportantPeopleproof", required = false)
	 * 
	 * @RequestParam(value = "basicInformationBoardproof", required = false)
	 * 
	 * @RequestParam(value = "foodSpecificationBoardproof", required = false)
	 * 
	 * @RequestParam("thirdForm")
	 */

	@PostMapping("/saveThirdStep")
	public ResponseEntity<?> saveThirdStep(String thirdForm, String facilityId,

			MultipartFile leakagesProof, MultipartFile conformanceDDUProof, MultipartFile protectionStairsProof,
			MultipartFile circulatingAreaProof, MultipartFile corridorProof, MultipartFile securingWiresDoneProof,
			MultipartFile switchBoardsPanelBoardsProof, MultipartFile hostelNameBoardproof,
			MultipartFile studentEntitlementBoardproof, MultipartFile contactDetailImportantPeopleproof,
			MultipartFile basicInformationBoardproof, MultipartFile foodSpecificationBoardproof

	) throws JsonMappingException, JsonProcessingException {

		ThirdConformanceOfStandard thirdFormDataDTO = objectMapper.readValue(thirdForm,
				ThirdConformanceOfStandard.class);

		Response<Map<String, Object>> response = residentialFacilityService.saveThirdStep(thirdFormDataDTO, facilityId,
				leakagesProof, conformanceDDUProof, protectionStairsProof, circulatingAreaProof, corridorProof,
				securingWiresDoneProof, switchBoardsPanelBoardsProof, hostelNameBoardproof,
				studentEntitlementBoardproof, contactDetailImportantPeopleproof, basicInformationBoardproof,
				foodSpecificationBoardproof);

		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/saveFourthStep")
	public ResponseEntity<?> saveFourthStep(String fourthForm, String facilityId, MultipartFile typeOfRoofFile,
			MultipartFile falseCeilingFile, MultipartFile ceilingHeightFile, MultipartFile areaFile,
			MultipartFile windowAreaFile, MultipartFile airConditioningFile, MultipartFile cotFile,
			MultipartFile mattressFile, MultipartFile bedSheetFile, MultipartFile storageFile,
			MultipartFile infoBoardFile, MultipartFile lightsFile, MultipartFile fansFile)
			throws JsonMappingException, JsonProcessingException {
		FourthLivingAreaRequestEntity fourthFormData = objectMapper.readValue(fourthForm,
				FourthLivingAreaRequestEntity.class);

		Response<Map<String, Object>> response = residentialFacilityService.saveFourthStep(fourthFormData, facilityId,
				typeOfRoofFile, falseCeilingFile, ceilingHeightFile, areaFile, windowAreaFile, airConditioningFile,
				cotFile, mattressFile, bedSheetFile, storageFile, infoBoardFile, lightsFile, fansFile);

		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/saveFifthStep")
	public ResponseEntity<?> saveFifthStep(@ModelAttribute FifthAndEighthFormRequest req) {

		Response<Map<String, Object>> response = residentialFacilityService.saveFifthStep(req);

		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/saveSeventhStep")
	public ResponseEntity<?> saveSeventhStep(@Validated MultipartFile recreationFile, MultipartFile kitchenFile,
			String nonLivingAreas, String facilityId) throws JsonMappingException, JsonProcessingException {
		SeventhRequestEntity nonLiving = objectMapper.readValue(nonLivingAreas, SeventhRequestEntity.class);

		Response<Map<String, Object>> response = residentialFacilityService.saveSeventhStep(nonLiving, recreationFile,
				kitchenFile, facilityId);

		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/saveEightStep")
	public ResponseEntity<?> saveEighthStep(@ModelAttribute FifthAndEighthFormRequest req) {
		try {

			Response<Map<String, Object>> response = residentialFacilityService.saveEighthStep(req);

			return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.badRequest().body("Error processing request: " + e.getMessage());
		}
	}

	@PostMapping("/saveNinthStep")
	public ResponseEntity<?> saveNinthStep(@Validated MultipartFile hostelsSeparatedNineFile,
			MultipartFile wardenCaretakerNineFile, MultipartFile securityGuardsNineFile,
			MultipartFile maleDoctorNineFile, String ninthFormData, String facilityId)
			throws JsonMappingException, JsonProcessingException {
		NinthFormRequestEntity hostelData = objectMapper.readValue(ninthFormData, NinthFormRequestEntity.class);

		Response<Map<String, Object>> response = residentialFacilityService.saveNinthStep(hostelsSeparatedNineFile,
				wardenCaretakerNineFile, securityGuardsNineFile, maleDoctorNineFile, hostelData, facilityId);

		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);

	}

	@PostMapping("/saveTenthStep")
	public ResponseEntity<?> saveTenthStep(@Validated MultipartFile safeDrinkingFile, MultipartFile firstAidKitFile,
			MultipartFile fireFightingFile, MultipartFile biometricDeviceFile, MultipartFile powerBackupFile,
			MultipartFile grievanceRegisterFile, String tenthFormData, String facilityId)
			throws JsonMappingException, JsonProcessingException {
		TenthRequestEntity supportFacility = objectMapper.readValue(tenthFormData, TenthRequestEntity.class);

		Response<Map<String, Object>> response = residentialFacilityService.saveTenthStep(safeDrinkingFile,
				firstAidKitFile, fireFightingFile, biometricDeviceFile, powerBackupFile, grievanceRegisterFile,
				supportFacility, facilityId);

		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	
	/// Q Team 
	
	
	@PostMapping("/qteamAction")
	public ResponseEntity<?> qteamAction(@RequestBody QTeamAndSrlmDataRequest req)
			throws JsonMappingException, JsonProcessingException {

		Response<Map<String, Object>> response = residentialFacilityService.qteamAction(req);

		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	 
	
	@PostMapping("/srlmAction")
	public ResponseEntity<?> srlmAction(@RequestBody QTeamAndSrlmDataRequest req)
			throws JsonMappingException, JsonProcessingException {
		
		Response<Map<String, Object>> response = residentialFacilityService.srlmAction(req);
		
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

}
