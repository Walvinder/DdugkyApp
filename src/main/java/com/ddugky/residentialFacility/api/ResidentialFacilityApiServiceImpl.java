package com.ddugky.residentialFacility.api;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.ddugky.SecurtiyConfig.JwtHelper.HandledException;
import com.ddugky.SecurtiyConfig.JwtHelper.LoginVo;
import com.ddugky.helper.Response;

@Service
public class ResidentialFacilityApiServiceImpl implements ResidentialFacilityApiService {

	@Autowired
	ResidentialFacilityApiRepository ResidentialFacilityApiRepo;

	@Override
	public Response<Map<String, Object>> getResFacilityData(String type, String commonVar1, String commonVar2) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {

			LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			List<Object[]> resFacilityList = null;

			if ("sanctionList".equals(type)) {
				resFacilityList = ResidentialFacilityApiRepo.getSanctionOrderList(loginVo.getOrgId());
				if (resFacilityList != null && resFacilityList.size() != 0) {
					wrappedList = resFacilityList.stream().map(c -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("sanctionOrder", c[0]);
						return map;
					}).collect(Collectors.toList());
				}
			} else if ("trainingData".equals(type)) {

				resFacilityList = ResidentialFacilityApiRepo.getTrainingList(loginVo.getOrgId(), commonVar1);
				if (resFacilityList != null && resFacilityList.size() != 0) {
					wrappedList = resFacilityList.stream().map(c -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("trainingCenterId", c[0]);
						map.put("trainingCenterName", c[1]);
						map.put("trainingCenterNature", c[2]);
						return map;
					}).collect(Collectors.toList());
				}
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getFacilityData(Integer facilityId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		List<Map<String, Object>> commonWrappedList = new ArrayList<Map<String, Object>>();

		Map<String, Object> map1 = new LinkedHashMap<String, Object>();

		try {

			//LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			List<Object[]> resFacilityList = ResidentialFacilityApiRepo.getFacilityData(facilityId);

			if (resFacilityList != null && resFacilityList.size() != 0) {
				wrappedList = resFacilityList.stream().map(c -> {
					Map<String, Object> map = new LinkedHashMap<String, Object>();
					map.put("id", c[0]);
					map.put("sanctionOrder", c[1]);
					map.put("schemeName", c[2]);
					map.put("residential_type", c[3]);
					map.put("training_centre", c[4]);
					map.put("house_no", c[5]);
					map.put("street_no1", c[6]);
					map.put("street_no2", c[7]);
					map.put("land_mark", c[8]);
					map.put("stateCode", c[9]);
					map.put("districtCode", c[10]);
					map.put("blockCode", c[11]);
					map.put("gpCode", c[12]);
					map.put("villageCode", c[13]);

					map.put("policeStation", c[14]);
					map.put("email", c[15]);
					map.put("mobile", c[16]);
					map.put("pincode", c[17]);
					map.put("residentialFacilityName", c[18]);
					map.put("typeOfArea", c[19]);
					map.put("latitude", c[20]);
					map.put("longitude", c[21]);
					map.put("categoryOfTc", c[22]);
					map.put("distBusStand", c[23]);
					map.put("distAutoStand", c[24]);
					map.put("distRailStand", c[25]);
					map.put("distFromTc", c[26]);
					map.put("wardName", c[27]);
					map.put("wardEmployeeId", c[28]);
					map.put("wardEmail", c[29]);
					map.put("wardMobile", c[30]);
					map.put("pickUpDrop", c[31]);
					map.put("wardAddress", c[32]);
					map.put("wardRemarks", c[33]);
					return map;
				}).collect(Collectors.toList());
			}

			map1.put("facilityList", wrappedList);

			wrappedList = new ArrayList<>();

			List<Object[]> infraDetails = ResidentialFacilityApiRepo.infraDetails(facilityId);

			if (infraDetails != null && infraDetails.size() != 0) {
				wrappedList = infraDetails.stream().map(c -> {
					Map<String, Object> map = new LinkedHashMap<String, Object>();
					map.put("ownership", c[0]);
					map.put("buildingArea", c[1]);
					map.put("roof", c[2]);
					map.put("plastering", c[3]);

					return map;
				}).collect(Collectors.toList());
			}

			map1.put("infraDetails", wrappedList);

			wrappedList = new ArrayList<>();

			List<Object[]> conformance = ResidentialFacilityApiRepo.conformance(facilityId);

			if (conformance != null && conformance.size() != 0) {
				wrappedList = conformance.stream().map(c -> {
					Map<String, Object> map = new LinkedHashMap<String, Object>();
					map.put("conformanceId", c[0]);
					map.put("leakages", c[1]);
					map.put("conformanceDdu", c[2]);
					map.put("protectionStairs", c[3]);
					map.put("circulatingArea", c[4]);
					map.put("corridor", c[5]);
					map.put("securingWiresDone", c[6]);
					map.put("switchBoardsPanelBoards", c[7]);
					map.put("hostelNameBoard", c[8]);
					map.put("studentEntitlementBoard", c[9]);
					map.put("contactDetailImportantPeople", c[10]);
					map.put("basicInformationBoard", c[11]);
					map.put("foodSpecificationBoard", c[12]);
					map.put("openSpaceArea", c[13]);

					return map;
				}).collect(Collectors.toList());
			}

			map1.put("conformance", wrappedList);

			wrappedList = new ArrayList<>();

			List<Object[]> livingArea = ResidentialFacilityApiRepo.livingArea(facilityId);

			if (livingArea != null && livingArea.size() != 0) {
				wrappedList = livingArea.stream().map(c -> {
					Map<String, Object> map = new LinkedHashMap<String, Object>();
					map.put("livingAreaId", c[0]);
					map.put("roomNumber", c[1]);
					map.put("roofType", c[2]);
					map.put("falseCeiling", c[3]);
					map.put("ceilingHeight", c[4]);
					map.put("length", c[5]);
					map.put("width", c[6]);
					map.put("area", c[7]);
					map.put("windowArea", c[8]);
					map.put("airConditioning", c[9]);
					map.put("cot", c[10]);
					map.put("mattress", c[11]);
					map.put("bedSheet", c[12]);
					map.put("storage", c[13]);
					map.put("infoBoard", c[14]);
					map.put("studentsPermitted", c[15]);
					map.put("lights", c[16]);
					map.put("fans", c[17]);

					return map;
				}).collect(Collectors.toList());
			}

			map1.put("livingArea", wrappedList);

			wrappedList = new ArrayList<>();

			List<Object[]> toiletsList = ResidentialFacilityApiRepo.toiletsList(facilityId.toString());

			if (toiletsList != null && toiletsList.size() != 0) {
				wrappedList = toiletsList.stream().map(c -> {
					Map<String, Object> map = new LinkedHashMap<String, Object>();
					map.put("resId", c[0]);
					map.put("type", c[1]);
					map.put("lights", c[2]);
					map.put("flooring", c[3]);
					map.put("runningWater", c[4]);
					map.put("proofFloor", c[5]);
					map.put("proofOfLight", c[6]);

					return map;
				}).collect(Collectors.toList());
			}

			map1.put("toiletsList", wrappedList);

			wrappedList = new ArrayList<>();
			// 7
			List<Object[]> nonLivingArea = ResidentialFacilityApiRepo.nonLivingArea(facilityId);

			if (nonLivingArea != null && nonLivingArea.size() != 0) {
				wrappedList = nonLivingArea.stream().map(c -> {
					Map<String, Object> map = new LinkedHashMap<String, Object>();
					map.put("nonLivingId", c[0]);
					map.put("preparedFood", c[1]);
					map.put("length", c[2]);
					map.put("width", c[3]);
					map.put("area", c[4]);
					map.put("separateAreas", c[5]);
					map.put("noOfSeats", c[6]);
					map.put("washArea", c[7]);

					return map;
				}).collect(Collectors.toList());
			}

			map1.put("nonLivingAreas", wrappedList);

			wrappedList = new ArrayList<>();
			// 8
			List<Object[]> indooreList = ResidentialFacilityApiRepo.indooreList(facilityId);

			if (indooreList != null && indooreList.size() != 0) {
				wrappedList = indooreList.stream().map(c -> {
					Map<String, Object> map = new LinkedHashMap<String, Object>();
					map.put("indooreId", c[0]);
					map.put("indoreGameName", c[1]);
					map.put("indoreGameFile", c[2]);

					return map;
				}).collect(Collectors.toList());
			}

			map1.put("indooreList", wrappedList);

			wrappedList = new ArrayList<>();

			List<Object[]> resFacilitiesAvailable = ResidentialFacilityApiRepo.resFacilitiesAvailable(facilityId);

			if (resFacilitiesAvailable != null && resFacilitiesAvailable.size() != 0) {
				wrappedList = resFacilitiesAvailable.stream().map(c -> {
					Map<String, Object> map = new LinkedHashMap<String, Object>();
					map.put("hostelId", c[0]);
					map.put("hostelsSeparated", c[1]);
					map.put("wardenCaretaker", c[2]);
					map.put("securityGuards", c[3]);
					map.put("maleDoctor", c[4]);

					return map;
				}).collect(Collectors.toList());
			}

			map1.put("resFacilitiesAvailable", wrappedList);

			wrappedList = new ArrayList<>();

			List<Object[]> supportFacilitiesAval = ResidentialFacilityApiRepo.supportFacilitiesAval(facilityId);

			if (supportFacilitiesAval != null && supportFacilitiesAval.size() != 0) {
				wrappedList = supportFacilitiesAval.stream().map(c -> {
					Map<String, Object> map = new LinkedHashMap<String, Object>();
					map.put("supportId", c[0]);
					map.put("safeDrinking", c[1]);
					map.put("firstAidKit", c[2]);
					map.put("fireFighting", c[3]);
					map.put("biometricDevice", c[4]);
					map.put("powerBackup", c[5]);
					map.put("grievanceRegister", c[6]);

					return map;
				}).collect(Collectors.toList());
			}

			map1.put("supportFacilitiesAval", wrappedList);

			wrappedList = new ArrayList<>();

			commonWrappedList.add(map1);

			response.setWrappedList(commonWrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getDataAtQTeam() {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {

			LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			List<Object[]> resFacilityList = null;

			resFacilityList = ResidentialFacilityApiRepo.getDataAtQTeam(loginVo.getOrgId());
			if (resFacilityList != null && resFacilityList.size() != 0) {
				wrappedList = resFacilityList.stream().map(c -> {
					Map<String, Object> map = new HashMap<String, Object>();
					map.put("facilityId", c[0]);
					map.put("sanctionOrder", c[1]);
					map.put("residentType", c[2]);
					map.put("tcName", c[3]);
					map.put("facilityName", c[4]);
					map.put("address", c[5]);
					map.put("remark", "");
					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getDataAtSrlm() {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {

			LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			List<Object[]> resFacilityList = null;

			resFacilityList = ResidentialFacilityApiRepo.getDataAtQTeam(loginVo.getOrgId());
			if (resFacilityList != null && resFacilityList.size() != 0) {
				wrappedList = resFacilityList.stream().map(c -> {
					Map<String, Object> map = new HashMap<String, Object>();
					map.put("facilityId", c[0]);
					map.put("sanctionOrder", c[1]);
					map.put("residentType", c[2]);
					map.put("tcName", c[3]);
					map.put("facilityName", c[4]);
					map.put("address", c[5]);
					map.put("remark", "");
					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

}
