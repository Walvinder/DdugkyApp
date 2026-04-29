package com.ddugky.residentialFacility;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ddugky.SecurtiyConfig.JwtHelper.HandledException;
import com.ddugky.SecurtiyConfig.JwtHelper.LoginVo;
import com.ddugky.helper.Response;
import com.ddugky.residentialFacility.repository.EighthRepository;
import com.ddugky.residentialFacility.repository.FacilityProgressStatusRepository;
import com.ddugky.residentialFacility.repository.FifthToiletsDetailsRepository;
import com.ddugky.residentialFacility.repository.FirstStepRepository;
import com.ddugky.residentialFacility.repository.FourthLivingRoomRepository;
import com.ddugky.residentialFacility.repository.NinthFormRepository;
import com.ddugky.residentialFacility.repository.SecondInfrsStructureRepository;
import com.ddugky.residentialFacility.repository.SeventhFormRepository;
import com.ddugky.residentialFacility.repository.TenthRepository;
import com.ddugky.residentialFacility.repository.ThirdConformanceRepository;
import com.ddugky.residentialFacility.requestEntity.EighthEntity;
import com.ddugky.residentialFacility.requestEntity.FacilityProgressStatusEntity;
import com.ddugky.residentialFacility.requestEntity.FifthAndEighthFormRequest;
import com.ddugky.residentialFacility.requestEntity.FifthToiletsDetialsEntity;
import com.ddugky.residentialFacility.requestEntity.FirstFacilityRequestEntity;
import com.ddugky.residentialFacility.requestEntity.FourthLivingAreaRequestEntity;
import com.ddugky.residentialFacility.requestEntity.NinthFormRequestEntity;
import com.ddugky.residentialFacility.requestEntity.QTeamAndSrlmDataRequest;
import com.ddugky.residentialFacility.requestEntity.SecondInfrastructureDetails;
import com.ddugky.residentialFacility.requestEntity.SeventhRequestEntity;
import com.ddugky.residentialFacility.requestEntity.TenthRequestEntity;
import com.ddugky.residentialFacility.requestEntity.ThirdConformanceOfStandard;

import jakarta.validation.ConstraintViolationException;

@Service
public class ResidentialFacilityServiceImpl implements ResidentialFacilityService {

	@Value("${LIVE_SERVER_PATH}")
	private String LIVE_SERVER_PATH;

	@Autowired
	ResidentialFacilityRepository ResidentialFacilityRepo;

	@Autowired
	FirstStepRepository FirstStepRepo;

	@Autowired
	SecondInfrsStructureRepository SecondInfrsStructureRepo;

	@Autowired
	ThirdConformanceRepository ThirdConformanceRepo;

	@Autowired
	FourthLivingRoomRepository fourthLivingRoomRepo;

	@Autowired
	FifthToiletsDetailsRepository FifthToiletsDetailsRepo;

	@Autowired
	SeventhFormRepository SeventhFormRepo;

	@Autowired
	EighthRepository EighthRepo;

	@Autowired
	NinthFormRepository NinthFormRepo;

	@Autowired
	TenthRepository TenthRepo;

	@Autowired
	FacilityProgressStatusRepository facilityProgressStatusRepo;

	@Override
	public Response<Map<String, Object>> firstStepData(MultipartFile empLetterFile,
			MultipartFile policeVerificationFile, FirstFacilityRequestEntity facility) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		Map<String, Object> map = new HashMap<>();

		try {

			LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			facility.setCreatedBy(loginVo.getLoginId());
			facility.setCreatedOn(new Date());
			facility.setOrgId(loginVo.getOrgId());
			facility.setHrId(loginVo.getHrId());
			facility.setEntityCode(loginVo.getEntityCode());
			facility.setPoliceVerificationFile("_policeVerificationFile");
			facility.setEmpLetterFile("_empLetterFile");
			facility.setStatus("OS");

			// Save Data
			FirstFacilityRequestEntity obj = FirstStepRepo.save(facility);

			upLoadFileOnServer("FirstForm-empLetterFile", empLetterFile, obj.getResFacilityId().toString());
			upLoadFileOnServer("FirstForm-policeVerificationFile", policeVerificationFile,
					obj.getResFacilityId().toString());

			// FacilityID
			map.put("facilityId", obj.getResFacilityId());

			wrappedList.add(map);

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			return response;
		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());

		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
	}

	private void upLoadFileOnServer(String fileName, MultipartFile policeVerificationFile, String primaryKey)
			throws IllegalStateException, IOException {
		if (policeVerificationFile != null) {

			File folder = new File(
					LIVE_SERVER_PATH + "ERP/RESIDENTIAL_FACILITY/" + fileName.toUpperCase().split("-")[0] + "/");
			if (!folder.exists()) {
				folder.mkdirs();
			}

			MultipartFile file = policeVerificationFile;
			file.transferTo(
					new File(LIVE_SERVER_PATH + "ERP/RESIDENTIAL_FACILITY/" + fileName.toUpperCase().split("-")[0] + "/"
							+ primaryKey + "_" + fileName.split("-")[1] + ".pdf"));
		}

	}

	@Override
	public Response<Map<String, Object>> secondStep(MultipartFile selfDeclaration, MultipartFile buildingPlan,
			MultipartFile photosBuilding, MultipartFile photosWalls, SecondInfrastructureDetails infrastructure,
			String facilityId) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		Map<String, Object> map = new HashMap<>();

		try {

			LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			// FacilityID
			infrastructure.setFacilityId(Integer.parseInt(facilityId));
			infrastructure.setCreatedBy(loginVo.getLoginId());
			infrastructure.setCreatedOn(new Date());
			infrastructure.setOrgId(loginVo.getOrgId());
			infrastructure.setHrId(loginVo.getHrId());
			infrastructure.setEntityCode(loginVo.getEntityCode());

			infrastructure.setEmpLetterFile("_empLetterFile");
			infrastructure.setBuildingPlan("_buildingPlan");
			infrastructure.setPhotosBuilding("_photosBuilding");
			infrastructure.setPhotosWalls("_photosWalls");

			// Save Data
			SecondInfrsStructureRepo.save(infrastructure);

			upLoadFileOnServer("secondForm-empLetterFile", selfDeclaration, facilityId);
			upLoadFileOnServer("secondForm-buildingPlan", buildingPlan, facilityId);
			upLoadFileOnServer("secondForm-photosBuilding", photosBuilding, facilityId);
			upLoadFileOnServer("secondForm-photosWalls", photosWalls, facilityId);

			map.put("facilityId", facilityId);

			wrappedList.add(map);

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			return response;

		} catch (ConstraintViolationException e) {
			String errorMessage = e.getConstraintViolations().stream()
					.map(cv -> cv.getPropertyPath() + ": " + cv.getMessage()).collect(Collectors.joining(", "));

			throw new HandledException(HttpStatus.BAD_REQUEST, "Validation Error: " + errorMessage);

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());

		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
	}

	@Override
	public Response<Map<String, Object>> saveThirdStep(ThirdConformanceOfStandard thirdFormDataDTO, String facilityId,
			MultipartFile leakagesProof, MultipartFile conformanceDDUProof, MultipartFile protectionStairsProof,
			MultipartFile circulatingAreaProof, MultipartFile corridorProof, MultipartFile securingWiresDoneProof,
			MultipartFile switchBoardsPanelBoardsProof, MultipartFile hostelNameBoardproof,
			MultipartFile studentEntitlementBoardproof, MultipartFile contactDetailImportantPeopleproof,
			MultipartFile basicInformationBoardproof, MultipartFile foodSpecificationBoardproof) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		Map<String, Object> map = new HashMap<>();

		try {

			LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			// FacilityID
			thirdFormDataDTO.setFacilityId(Integer.parseInt(facilityId));
			thirdFormDataDTO.setCreatedBy(loginVo.getLoginId());
			thirdFormDataDTO.setCreatedOn(new Date());
			thirdFormDataDTO.setOrgId(loginVo.getOrgId());
			thirdFormDataDTO.setHrId(loginVo.getHrId());
			thirdFormDataDTO.setEntityCode(loginVo.getEntityCode());

			thirdFormDataDTO.setLeakagesProof("_leakagesProof");
			thirdFormDataDTO.setConformanceDDUProof("_conformanceDDUProof");
			thirdFormDataDTO.setProtectionStairsProof("_protectionStairsProof");
			thirdFormDataDTO.setCirculatingAreaProof("_circulatingAreaProof");
			thirdFormDataDTO.setCorridorProof("_corridorProof");
			thirdFormDataDTO.setSecuringWiresDoneProof("_securingWiresDoneProof");
			thirdFormDataDTO.setSwitchBoardsPanelBoardsProof("_switchBoardsPanelBoardsProof");
			thirdFormDataDTO.setHostelNameBoardProof("_hostelNameBoardproof");
			thirdFormDataDTO.setStudentEntitlementBoardProof("_studentEntitlementBoardproof");
			thirdFormDataDTO.setContactDetailImportantPeopleproof("_contactDetailImportantPeopleproof");
			thirdFormDataDTO.setBasicInformationBoardproof("_basicInformationBoardproof");
			thirdFormDataDTO.setFoodSpecificationBoardproof("_foodSpecificationBoardproof");

			// Save Data
			ThirdConformanceRepo.save(thirdFormDataDTO);

			upLoadFileOnServer("thirdForm-leakagesProof", leakagesProof, facilityId);
			upLoadFileOnServer("thirdForm-conformanceDDUProof", conformanceDDUProof, facilityId);
			upLoadFileOnServer("thirdForm-protectionStairsProof", protectionStairsProof, facilityId);
			upLoadFileOnServer("thirdForm-circulatingAreaProof", circulatingAreaProof, facilityId);
			upLoadFileOnServer("thirdForm-corridorProof", corridorProof, facilityId);

			upLoadFileOnServer("thirdForm-securingWiresDoneProof", securingWiresDoneProof, facilityId);
			upLoadFileOnServer("thirdForm-switchBoardsPanelBoardsProof", switchBoardsPanelBoardsProof, facilityId);
			upLoadFileOnServer("thirdForm-hostelNameBoardproof", hostelNameBoardproof, facilityId);

			upLoadFileOnServer("thirdForm-studentEntitlementBoardproof", studentEntitlementBoardproof, facilityId);
			upLoadFileOnServer("thirdForm-contactDetailImportantPeopleproof", contactDetailImportantPeopleproof,
					facilityId);
			upLoadFileOnServer("thirdForm-basicInformationBoardproof", basicInformationBoardproof, facilityId);
			upLoadFileOnServer("thirdForm-foodSpecificationBoardproof", foodSpecificationBoardproof, facilityId);

			map.put("facilityId", facilityId);

			wrappedList.add(map);

			map.put("facilityId", facilityId);

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			return response;
		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());

		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
	}

	@Override
	public Response<Map<String, Object>> saveFourthStep(FourthLivingAreaRequestEntity fourthForm, String facilityId,
			MultipartFile typeOfRoofFile, MultipartFile falseCeilingFile, MultipartFile ceilingHeightFile,
			MultipartFile areaFile, MultipartFile windowAreaFile, MultipartFile airConditioningFile,
			MultipartFile cotFile, MultipartFile mattressFile, MultipartFile bedSheetFile, MultipartFile storageFile,
			MultipartFile infoBoardFile, MultipartFile lightsFile, MultipartFile fansFile) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		List<Map<String, Object>> wrappedList1 = new ArrayList<Map<String, Object>>();
		Map<String, Object> map = new HashMap<>();

		try {

			LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			fourthForm.setFacilityId(Integer.parseInt(facilityId));
			fourthForm.setCreatedBy(loginVo.getLoginId());
			fourthForm.setCreatedOn(new Date());
			fourthForm.setOrgId(loginVo.getOrgId());
			fourthForm.setHrId(loginVo.getHrId());
			fourthForm.setEntityCode(loginVo.getEntityCode());

			fourthForm.setTypeOfRoofFilePath("_typeOfRoofFile");
			fourthForm.setFalseCeilingFilePath("falseCeilingFile");
			fourthForm.setCeilingHeightFilePath("_ceilingHeightFile");
			fourthForm.setAreaFilePath("_areaFile");
			fourthForm.setWindowAreaFilePath("_windowAreaFile");
			fourthForm.setAirConditioningFilePath("_airConditioningFile");
			fourthForm.setCotFilePath("_cotFile");
			fourthForm.setMattressFilePath("_mattressFile");
			fourthForm.setBedSheetFilePath("_bedSheetFile");
			fourthForm.setStorageFilePath("_storageFile");
			fourthForm.setInfoBoardFilePath("_infoBoardFile");
			fourthForm.setLightsFilePath("_lightsFile");
			fourthForm.setFansFilePath("_fansFile");

			// Save Data
			fourthLivingRoomRepo.save(fourthForm);

			upLoadFileOnServer("fourthForm-typeOfRoofFile", typeOfRoofFile, facilityId);
			upLoadFileOnServer("fourthForm-falseCeilingFile", falseCeilingFile, facilityId);
			upLoadFileOnServer("fourthForm-ceilingHeightFile", ceilingHeightFile, facilityId);
			upLoadFileOnServer("fourthForm-areaFile", areaFile, facilityId);
			upLoadFileOnServer("fourthForm-windowAreaFile", windowAreaFile, facilityId);

			upLoadFileOnServer("fourthForm-airConditioningFile", airConditioningFile, facilityId);
			upLoadFileOnServer("fourthForm-cotFile", cotFile, facilityId);
			upLoadFileOnServer("fourthForm-mattressFile", mattressFile, facilityId);

			upLoadFileOnServer("fourthForm-bedSheetFile", bedSheetFile, facilityId);
			upLoadFileOnServer("fourthForm-storageFile", storageFile, facilityId);
			upLoadFileOnServer("fourthForm-infoBoardFile", infoBoardFile, facilityId);
			upLoadFileOnServer("fourthForm-lightsFile", lightsFile, facilityId);
			upLoadFileOnServer("fourthForm-fansFile", fansFile, facilityId);

			map.put("facilityId", facilityId);

			List<Object[]> getLivingArea = fourthLivingRoomRepo.getLivingArea(Integer.parseInt(facilityId));

			wrappedList1 = new ArrayList<>();

			if (getLivingArea != null && getLivingArea.size() != 0) {
				wrappedList1 = getLivingArea.stream().map(c -> {
					Map<String, Object> map1 = new HashMap<String, Object>();
					map1.put("roomNo", c[0]);
					map1.put("roomArea", c[1]);
					return map1;
				}).collect(Collectors.toList());
			}

			map.put("livingAreaList", wrappedList1);

			wrappedList.add(map);

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			return response;
		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());

		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
	}

	@Override
	public Response<Map<String, Object>> saveFifthStep(FifthAndEighthFormRequest req) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		Map<String, Object> map = new HashMap<>();

		try {
			LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			for (int i = 0; i < req.getFinalArray().size(); i++) {
				FifthToiletsDetialsEntity obj = new FifthToiletsDetialsEntity();
				// FacilityID
				obj.setFacilityId(req.getFacilityId());
				obj.setType(req.getFinalArray().get(i).getType());
				obj.setLights(req.getFinalArray().get(i).getLights());
				obj.setFlooring(req.getFinalArray().get(i).getFlooring());
				obj.setRunningWater(req.getFinalArray().get(i).getRunningWater());

				obj.setCreatedBy(loginVo.getLoginId());
				obj.setCreatedOn(new Date());
				obj.setOrgId(loginVo.getOrgId());
				obj.setHrId(loginVo.getHrId());
				obj.setEntityCode(loginVo.getEntityCode());

				obj.setProofFloor("_floorProof");
				obj.setProofLight("_lightProof");

				// Save Data
				FifthToiletsDetialsEntity save = FifthToiletsDetailsRepo.save(obj);

				upLoadFileOnServer("fifthForm-floorProof", req.getFinalArray().get(i).getProofFloor(),
						save.getResToiletId()+"_"+ req.getFacilityId());
				upLoadFileOnServer("fifthForm-lightProof", req.getFinalArray().get(i).getProofLight(),
						save.getResToiletId()+"_"+ req.getFacilityId());

			}

			wrappedList.add(map);

			map.put("facilityId", req.getFacilityId());

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			return response;
		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());

		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
	}

	@Override
	public Response<Map<String, Object>> saveSeventhStep(SeventhRequestEntity nonLiving, MultipartFile recreationFile,
			MultipartFile kitchenFile, String facilityId) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		Map<String, Object> map = new HashMap<>();

		try {

			LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			// FacilityID
			nonLiving.setFacilityId(Integer.parseInt(facilityId));
			nonLiving.setCreatedBy(loginVo.getLoginId());
			nonLiving.setCreatedOn(new Date());
			nonLiving.setOrgId(loginVo.getOrgId());
			nonLiving.setHrId(loginVo.getHrId());
			nonLiving.setEntityCode(loginVo.getEntityCode());

			//nonLiving.setRecreationFile("_recreationFile");
		//	nonLiving.setKitchenFile("_kitchenFile");

			// Save Data
			SeventhFormRepo.save(nonLiving);

			upLoadFileOnServer("seventhForm-recreationFile", recreationFile, facilityId);

			upLoadFileOnServer("seventhForm-kitchenFile", kitchenFile, facilityId);

			map.put("facilityId", facilityId);

			wrappedList.add(map);

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			return response;

		} catch (ConstraintViolationException e) {
			String errorMessage = e.getConstraintViolations().stream()
					.map(cv -> cv.getPropertyPath() + ": " + cv.getMessage()).collect(Collectors.joining(", "));

			throw new HandledException(HttpStatus.BAD_REQUEST, "Validation Error: " + errorMessage);

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());

		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
	}

	@Override
	public Response<Map<String, Object>> saveEighthStep(FifthAndEighthFormRequest req) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		Map<String, Object> map = new HashMap<>();

		try {
			LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			for (int i = 0; i < req.getFinalArray().size(); i++) {
				EighthEntity obj = new EighthEntity();
				// FacilityID
				obj.setFacilityId(req.getFacilityId());

				obj.setIndoreGameName(req.getFinalArray().get(i).getIndoreGameName());
				obj.setIndoreGameFile("_indoor_file");

				obj.setCreatedBy(loginVo.getLoginId());
				obj.setCreatedOn(new Date());
				obj.setOrgId(loginVo.getOrgId());
				obj.setHrId(loginVo.getHrId());
				obj.setEntityCode(loginVo.getEntityCode());
				// Save Data
				EighthEntity save = EighthRepo.save(obj);

				upLoadFileOnServer("eighthForm-indoreGameFile", req.getFinalArray().get(i).getIndoreGameFile(),
						save.getIndoorId()+"_"+	req.getFacilityId());

			}

			wrappedList.add(map);

			map.put("facilityId", req.getFacilityId());

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			return response;
		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());

		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
	}

	@Override
	public Response<Map<String, Object>> saveNinthStep(MultipartFile hostelsSeparatedNineFile,
			MultipartFile wardenCaretakerNineFile, MultipartFile securityGuardsNineFile,
			MultipartFile maleDoctorNineFile, NinthFormRequestEntity hostelData, String facilityId) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		Map<String, Object> map = new HashMap<>();

		try {

			LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			// FacilityID
			hostelData.setFacilityId(Integer.parseInt(facilityId));
			hostelData.setCreatedBy(loginVo.getLoginId());
			hostelData.setCreatedOn(new Date());
			hostelData.setOrgId(loginVo.getOrgId());
			hostelData.setHrId(loginVo.getHrId());
			hostelData.setEntityCode(loginVo.getEntityCode());

			hostelData.setHostelsSeparatedFile("_hostelsSeparatedFile");
			hostelData.setWardenCaretakerMaleFile("_wardenCaretakerFile");
			hostelData.setSecurityGuardsFile("_securityGuardsFile");
			hostelData.setMaleDoctorFile("_maleDoctorFile");

			// Save Data
			NinthFormRepo.save(hostelData);

			upLoadFileOnServer("ninthForm-hostelsSeparatedFile", hostelsSeparatedNineFile, facilityId);
			upLoadFileOnServer("ninthForm-wardenCaretakerFile", wardenCaretakerNineFile, facilityId);
			upLoadFileOnServer("ninthForm-securityGuardsFile", securityGuardsNineFile, facilityId);
			upLoadFileOnServer("ninthForm-maleDoctorFile", maleDoctorNineFile, facilityId);

			map.put("facilityId", facilityId);

			wrappedList.add(map);

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			return response;

		} catch (ConstraintViolationException e) {
			String errorMessage = e.getConstraintViolations().stream()
					.map(cv -> cv.getPropertyPath() + ": " + cv.getMessage()).collect(Collectors.joining(", "));

			throw new HandledException(HttpStatus.BAD_REQUEST, "Validation Error: " + errorMessage);

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());

		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
	}

	@Override
	public Response<Map<String, Object>> saveTenthStep(MultipartFile safeDrinkingFile, MultipartFile firstAidKitFile,
			MultipartFile fireFightingFile, MultipartFile biometricDeviceFile, MultipartFile powerBackupFile,
			MultipartFile grievanceRegisterFile, TenthRequestEntity supportFacility, String facilityId) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		Map<String, Object> map = new HashMap<>();

		try {

			LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			// FacilityID
			supportFacility.setFacilityId(Integer.parseInt(facilityId));
			supportFacility.setCreatedBy(loginVo.getLoginId());
			supportFacility.setCreatedOn(new Date());
			supportFacility.setOrgId(loginVo.getOrgId());
			supportFacility.setHrId(loginVo.getHrId());
			supportFacility.setEntityCode(loginVo.getEntityCode());

			supportFacility.setPowerBackupFile("_powerBackupFile");
			supportFacility.setSafeDrinkingFile("_safeDrinkingFile");
			supportFacility.setFirstAidKitFile("_firstAidKitFile");
			supportFacility.setFireFightingFile("_fireFightingFile");
			supportFacility.setBiometricDeviceFile("_biometricDeviceFile");
			supportFacility.setGrievanceRegisterFile("_grievanceRegisterFile");

			// Save Data
			TenthRepo.save(supportFacility);

			upLoadFileOnServer("tenthForm-powerBackupFile", powerBackupFile, facilityId);
			upLoadFileOnServer("tenthForm-safeDrinkingFile", safeDrinkingFile, facilityId);
			upLoadFileOnServer("tenthForm-firstAidKitFile", firstAidKitFile, facilityId);
			upLoadFileOnServer("tenthForm-fireFightingFile", fireFightingFile, facilityId);
			upLoadFileOnServer("tenthForm-biometricDeviceFile", biometricDeviceFile, facilityId);
			upLoadFileOnServer("tenthForm-grievanceRegisterFile", grievanceRegisterFile, facilityId);

			map.put("facilityId", facilityId);

			wrappedList.add(map);

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			return response;

		} catch (ConstraintViolationException e) {
			String errorMessage = e.getConstraintViolations().stream()
					.map(cv -> cv.getPropertyPath() + ": " + cv.getMessage()).collect(Collectors.joining(", "));

			throw new HandledException(HttpStatus.BAD_REQUEST, "Validation Error: " + errorMessage);

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());

		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
	}

	@Override
	public Response<Map<String, Object>> qteamAction(QTeamAndSrlmDataRequest req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		Map<String, Object> map = new HashMap<>();

		try {
			LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			if (req.getStatus().equals("A")) {
				req.setStatus("QS");
			} else {
				req.setStatus("QM");
			}

			FacilityProgressStatusEntity obj = new FacilityProgressStatusEntity();
			obj.setMovedFrom("QTEAM");
			obj.setMovedTo(req.getStatus());
			obj.setRemark(req.getRemark());
			obj.setCreated_by(loginVo.getLoginId());
			obj.setCreatedOn(new Date());

			facilityProgressStatusRepo.save(obj);

			ResidentialFacilityRepo.updateQTeamActon(loginVo.getLoginId(), req.getFacilityId(), req.getRemark(),
					req.getStatus());

			// Save Data
			map.put("facilityId", "");

			wrappedList.add(map);

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			return response;

		} catch (ConstraintViolationException e) {
			String errorMessage = e.getConstraintViolations().stream()
					.map(cv -> cv.getPropertyPath() + ": " + cv.getMessage()).collect(Collectors.joining(", "));

			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, "Validation Error: " + errorMessage);

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());

		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
	}

	@Override
	public Response<Map<String, Object>> srlmAction(QTeamAndSrlmDataRequest req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		Map<String, Object> map = new HashMap<>();

		try {

			LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			if (req.getStatus().equals("A")) {
				req.setStatus("SS");
			} else {
				req.setStatus("SM");
			}

			FacilityProgressStatusEntity obj = new FacilityProgressStatusEntity();
			obj.setMovedFrom("SRLM");
			obj.setMovedTo(req.getStatus());
			obj.setRemark(req.getRemark());
			obj.setCreated_by(loginVo.getLoginId());
			obj.setCreatedOn(new Date());

			facilityProgressStatusRepo.save(obj);

			ResidentialFacilityRepo.updateSrlmActon(loginVo.getLoginId(), req.getFacilityId(), req.getRemark(),
					req.getStatus());

			// Save Data
			map.put("facilityId", "");

			wrappedList.add(map);

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			return response;

		} catch (ConstraintViolationException e) {
			String errorMessage = e.getConstraintViolations().stream()
					.map(cv -> cv.getPropertyPath() + ": " + cv.getMessage()).collect(Collectors.joining(", "));

			throw new HandledException(HttpStatus.BAD_REQUEST, "Validation Error: " + errorMessage);

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());

		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
	}

}
