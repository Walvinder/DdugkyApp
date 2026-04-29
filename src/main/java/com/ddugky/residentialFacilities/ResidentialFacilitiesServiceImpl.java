package com.ddugky.residentialFacilities;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.ddugky.SecurtiyConfig.JwtHelper.LoginVo;
import com.ddugky.helper.MyConstant;
import com.ddugky.helper.MyConstants;
import com.ddugky.helper.Request;
import com.ddugky.helper.Response;
import com.ddugky.login.LoginRepository;
import com.ddugky.residentialFacilities.bean.FifthToiletsDetialsBean;
import com.ddugky.residentialFacilities.bean.FirstFacilityRequestBean;
import com.ddugky.residentialFacilities.bean.FourthLivingAreaRequestEntityBean;
import com.ddugky.residentialFacilities.bean.NinthFormRequestBean;
import com.ddugky.residentialFacilities.bean.ResidentialFacilityToiletWashroomBean;
import com.ddugky.residentialFacilities.bean.ResidentialQteamVerificationBean;
import com.ddugky.residentialFacilities.bean.SecondInfrastructureDetailsBean;
import com.ddugky.residentialFacilities.bean.SeventhRequestBean;
import com.ddugky.residentialFacilities.bean.TenthRequestBean;
import com.ddugky.residentialFacility.repository.EighthRepository;
import com.ddugky.residentialFacility.repository.FifthToiletsDetailsRepository;
import com.ddugky.residentialFacility.repository.FirstStepRepository;
import com.ddugky.residentialFacility.repository.FourthLivingRoomRepository;
import com.ddugky.residentialFacility.repository.NinthFormRepository;
import com.ddugky.residentialFacility.repository.ResidentialFacilityToiletWashroomRepository;
import com.ddugky.residentialFacility.repository.ResidentialQteamVerificationRepository;
import com.ddugky.residentialFacility.repository.ResidentialSrlmVerificationRepository;
import com.ddugky.residentialFacility.repository.SecondInfrsStructureRepository;
import com.ddugky.residentialFacility.repository.SeventhFormRepository;
import com.ddugky.residentialFacility.repository.TenthRepository;
import com.ddugky.residentialFacility.repository.ThirdConformanceRepository;
import com.ddugky.residentialFacility.requestEntity.EighthEntity;
import com.ddugky.residentialFacility.requestEntity.FifthToiletsDetialsEntity;
import com.ddugky.residentialFacility.requestEntity.FirstFacilityRequestEntity;
import com.ddugky.residentialFacility.requestEntity.FourthLivingAreaRequestEntity;
import com.ddugky.residentialFacility.requestEntity.NinthFormRequestEntity;
import com.ddugky.residentialFacility.requestEntity.ResidentialFacilityToiletWashroomEntity;
import com.ddugky.residentialFacility.requestEntity.ResidentialQteamVerificationEntity;
import com.ddugky.residentialFacility.requestEntity.ResidentialSrlmVerificationEntity;
import com.ddugky.residentialFacility.requestEntity.SecondInfrastructureDetails;
import com.ddugky.residentialFacility.requestEntity.SeventhRequestEntity;
import com.ddugky.residentialFacility.requestEntity.TenthRequestEntity;
import com.ddugky.residentialFacility.requestEntity.ThirdConformanceOfStandard;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class ResidentialFacilitiesServiceImpl implements ResidentialFacilitiesService {

	@Autowired
	LoginRepository logrepo;

	@Autowired
	ResidentialFacilitiesRepository repo;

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
	ResidentialFacilityToiletWashroomRepository toiletsDetailsRepo;

	@Autowired
	SeventhFormRepository SeventhFormRepo;

	@Autowired
	EighthRepository EighthRepo;

	@Autowired
	NinthFormRepository NinthFormRepo;

	@Autowired
	TenthRepository TenthRepo;

	@Autowired
	ResidentialQteamVerificationRepository qteamRepo;

	@Autowired
	ResidentialSrlmVerificationRepository srlmRepo;

	@Value("${LIVE_SERVER_PATH}")
	private String LIVE_SERVER_PATH;

	public Response<Map<String, Object>> getStateList(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> stateLIst = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				stateLIst = repo.getStateList();
				if (stateLIst != null && stateLIst.size() != 0) {
					wrappedList = stateLIst.stream().map(p -> {
						Map<String, Object> map = new HashMap<>();
						map.put("stateCode", p[0]);
						map.put("stateName", p[1]);
						return map;
					}).collect(Collectors.toList());
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getDistrictList(Request req, HttpServletRequest request,
			HttpServletResponse resp) {

		Response<Map<String, Object>> response = new Response<>();

		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		String stateCode = req.getStateCode();
		List<Object[]> districtList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				districtList = repo.getDistrictList(stateCode);
				if (districtList != null && districtList.size() != 0) {
					wrappedList = districtList.stream().map(p -> {
						Map<String, Object> map = new HashMap<>();
						map.put("districtCode", p[0]);
						map.put("districtName", p[1]);
						map.put("lgdDistrictCode;", p[2]);
						return map;
					}).collect(Collectors.toList());
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getBlockList(Request req, HttpServletRequest request,
			HttpServletResponse resp) {

		Response<Map<String, Object>> response = new Response<>();

		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		String districtCode = req.getDistrictCode();
		List<Object[]> blockList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				blockList = repo.getBlockList(districtCode);
				if (blockList != null && blockList.size() != 0) {
					wrappedList = blockList.stream().map(p -> {
						Map<String, Object> map = new HashMap<>();
						map.put("blockCode", p[0]);
						map.put("blockName", p[1]);
						return map;
					}).collect(Collectors.toList());
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getGPList(Request req, HttpServletRequest request, HttpServletResponse resp) {

		Response<Map<String, Object>> response = new Response<>();

		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		String blockCode = req.getBlockCode();
		List<Object[]> gpList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				gpList = repo.getGPList(blockCode);
				if (gpList != null && gpList.size() != 0) {
					wrappedList = gpList.stream().map(p -> {
						Map<String, Object> map = new HashMap<>();
						map.put("gpCode", p[0]);
						map.put("gpName", p[1]);
						return map;
					}).collect(Collectors.toList());
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getVillageList(Request req, HttpServletRequest request,
			HttpServletResponse resp) {

		Response<Map<String, Object>> response = new Response<>();

		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		String gpCode = req.getGpCode();
		List<Object[]> villageList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				villageList = repo.getVillageList(gpCode);
				if (villageList != null && villageList.size() != 0) {
					wrappedList = villageList.stream().map(p -> {
						Map<String, Object> map = new HashMap<>();
						map.put("villageCode", p[0]);
						map.put("villageName", p[1]);
						return map;
					}).collect(Collectors.toList());
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> getResidentialFacilitiesList(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String appVersion = req.getAppVersion();
		String loginId = req.getLoginId();
		List<Object[]> residentialFacilitiesList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				residentialFacilitiesList = repo.getResidentialFacilities(logvo.getOrgId(), loginId);
				if (residentialFacilitiesList != null && residentialFacilitiesList.size() != 0) {
					wrappedList = residentialFacilitiesList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						String sanctionOrderNo = (String) p[0];
						int trainingCenterId = (int) p[1];
						String facilityStatus = "";
						boolean facilityInstance = repo.getFacilityInstance(trainingCenterId, sanctionOrderNo);
						if (facilityInstance) {
							facilityStatus = "E";
						} else {
							facilityStatus = "N";
						}

						map.put("senctionOrder", sanctionOrderNo);
						map.put("trainingCenterId", trainingCenterId);
						map.put("trainingCenterName", p[2]);
						map.put("trainingCenterAddress", p[3]);
						map.put("districtName", p[4]);
						map.put("stateName", p[5]);
						map.put("stateCode", p[6]);
						map.put("schemeName", "DDUGKY");
						map.put("facilityStatus", facilityStatus);
						return map;
					}).collect(Collectors.toList());
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> getResidentialFacilitiesQteamVerificationList(Request req,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String appVersion = req.getAppVersion();
		List<Object[]> residentialFacilitiesList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				residentialFacilitiesList = repo.getResidentialFacilitiesQteamVerificationList(logvo.getOrgId());
				if (residentialFacilitiesList != null && residentialFacilitiesList.size() != 0) {
					wrappedList = residentialFacilitiesList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("senctionOrder", p[0]);
						map.put("trainingCenterId", p[1]);
						map.put("trainingCenterName", p[2]);
						map.put("trainingCenterAddress", p[3]);
						map.put("districtName", p[4]);
						map.put("stateName", p[6]);
						map.put("stateCode", p[7]);
						map.put("schemeName", "DDUGKY");
						map.put("facilityId", p[8]);
						map.put("finalRfCapacity", p[9]);
						map.put("residentialType", p[10]);
						return map;
					}).collect(Collectors.toList());
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> getRFSRLMVerificationDetailsList(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String appVersion = req.getAppVersion();
		List<Object[]> residentialFacilitiesList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				residentialFacilitiesList = repo.getResidentialFacilitiesSRLMVerificationList(logvo.getLoginId());
				if (residentialFacilitiesList != null && residentialFacilitiesList.size() != 0) {
					wrappedList = residentialFacilitiesList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("senctionOrder", p[0]);
						map.put("trainingCenterId", p[1]);
						map.put("trainingCenterName", p[2]);
						map.put("trainingCenterAddress", p[3]);
						map.put("districtName", p[4]);
						map.put("stateName", p[6]);
						map.put("stateCode", p[7]);
						map.put("schemeName", "DDUGKY");
						map.put("facilityId", p[8]);
						map.put("finalRfCapacity", p[9]);
						map.put("letitude", p[10]);
						map.put("longitude", p[11]);
						map.put("radius", p[12]);
						map.put("residentialType", p[13]);
						return map;
					}).collect(Collectors.toList());
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}

	public Response<Map<String, Object>> getRfBasicInformationDetails(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> residentialFacilitiesList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				residentialFacilitiesList = repo.getRfBasicInformationDetailsList(Integer.parseInt(req.getTcId()),
						req.getSanctionOrder(), req.getFacilityId());
				if (residentialFacilitiesList != null && residentialFacilitiesList.size() != 0) {
					wrappedList = residentialFacilitiesList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();

						long resFacilitiesId = (long) p[0];
						String empLetter = (String) p[43];
						String policeVerfictn = (String) p[44];

						String empLetterPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FIRSTFORM/"
								+ resFacilitiesId + empLetter + ".jpg";
						String policeVerfictnPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FIRSTFORM/"
								+ resFacilitiesId + policeVerfictn + ".jpg";

						String empLetterImage = MyConstants.getImageAsBase64(empLetterPath);
						String policeVerfictnImage = MyConstants.getImageAsBase64(policeVerfictnPath);

						map.put("senctionOrder", p[1]);
						map.put("schemeName", p[2]);
						map.put("residentialType", p[3]);
						map.put("trainingCenterName", p[4]);
						map.put("trainingCenterId", p[5]);
						map.put("residentialCenterLocation", p[6]);
						map.put("houseNo", p[7]);
						map.put("streetNo1", p[8]);
						map.put("streetNo2", p[9]);
						map.put("landmark", p[10]);
						map.put("stateCode", p[11]);
						map.put("stateName", p[12]);
						map.put("districtCode", p[13]);
						map.put("districtName", p[14]);
						map.put("blockCode", p[15]);
						map.put("blockName", p[16]);
						map.put("gpCode", p[17]);
						map.put("gpName", p[18]);
						map.put("villageCode", p[19]);
						map.put("villageName", p[20]);
						map.put("policeStation", p[21]);
						map.put("email", p[22]);
						map.put("mobile", p[23]);
						map.put("pincode", p[24]);
						map.put("residentialFacilitiesPhNo", p[25]);
						map.put("residentialFacilityName", p[26]);
						map.put("typeOfArea", p[27]);
						map.put("latitude", p[28]);
						map.put("longitude", p[29]);
						map.put("geoAddress", p[30]);
						map.put("categoryOfTc", p[31]);
						map.put("distBusStand", p[32]);
						map.put("distAutoStand", p[33]);
						map.put("distRailStand", p[34]);
						map.put("distFromTc", p[35]);
						map.put("wardenName", p[36]);
						map.put("wardgender", p[37]);
						map.put("wardEmpId", p[38]);
						map.put("wardEmail", p[39]);
						map.put("wardMobile", p[40]);
						map.put("pickUpDrop", p[41]);
						map.put("wardAddress", p[42]);
						map.put("ulbName", p[45]);
						map.put("wardName", p[46]);
						map.put("empLetterImage", empLetterImage);
						map.put("policeVerfictnImage", policeVerfictnImage);
						map.put("resFacilityId", resFacilitiesId);
						return map;
					}).collect(Collectors.toList());
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> getRfInfraDetailsAndComliance(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> residentialFacilitiesList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				residentialFacilitiesList = repo.getRfInfraDetailsAndComliance(Integer.parseInt(req.getTcId()),
						req.getSanctionOrder(), req.getFacilityId());
				if (residentialFacilitiesList != null && residentialFacilitiesList.size() != 0) {
					wrappedList = residentialFacilitiesList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();

						int facilitiesId = (int) p[0];
						int infraId = (int) p[34];
						long conformanceId = (long) p[35];
						String empLetter = (String) p[5];
						String buildingPlan = (String) p[6];
						String buildingPhotos = (String) p[7];
						String wallPhotos = (String) p[8];

						String empLetterPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/SECONDFORM/" + infraId
								+ empLetter + ".jpg";
						String buildingPlanPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/SECONDFORM/"
								+ infraId + buildingPlan + ".jpg";
						String buildingPhotosPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/SECONDFORM/"
								+ infraId + buildingPhotos + ".jpg";
						String wallPhotosPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/SECONDFORM/"
								+ infraId + wallPhotos + ".jpg";

						String empLetterImage = MyConstants.getImageAsBase64(empLetterPath);
						String buildingPlanPathImage = MyConstants.getImageAsBase64(buildingPlanPath);
						String buildingPhotosFile = MyConstants.getImageAsBase64(buildingPhotosPath);
						String wallPhotosFile = MyConstants.getImageAsBase64(wallPhotosPath);

						String leakagesProof = (String) p[22];
						String conformanceDduProof = (String) p[23];
						String protectionStairsProof = (String) p[24];
						String circulatingAreaProof = (String) p[25];
						String corridorProof = (String) p[26];
						String securingWiresDoneProof = (String) p[27];
						String switchBoardsPanelBoardsProof = (String) p[28];
						String hostelNameBoardProof = (String) p[29];
						String studentEntitlementBoardProof = (String) p[30];
						String contactDetailImportantPeopleproof = (String) p[31];
						String basicInformationBoardproof = (String) p[32];
						String foodSpecificationBoardproof = (String) p[33];

						String leakagesProofPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/THIRDFORM/"
								+ conformanceId + leakagesProof + ".jpg";
						String leakagesProofFile = MyConstants.getImageAsBase64(leakagesProofPath);

						String conformanceDduProofPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/THIRDFORM/"
								+ conformanceId + conformanceDduProof + ".jpg";
						String conformanceDduProofFile = MyConstants.getImageAsBase64(conformanceDduProofPath);

						String protectionStairsProofPath = LIVE_SERVER_PATH
								+ "DDUGKYAPP/RESIDENTIAL_FACILITY/THIRDFORM/" + conformanceId + protectionStairsProof
								+ ".jpg";
						String protectionStairsProofFile = MyConstants.getImageAsBase64(protectionStairsProofPath);

						String circulatingAreaProofPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/THIRDFORM/"
								+ conformanceId + circulatingAreaProof + ".jpg";
						String circulatingAreaProofFile = MyConstants.getImageAsBase64(circulatingAreaProofPath);

						String corridorProofPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/THIRDFORM/"
								+ conformanceId + corridorProof + ".jpg";
						String corridorProofFile = MyConstants.getImageAsBase64(corridorProofPath);

						String securingWiresDoneProofPath = LIVE_SERVER_PATH
								+ "DDUGKYAPP/RESIDENTIAL_FACILITY/THIRDFORM/" + conformanceId + securingWiresDoneProof
								+ ".jpg";
						String securingWiresDoneProofFile = MyConstants.getImageAsBase64(securingWiresDoneProofPath);

						String switchBoardsPanelBoardsProofPath = LIVE_SERVER_PATH
								+ "DDUGKYAPP/RESIDENTIAL_FACILITY/THIRDFORM/" + conformanceId
								+ switchBoardsPanelBoardsProof + ".jpg";
						String switchBoardsPanelBoardsProofFile = MyConstants
								.getImageAsBase64(switchBoardsPanelBoardsProofPath);

						String hostelNameBoardProofPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/THIRDFORM/"
								+ conformanceId + hostelNameBoardProof + ".jpg";
						String hostelNameBoardProofFile = MyConstants.getImageAsBase64(hostelNameBoardProofPath);

						String studentEntitlementBoardProofPath = LIVE_SERVER_PATH
								+ "DDUGKYAPP/RESIDENTIAL_FACILITY/THIRDFORM/" + conformanceId
								+ studentEntitlementBoardProof + ".jpg";
						String studentEntitlementBoardProofFile = MyConstants
								.getImageAsBase64(studentEntitlementBoardProofPath);

						String contactDetailImportantPeopleproofPath = LIVE_SERVER_PATH
								+ "DDUGKYAPP/RESIDENTIAL_FACILITY/THIRDFORM/" + conformanceId
								+ contactDetailImportantPeopleproof + ".jpg";
						String contactDetailImportantPeopleproofFile = MyConstants
								.getImageAsBase64(contactDetailImportantPeopleproofPath);

						String basicInformationBoardproofPath = LIVE_SERVER_PATH
								+ "DDUGKYAPP/RESIDENTIAL_FACILITY/THIRDFORM/" + conformanceId
								+ basicInformationBoardproof + ".jpg";
						String basicInformationBoardproofFile = MyConstants
								.getImageAsBase64(basicInformationBoardproofPath);

						String foodSpecificationBoardproofPath = LIVE_SERVER_PATH
								+ "DDUGKYAPP/RESIDENTIAL_FACILITY/THIRDFORM/" + conformanceId
								+ foodSpecificationBoardproof + ".jpg";
						String foodSpecificationBoardFile = MyConstants
								.getImageAsBase64(foodSpecificationBoardproofPath);

						map.put("ownership", p[1]);
						map.put("buildingArea", p[2]);
						map.put("roof", p[3]);
						map.put("plastring", p[4]);
						map.put("leakage", p[9]);
						map.put("conformanceDdu", p[10]);
						map.put("protectionStairs", p[11]);
						map.put("circulatingArea", p[12]);
						map.put("corridor", p[13]);
						map.put("securingWiresDone", p[14]);
						map.put("switchBoardsPanelBoards", p[15]);
						map.put("hostelNameBoard", p[16]);
						map.put("studentEntitlementBoard", p[17]);
						map.put("contactDetailImportantPeople", p[18]);
						map.put("basicInformationBoard", p[19]);
						map.put("foodSpecificationBoard", p[20]);
						map.put("openSpaceArea", p[21]);
						map.put("infraId", infraId);
						map.put("conformanceId", conformanceId);
						map.put("resFacilityId", facilitiesId);
						map.put("selfDeclaration", empLetterImage);
						map.put("buildingPlanFile", buildingPlanPathImage);
						map.put("buildingPhotosFile", buildingPhotosFile);
						map.put("wallPhotosFile", wallPhotosFile);
						map.put("leakagesProofFile", leakagesProofFile);
						map.put("conformanceDduProofFile", conformanceDduProofFile);
						map.put("protectionStairsProofFile", protectionStairsProofFile);
						map.put("circulatingAreaProofFile", circulatingAreaProofFile);
						map.put("corridorProofFile", corridorProofFile);
						map.put("securingWiresDoneProofFile", securingWiresDoneProofFile);
						map.put("switchBoardsPanelBoardsProofFile", switchBoardsPanelBoardsProofFile);
						map.put("hostelNameBoardProofFile", hostelNameBoardProofFile);
						map.put("studentEntitlementBoardProofFile", studentEntitlementBoardProofFile);
						map.put("contactDetailImportantPeopleproofFile", contactDetailImportantPeopleproofFile);
						map.put("basicInformationBoardproofFile", basicInformationBoardproofFile);
						map.put("foodSpecificationBoardFile", foodSpecificationBoardFile);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> getRfLivingAreaInformation(Request req, HttpServletRequest request,
			HttpServletResponse res) {

		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> residentialFacilitiesList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				residentialFacilitiesList = repo.getRfLivingAreaInformationDetails(Integer.parseInt(req.getTcId()),
						req.getSanctionOrder(), req.getRoomNo(), req.getFacilityId());
				if (residentialFacilitiesList != null && residentialFacilitiesList.size() != 0) {
					wrappedList = residentialFacilitiesList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();

						long liningAreaId = (long) p[0];
						String roofTypeFile = (String) p[20];
						String falseCeilingFile = (String) p[21];
						String ceilingHeightFile = (String) p[22];
						String areaFile = (String) p[23];
						String windowAreaFile = (String) p[24];
						String airConditionFile = (String) p[25];
						String cotFile = (String) p[26];
						String mattressFile = (String) p[27];
						String bedSheetFile = (String) p[28];
						String storageFile = (String) p[29];
						String infoBoardFile = (String) p[30];
						String lightFile = (String) p[31];
						String fanFile = (String) p[32];

						String roofTypePath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FOURTHFORM/"
								+ liningAreaId + roofTypeFile + ".jpg";
						String roofTypePdf = MyConstants.getImageAsBase64(roofTypePath);

						String falseCeilingPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FOURTHFORM/"
								+ liningAreaId + falseCeilingFile + ".jpg";
						String falseCeilingPdf = MyConstants.getImageAsBase64(falseCeilingPath);

						String ceilingHeightPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FOURTHFORM/"
								+ liningAreaId + ceilingHeightFile + ".jpg";
						String ceilingHeightPdf = MyConstants.getImageAsBase64(ceilingHeightPath);

						String areaPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FOURTHFORM/" + liningAreaId
								+ areaFile + ".jpg";
						String areaPdf = MyConstants.getImageAsBase64(areaPath);

						String windowAreaPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FOURTHFORM/"
								+ liningAreaId + windowAreaFile + ".jpg";
						String windowAreaPdf = MyConstants.getImageAsBase64(windowAreaPath);

						String airConditionPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FOURTHFORM/"
								+ liningAreaId + airConditionFile + ".jpg";
						String airConditionPdf = MyConstants.getImageAsBase64(airConditionPath);

						String cotPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FOURTHFORM/" + liningAreaId
								+ cotFile + ".jpg";
						String cotPdf = MyConstants.getImageAsBase64(cotPath);

						String mattressPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FOURTHFORM/"
								+ liningAreaId + mattressFile + ".jpg";
						String mattressPdf = MyConstants.getImageAsBase64(mattressPath);

						String bedSheetPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FOURTHFORM/"
								+ liningAreaId + bedSheetFile + ".jpg";
						String bedSheetPdf = MyConstants.getImageAsBase64(bedSheetPath);

						String storagePath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FOURTHFORM/"
								+ liningAreaId + storageFile + ".jpg";
						String storagePdf = MyConstants.getImageAsBase64(storagePath);

						String infoBoardPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FOURTHFORM/"
								+ liningAreaId + infoBoardFile + ".jpg";
						String infoBoardPdf = MyConstants.getImageAsBase64(infoBoardPath);

						String lightPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FOURTHFORM/"
								+ liningAreaId + lightFile + ".jpg";
						String lightPdf = MyConstants.getImageAsBase64(lightPath);

						String fanPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FOURTHFORM/" + liningAreaId
								+ fanFile + ".jpg";
						String fanPdf = MyConstants.getImageAsBase64(fanPath);

						map.put("resFacilityId", p[1]);
						map.put("trainingCenterId", p[2]);
						map.put("sanctionOrder", p[3]);
						map.put("roomNumber", p[4]);
						map.put("roofType", p[5]);
						map.put("falseCeiling", p[6]);
						map.put("ceilingHeight", p[7]);
						map.put("length", p[8]);
						map.put("width", p[9]);
						map.put("area", p[10]);
						map.put("windowArea", p[11]);
						map.put("airCondtion", p[12]);
						map.put("cot", p[13]);
						map.put("mattress", p[14]);
						map.put("bedSheet", p[15]);
						map.put("storage", p[16]);
						map.put("infoBoard", p[17]);
						map.put("lights", p[18]);
						map.put("fans", p[19]);
						map.put("studentPermitted", p[33]);
						map.put("roofTypePdf", roofTypePdf);
						map.put("falseCeilingPdf", falseCeilingPdf);
						map.put("ceilingHeightPdf", ceilingHeightPdf);
						map.put("areaPdf", areaPdf);
						map.put("windowAreaPdf", windowAreaPdf);
						map.put("airConditionPdf", airConditionPdf);
						map.put("cotPdf", cotPdf);
						map.put("mattressPdf", mattressPdf);
						map.put("bedSheetPdf", bedSheetPdf);
						map.put("storagePdf", storagePdf);
						map.put("infoBoardPdf", infoBoardPdf);
						map.put("lightPdf", lightPdf);
						map.put("fanPdf", fanPdf);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> livingRoomListView(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> residentialFacilitiesList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				residentialFacilitiesList = repo.livingAreaInformationListView(Integer.parseInt(req.getTcId()),
						req.getSanctionOrder(), req.getFacilityId());
				if (residentialFacilitiesList != null && residentialFacilitiesList.size() != 0) {
					wrappedList = residentialFacilitiesList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("livingRoomId", p[0]);
						map.put("roomNo", p[1]);
						map.put("length", p[2]);
						map.put("width", p[3]);
						map.put("area", p[4]);
						map.put("totalRfCapacity", p[5]);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}

	public Response<Map<String, Object>> deleteLivingRoom(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		String appVersion = req.getAppVersion();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				if (fourthLivingRoomRepo.existsById(req.getLivingRoomId())) {

					fourthLivingRoomRepo.deleteById(req.getLivingRoomId());

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> getRfToiletRoomInformation(Request req, HttpServletRequest request,
			HttpServletResponse res) {

		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> residentialFacilitiesList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				residentialFacilitiesList = repo.getRfToiletRoomInformationList(req.getRfToiletId());

				if (residentialFacilitiesList != null && residentialFacilitiesList.size() != 0) {
					wrappedList = residentialFacilitiesList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();

						long rfToiletId = (long) p[0];
						String floorProof = (String) p[6];
						String lightProof = (String) p[7];
						String runningWater = (String) p[8];

						String floorPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FIFTHFORM/" + rfToiletId
								+ floorProof + ".jpg";
						String floorPdf = MyConstants.getImageAsBase64(floorPath);

						String lightPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FIFTHFORM/" + rfToiletId
								+ lightProof + ".jpg";
						String lightPdf = MyConstants.getImageAsBase64(lightPath);

						String runningWaterPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FIFTHFORM/"
								+ rfToiletId + runningWater + ".jpg";
						String runningWaterFile = MyConstants.getImageAsBase64(runningWaterPath);

						map.put("rfToiletId", p[1]);
						map.put("type", p[2]);
						map.put("lights", p[3]);
						map.put("flooring", p[4]);
						map.put("runningWater", p[5]);
						map.put("floorPdf", floorPdf);
						map.put("lightPdf", lightPdf);
						map.put("runningWaterFile", runningWaterFile);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}

	public Response<Map<String, Object>> toiletRoomListView(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> residentialFacilitiesList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				residentialFacilitiesList = repo.rfToiletRoomListView(Integer.parseInt(req.getTcId()),
						req.getSanctionOrder(), req.getFacilityId(), req.getToiletType());
				if (residentialFacilitiesList != null && residentialFacilitiesList.size() != 0) {
					wrappedList = residentialFacilitiesList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("rfToiletId", p[0]);
						map.put("type", p[1]);
						map.put("light", p[2]);
						map.put("flooring", p[3]);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}

	public Response<Map<String, Object>> deleteToiletRoom(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		String appVersion = req.getAppVersion();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				if (FifthToiletsDetailsRepo.existsById(req.getRfToiletId())) {

					FifthToiletsDetailsRepo.deleteById(req.getRfToiletId());

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> getRfNonLivingAreaInformation(Request req, HttpServletRequest request,
			HttpServletResponse res) {

		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> residentialFacilitiesList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				residentialFacilitiesList = repo.getRfNonLivingAreaInformationList(Integer.parseInt(req.getTcId()),
						req.getSanctionOrder(), req.getFacilityId());
				if (residentialFacilitiesList != null && residentialFacilitiesList.size() != 0) {
					wrappedList = residentialFacilitiesList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();

						long nonLiningAreaId = (long) p[0];
						String preprationFood = (String) p[16];
						String receptionArea = (String) p[17];
						String diningArea = (String) p[21];
						String recreationArea = (String) p[22];
						String diningRecreationArea = (String) p[23];

						String preprationFoodPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/SEVENTHFORM/"
								+ nonLiningAreaId + preprationFood + ".jpg";
						String preprationFoodPdf = MyConstants.getImageAsBase64(preprationFoodPath);

						String receptionAreaPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/SEVENTHFORM/"
								+ nonLiningAreaId + receptionArea + ".jpg";
						String receptionAreaPdf = MyConstants.getImageAsBase64(receptionAreaPath);

						String diningAreaPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/SEVENTHFORM/"
								+ nonLiningAreaId + diningArea + ".jpg";
						String diningAreaFile = MyConstants.getImageAsBase64(diningAreaPath);

						String recreationAreaPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/SEVENTHFORM/"
								+ nonLiningAreaId + recreationArea + ".jpg";
						String recreationAreaFile = MyConstants.getImageAsBase64(recreationAreaPath);

						String diningRecreationAreaPath = LIVE_SERVER_PATH
								+ "DDUGKYAPP/RESIDENTIAL_FACILITY/SEVENTHFORM/" + nonLiningAreaId + diningRecreationArea
								+ ".jpg";
						String diningRecreationAreaFile = MyConstants.getImageAsBase64(diningRecreationAreaPath);

						map.put("preparedFood", p[1]);
						map.put("kitchenLength", p[2]);
						map.put("kitchenWidth", p[3]);
						map.put("kitchenArea", p[4]);
						map.put("separateAreas", p[5]);
						map.put("noOfSeats", p[6]);
						map.put("washArea", p[7]);
						map.put("tvAvailable", p[8]);
						map.put("diningLength", p[9]);
						map.put("diningWidth", p[10]);
						map.put("diningArea", p[11]);
						map.put("recreationLength", p[12]);
						map.put("recreationWidth", p[13]);
						map.put("recreationArea", p[14]);
						map.put("receptionArea", p[15]);
						map.put("preprationFoodPdf", preprationFoodPdf);
						map.put("receptionAreaPdf", receptionAreaPdf);
						map.put("diningRecreationLengh", p[18]);
						map.put("diningRecreationWidth", p[19]);
						map.put("diningRecreationArea", p[20]);
						map.put("diningAreaFile", diningAreaFile);
						map.put("recreationAreaFile", recreationAreaFile);
						map.put("diningRecreationAreaFile", diningRecreationAreaFile);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> getRfIndoorGameDetails(Request req, HttpServletRequest request,
			HttpServletResponse res) {

		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> indoorGameList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				indoorGameList = repo.getRfIndoorGameDetailsList(Integer.parseInt(req.getTcId()),
						req.getSanctionOrder(), req.getFacilityId());
				if (indoorGameList != null && indoorGameList.size() != 0) {
					wrappedList = indoorGameList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();

						long indoorGameId = (long) p[0];
						String indoorGameFile = (String) p[2];

						String indoorGameFilePath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/EIGHTHFORM/"
								+ indoorGameId + indoorGameFile + ".jpg";
						String indoorGamePdf = MyConstants.getImageAsBase64(indoorGameFilePath);

						map.put("indoorGameName", p[1]);
						map.put("indoorGamePdf", indoorGamePdf);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> indoorGameListView(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> indoorGameList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				indoorGameList = repo.getRfIndoorGameListView(Integer.parseInt(req.getTcId()), req.getSanctionOrder(),
						req.getFacilityId());
				if (indoorGameList != null && indoorGameList.size() != 0) {
					wrappedList = indoorGameList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("indoorGameId", p[0]);
						map.put("indoorGameName", p[1]);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> deleteIndoorGame(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		String appVersion = req.getAppVersion();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				if (EighthRepo.existsById(req.getIndoorId())) {

					EighthRepo.deleteById(req.getIndoorId());

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> getResidentialFacilitiesAvailable(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> rfHostalList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				rfHostalList = repo.getResidentialFacilitiesAvailableList(Integer.parseInt(req.getTcId()),
						req.getSanctionOrder(), req.getFacilityId());
				if (rfHostalList != null && rfHostalList.size() != 0) {
					wrappedList = rfHostalList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();

						long hostalId = (long) p[0];
						String hostelsSeparatedFile = (String) p[7];
						String wardenCaretakerMaleFile = (String) p[8];
						String wardenCaretakerFemaleFile = (String) p[9];
						String securityGuardsFile = (String) p[10];
						String maleDoctorFile = (String) p[11];
						String femaleDoctorFile = (String) p[12];

						String hostelsSeparatedPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/NINTHFORM/"
								+ hostalId + hostelsSeparatedFile + ".jpg";
						String hostelsSeparatedPdf = MyConstants.getImageAsBase64(hostelsSeparatedPath);

						String wardenCaretakerMalePath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/NINTHFORM/"
								+ hostalId + wardenCaretakerMaleFile + ".jpg";
						String wardenCaretakerMalePdf = MyConstants.getImageAsBase64(wardenCaretakerMalePath);

						String wardenCaretakerFemalePath = LIVE_SERVER_PATH
								+ "DDUGKYAPP/RESIDENTIAL_FACILITY/NINTHFORM/" + hostalId + wardenCaretakerFemaleFile
								+ ".jpg";
						String wardenCaretakerFemalePdf = MyConstants.getImageAsBase64(wardenCaretakerFemalePath);

						String securityGuardsPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/NINTHFORM/"
								+ hostalId + securityGuardsFile + ".jpg";
						String securityGuardsPdf = MyConstants.getImageAsBase64(securityGuardsPath);

						String maleDoctorPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/NINTHFORM/"
								+ hostalId + maleDoctorFile + ".jpg";
						String maleDoctorPdf = MyConstants.getImageAsBase64(maleDoctorPath);

						String femaleDoctorPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/NINTHFORM/"
								+ hostalId + femaleDoctorFile + ".jpg";
						String femaleDoctorPdf = MyConstants.getImageAsBase64(femaleDoctorPath);

						map.put("hostelsSeparated", p[1]);
						map.put("wardenCaretakerMale", p[2]);
						map.put("wardenCaretakerFemale", p[3]);
						map.put("securityGuards", p[4]);
						map.put("maleDoctor", p[5]);
						map.put("femaleDoctor", p[6]);
						map.put("hostelsSeparatedPdf", hostelsSeparatedPdf);
						map.put("wardenCaretakerMalePdf", wardenCaretakerMalePdf);
						map.put("wardenCaretakerFemalePdf", wardenCaretakerFemalePdf);
						map.put("securityGuardsPdf", securityGuardsPdf);
						map.put("maleDoctorPdf", maleDoctorPdf);
						map.put("femaleDoctorPdf", femaleDoctorPdf);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> getRFSupportFacilitiesAvailable(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> rfHostalList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				rfHostalList = repo.getRFSupportFacilitiesAvailableList(Integer.parseInt(req.getTcId()),
						req.getSanctionOrder(), req.getFacilityId());
				if (rfHostalList != null && rfHostalList.size() != 0) {
					wrappedList = rfHostalList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();

						long supportId = (long) p[0];
						String powerBackupFile = (String) p[7];
						String safeDrinkingFile = (String) p[8];
						String firstAidKitFile = (String) p[9];
						String fireFightingFile = (String) p[10];
						String biometricDeviceFile = (String) p[11];
						String grievanceRegisterFile = (String) p[12];

						String powerBackupPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/TENTHFORM/"
								+ supportId + powerBackupFile + ".jpg";
						String powerBackupPdf = MyConstants.getImageAsBase64(powerBackupPath);

						String safeDrinkingPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/TENTHFORM/"
								+ supportId + safeDrinkingFile + ".jpg";
						String safeDrinkingPdf = MyConstants.getImageAsBase64(safeDrinkingPath);

						String firstAidKitPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/TENTHFORM/"
								+ supportId + firstAidKitFile + ".jpg";
						String firstAidKitPdf = MyConstants.getImageAsBase64(firstAidKitPath);

						String fireFightingPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/TENTHFORM/"
								+ supportId + fireFightingFile + ".jpg";
						String fireFightingPdf = MyConstants.getImageAsBase64(fireFightingPath);

						String biometricDevicePath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/TENTHFORM/"
								+ supportId + biometricDeviceFile + ".jpg";
						String biometricDevicePdf = MyConstants.getImageAsBase64(biometricDevicePath);

						String grievanceRegisterPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/TENTHFORM/"
								+ supportId + grievanceRegisterFile + ".jpg";
						String grievanceRegisterPdf = MyConstants.getImageAsBase64(grievanceRegisterPath);

						map.put("safeDrinking", p[1]);
						map.put("firstAidKit", p[2]);
						map.put("fireFighting", p[3]);
						map.put("biometricDevice", p[4]);
						map.put("powerBackup", p[5]);
						map.put("grievanceRegister", p[6]);
						map.put("powerBackupPdf", powerBackupPdf);
						map.put("safeDrinkingPdf", safeDrinkingPdf);
						map.put("firstAidKitPdf", firstAidKitPdf);
						map.put("fireFightingPdf", fireFightingPdf);
						map.put("biometricDevicePdf", biometricDevicePdf);
						map.put("grievanceRegisterPdf", grievanceRegisterPdf);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> getRFSectionStatus(Request req, HttpServletRequest request,
			HttpServletResponse res) {

		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> sectionList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				sectionList = repo.getRfSectionCompletionList(Integer.parseInt(req.getTcId()), req.getSanctionOrder(),
						req.getFacilityId());
				if (sectionList != null && sectionList.size() != 0) {
					wrappedList = sectionList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("basiInfoSection", p[0]);
						map.put("infraDtlComplianceSection", p[1]);
						map.put("livingAreaInfoSection", p[2]);
						map.put("toiletSection", p[3]);
						map.put("nonLivingAreaSection", p[4]);
						map.put("indoorGameDtlSection", p[5]);
						map.put("rfAvailableSection", p[6]);
						map.put("supportFacltySection", p[7]);
						map.put("toiletAdditionalSection", p[8]);
						return map;
					}).collect(Collectors.toList());
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}

	public Response<Map<String, Object>> getResidentialList(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> residentialFacilitiesList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				residentialFacilitiesList = repo.getResidentialFacilityList(Integer.parseInt(req.getTcId()),
						req.getSanctionOrder());
				if (residentialFacilitiesList != null && residentialFacilitiesList.size() != 0) {
					wrappedList = residentialFacilitiesList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();

						String basicInfoRemark = (p[5] != null) ? (String) p[5] : "";
						String infraComplianceRemark = (p[6] != null) ? (String) p[6] : "";
						String livingAreaInfoRemark = (p[7] != null) ? (String) p[7] : "";
						String toiletRemark = (p[8] != null) ? (String) p[8] : "";
						String nonLivingAreaRemark = (p[9] != null) ? (String) p[9] : "";
						String indoorGameRemark = (p[10] != null) ? (String) p[10] : "";
						String rfAvailableRemark = (p[11] != null) ? (String) p[11] : "";
						String supportFacilityAvailableRemark = (p[12] != null) ? (String) p[12] : "";
						String remarks = basicInfoRemark + "\n " + infraComplianceRemark + "\n " + livingAreaInfoRemark
								+ "\n " + toiletRemark + "\n " + nonLivingAreaRemark + "\n " + indoorGameRemark + "\n "
								+ rfAvailableRemark + "\n " + supportFacilityAvailableRemark;

						System.out.println("Remarks : " + remarks);

						map.put("senctionOrder", p[0]);
						map.put("trainingCenterId", p[1]);
						map.put("trainingCenterName", p[2]);
						map.put("facilityId", p[3]);
						map.put("status", p[4]);
						map.put("remarks", remarks);
						map.put("schemeName", "DDUGKY");
						return map;
					}).collect(Collectors.toList());
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}

	public Response<Map<String, Object>> getToiletCountList(Request req, HttpServletRequest request,
			HttpServletResponse res) {

		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> sectionList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				sectionList = repo.getToiletCountList(Integer.parseInt(req.getTcId()), req.getSanctionOrder(),
						req.getFacilityId());
				if (sectionList != null && sectionList.size() != 0) {
					wrappedList = sectionList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("toiletCount", p[0]);
						map.put("washroomCount", p[1]);
						map.put("toiletWashroomCount", p[2]);
						return map;
					}).collect(Collectors.toList());
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}

	public Response<Map<String, Object>> getToiletWashbasinDetails(Request req, HttpServletRequest request,
			HttpServletResponse res) {

		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> toiletWashbasinList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				toiletWashbasinList = repo.getToiletWashbasinList(req.getFacilityId(), Integer.parseInt(req.getTcId()),
						req.getSanctionOrder());
				if (toiletWashbasinList != null && toiletWashbasinList.size() != 0) {
					wrappedList = toiletWashbasinList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						long rfToiletId = (long) p[0];
						String urinal = (String) p[4];
						String washbasin = (String) p[5];
						String overheadTank = (String) p[6];

						String urinalPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FIFTHFORM/" + rfToiletId
								+ urinal + ".jpg";
						String urinalFile = MyConstants.getImageAsBase64(urinalPath);

						String washbasinPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FIFTHFORM/"
								+ rfToiletId + washbasin + ".jpg";
						System.out.println("washbasinPath : " + washbasinPath);
						String washbasinFile = MyConstants.getImageAsBase64(washbasinPath);
						System.out.println("washbasinPath : " + washbasinFile);
						String overheadTankPath = LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/FIFTHFORM/"
								+ rfToiletId + overheadTank + ".jpg";
						String overheadTankFile = MyConstants.getImageAsBase64(overheadTankPath);

						map.put("urinal", p[1]);
						map.put("washbasin", p[2]);
						map.put("overheadTank", p[3]);
						map.put("urinalFile", urinalFile);
						map.put("washbasinFile", washbasinFile);
						map.put("overheadTankFile", overheadTankFile);
						return map;
					}).collect(Collectors.toList());
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}

	public Response<Map<String, Object>> toiletSectionListView(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> residentialFacilitiesList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				residentialFacilitiesList = repo.rfToiletListView(Integer.parseInt(req.getTcId()),
						req.getSanctionOrder(), req.getFacilityId());
				if (residentialFacilitiesList != null && residentialFacilitiesList.size() != 0) {
					wrappedList = residentialFacilitiesList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("rfToiletId", p[0]);
						map.put("type", p[1]);
						map.put("light", p[2]);
						map.put("flooring", p[3]);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}

	public Response<Map<String, Object>> getUlbList(Request location, HttpServletRequest req, HttpServletResponse res) {

		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = location.getAppVersion();
		List<Object[]> ulbList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {

				ulbList = repo.getUlbList(location.getLgdDistrictCode());

				if (ulbList != null && ulbList.size() != 0) {

					wrappedList = ulbList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("ulbCode", p[0]);
						map.put("ulbName", p[1]);
						return map;
					})

							.collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setWrappedList(null);
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc("Urben local body not available.");

				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}

	public Response<Map<String, Object>> getUlbWardList(Request location, HttpServletRequest req,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = location.getAppVersion();
		List<Object[]> ulbWardList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {

				ulbWardList = repo.getUlbWardList(location.getUlbCode());

				if (ulbWardList != null && ulbWardList.size() != 0) {

					wrappedList = ulbWardList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("wardCode", p[0]);
						map.put("wardName", p[1]);
						return map;
					})

							.collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setWrappedList(null);
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc("Ward not available.");

				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	/* ================***********=================== */
	/* ================Insert APIs=================== */
	/* ================***********=================== */

	private void upLoadFileOnServer(String fileName, MultipartFile multipartFile, long primaryKey)
			throws IllegalStateException, IOException {
		if (multipartFile != null) {

			File folder = new File(
					LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/" + fileName.toUpperCase().split("-")[0] + "/");
			if (!folder.exists()) {
				folder.mkdirs();
			}

			MultipartFile file = multipartFile;
			file.transferTo(new File(LIVE_SERVER_PATH + "DDUGKYAPP/RESIDENTIAL_FACILITY/"
					+ fileName.toUpperCase().split("-")[0] + "/" + primaryKey + "_" + fileName.split("-")[1] + ".jpg"));
		}

	}

	@Transactional
	public Response<Map<String, Object>> saveRfBasicInformation(FirstFacilityRequestBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String loginId = rfRequest.getLoginId();
		boolean appStatusFlag = logrepo.appVersionStatus(rfRequest.getAppVersion());

		String empLetterImage = rfRequest.getEmpLetterFile();
		String policeImage = rfRequest.getPoliceVerificationFile();
		try {
			if (appStatusFlag) {

				FirstFacilityRequestEntity instance = FirstStepRepo.getRfBasicInformationById(
						rfRequest.getTrainingCentre(), rfRequest.getSanctionOrder(), rfRequest.getResFacilityId());

				if (instance != null) {
					instance.setSactionStatus(1);
					instance.setSchemeName(rfRequest.getSchemeName());
					instance.setSanctionOrder(rfRequest.getSanctionOrder());
					instance.setResidentialType(rfRequest.getResidentialType());
					instance.setTrainingCentre(rfRequest.getTrainingCentre());
					instance.setResidentialCenterLocation(rfRequest.getResidentialCenterLocation());
					instance.setHouseNo(rfRequest.getHouseNo());
					instance.setStreetNo1(rfRequest.getStreetNo1());
					instance.setStreetNo2(rfRequest.getStreetNo2());
					instance.setLandMark(rfRequest.getLandMark());
					instance.setStateCode(rfRequest.getStateCode());
					instance.setDistrictCode(rfRequest.getDistrictCode());
					instance.setBlockCode(rfRequest.getBlockCode());
					instance.setGpCode(rfRequest.getGpCode());
					instance.setLocality(rfRequest.getLocality());
					instance.setUlbCode(rfRequest.getUlbCode());
					instance.setWardCode(rfRequest.getWardCode());
					instance.setVillageCode(rfRequest.getVillageCode());
					instance.setPoliceStation(rfRequest.getPoliceStation());
					instance.setPincode(rfRequest.getPincode());
					instance.setEmail(rfRequest.getEmail());
					instance.setMobile(rfRequest.getMobile());
					instance.setResidentialFacilityPhoneNo(rfRequest.getResidentialFacilityPhoneNo());
					instance.setResidentialFacilityName(rfRequest.getResidentialFacilityName());
					instance.setTypeOfArea(rfRequest.getTypeOfArea());
					instance.setLatitude(rfRequest.getLatitude());
					instance.setLongitude(rfRequest.getLongitude());
					instance.setGeoAddress(rfRequest.getGeoAddress());
					instance.setCategoryOfTC(rfRequest.getCategoryOfTC());
					instance.setDistBusStand(rfRequest.getDistBusStand());
					instance.setDistAutoStand(rfRequest.getDistAutoStand());
					instance.setDistRailStand(rfRequest.getDistRailStand());
					instance.setDistfromTC(rfRequest.getDistfromTC());
					instance.setWardName(rfRequest.getWardName());
					instance.setWardGender(rfRequest.getWardGender());
					instance.setWardEmployeeId(rfRequest.getWardEmployeeId());
					instance.setWardEmail(rfRequest.getWardEmail());
					instance.setWardMobile(rfRequest.getWardMobile());
					instance.setPickUpDrop(rfRequest.getPickUpDrop());
					instance.setWardAddress(rfRequest.getWardAddress());
					instance.setModifyBy(loginId);
					instance.setModifyOn(new Date());
					instance.setOrgId(loginVo.getOrgId());
					instance.setHrId(loginVo.getHrId());
					instance.setEntityCode(loginVo.getEntityCode());

					if (policeImage != null) {
						instance.setPoliceVerificationFile("_policeVerificationFile");
					}

					if (empLetterImage != null) {
						instance.setEmpLetterFile("_empLetterFile");
					}

					FirstStepRepo.save(instance);

					if (empLetterImage != null) {
						byte[] empLetterDecodeBytes = null;
						if (empLetterImage != null) {
							empLetterDecodeBytes = Base64.getDecoder().decode(empLetterImage);
						}

						String empLetterfileType = MyConstants.detectFileType(empLetterDecodeBytes);
						if (empLetterfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile empLetterFile = MyConstants.convertToMultipartFile(empLetterDecodeBytes,
								empLetterfileType);

						upLoadFileOnServer("FirstForm-empLetterFile", empLetterFile, instance.getResFacilityId());
					}

					if (policeImage != null) {
						byte[] policeDecodeBytes = null;
						if (policeImage != null) {
							policeDecodeBytes = Base64.getDecoder().decode(policeImage);
						}

						String policefileType = MyConstants.detectFileType(policeDecodeBytes);
						if (policefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile policeVerificationFile = MyConstants.convertToMultipartFile(policeDecodeBytes,
								policefileType);

						upLoadFileOnServer("FirstForm-policeVerificationFile", policeVerificationFile,
								instance.getResFacilityId());
					}

				} else {

					FirstFacilityRequestEntity obj = new FirstFacilityRequestEntity();

					obj.setSchemeName(rfRequest.getSchemeName());
					obj.setSactionStatus(1);
					obj.setSanctionOrder(rfRequest.getSanctionOrder());
					obj.setResidentialType(rfRequest.getResidentialType());
					obj.setTrainingCentre(rfRequest.getTrainingCentre());
					obj.setResidentialCenterLocation(rfRequest.getResidentialCenterLocation());
					obj.setHouseNo(rfRequest.getHouseNo());
					obj.setStreetNo1(rfRequest.getStreetNo1());
					obj.setStreetNo2(rfRequest.getStreetNo2());
					obj.setLandMark(rfRequest.getLandMark());
					obj.setStateCode(rfRequest.getStateCode());
					obj.setDistrictCode(rfRequest.getDistrictCode());
					obj.setBlockCode(rfRequest.getBlockCode());
					obj.setGpCode(rfRequest.getGpCode());
					obj.setLocality(rfRequest.getLocality());
					obj.setUlbCode(rfRequest.getUlbCode());
					obj.setWardCode(rfRequest.getWardCode());
					obj.setVillageCode(rfRequest.getVillageCode());
					obj.setPoliceStation(rfRequest.getPoliceStation());
					obj.setPincode(rfRequest.getPincode());
					obj.setEmail(rfRequest.getEmail());
					obj.setMobile(rfRequest.getMobile());
					obj.setResidentialFacilityPhoneNo(rfRequest.getResidentialFacilityPhoneNo());
					obj.setResidentialFacilityName(rfRequest.getResidentialFacilityName());
					obj.setTypeOfArea(rfRequest.getTypeOfArea());
					obj.setLatitude(rfRequest.getLatitude());
					obj.setLongitude(rfRequest.getLongitude());
					obj.setGeoAddress(rfRequest.getGeoAddress());
					obj.setCategoryOfTC(rfRequest.getCategoryOfTC());
					obj.setDistBusStand(rfRequest.getDistBusStand());
					obj.setDistAutoStand(rfRequest.getDistAutoStand());
					obj.setDistRailStand(rfRequest.getDistRailStand());
					obj.setDistfromTC(rfRequest.getDistfromTC());
					obj.setWardName(rfRequest.getWardName());
					obj.setWardGender(rfRequest.getWardGender());
					obj.setWardEmployeeId(rfRequest.getWardEmployeeId());
					obj.setWardEmail(rfRequest.getWardEmail());
					obj.setWardMobile(rfRequest.getWardMobile());
					obj.setPickUpDrop(rfRequest.getPickUpDrop());
					obj.setWardAddress(rfRequest.getWardAddress());

					obj.setOrgId(loginVo.getOrgId());
					obj.setHrId(loginVo.getHrId());
					obj.setEntityCode(loginVo.getEntityCode());
					if (policeImage != null) {
						obj.setPoliceVerificationFile("_policeVerificationFile");
					}

					if (empLetterImage != null) {
						obj.setEmpLetterFile("_empLetterFile");
					}

					obj.setCreatedBy(loginVo.getLoginId());
					obj.setCreatedOn(new Date());

					FirstFacilityRequestEntity objEntity = (FirstFacilityRequestEntity) FirstStepRepo.save(obj);

					String appointLetterImage = rfRequest.getEmpLetterFile();
					if (appointLetterImage != null) {
						byte[] appointLetterDecodeBytes = null;
						if (appointLetterImage != null) {
							appointLetterDecodeBytes = Base64.getDecoder().decode(appointLetterImage);
						}

						String appointLetterfileType = MyConstants.detectFileType(appointLetterDecodeBytes);
						if (appointLetterfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile appointLetterFile = MyConstants.convertToMultipartFile(appointLetterDecodeBytes,
								appointLetterfileType);

						upLoadFileOnServer("FirstForm-empLetterFile", appointLetterFile, objEntity.getResFacilityId());
					}

					String policeVerifImage = rfRequest.getPoliceVerificationFile();
					if (policeVerifImage != null) {
						byte[] policeVerifDecodeBytes = null;
						if (policeVerifImage != null) {
							policeVerifDecodeBytes = Base64.getDecoder().decode(policeVerifImage);
						}

						String policeVeriffileType = MyConstants.detectFileType(policeVerifDecodeBytes);
						if (policeVeriffileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile policeVerificationFileNew = MyConstants
								.convertToMultipartFile(policeVerifDecodeBytes, policeVeriffileType);

						upLoadFileOnServer("FirstForm-policeVerificationFile", policeVerificationFileNew,
								objEntity.getResFacilityId());

					}
				}

				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc("Details Saved Successfully.");

			} else {
				response.setResponseCode(MyConstant.appVersionCodeErr);
				response.setResponseDesc(MyConstant.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return response;
	}

	@Transactional
	public Response<Map<String, Object>> insertRfInfraDetailsAndComliance(SecondInfrastructureDetailsBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String loginId = rfRequest.getLoginId();
		boolean appStatusFlag = logrepo.appVersionStatus(rfRequest.getAppVersion());
		try {
			if (appStatusFlag) {

				SecondInfrastructureDetails instance = SecondInfrsStructureRepo
						.getRfInfraDetailsAndComlianceInstanceById(rfRequest.getTrainingCentre(),
								rfRequest.getSanctionOrder(), rfRequest.getFacilityId());

				if (instance != null) {
					instance.setSanctionOrder(rfRequest.getSanctionOrder());
					instance.setTrainingCentre(rfRequest.getTrainingCentre());
					instance.setFacilityId(rfRequest.getFacilityId());
					instance.setOwnership(rfRequest.getOwnership());
					instance.setBuildingArea(rfRequest.getBuildingArea());
					instance.setRoof(rfRequest.getRoof());
					instance.setPlastering(rfRequest.getPlastering());
					instance.setEmpLetterFile("_empLetterFile");
					instance.setBuildingPlan("_buildingPlan");
					instance.setPhotosBuilding("_photosBuilding");
					instance.setPhotosWalls("_photosWalls");
					instance.setModifyBy(loginId);
					instance.setModifyOn(new Date());
					SecondInfrsStructureRepo.save(instance);

					String selfDeclarationImage = rfRequest.getEmpLetterFile();
					if (selfDeclarationImage != null) {
						byte[] selfDeclarationDecodeBytes = null;
						if (selfDeclarationImage != null) {
							selfDeclarationDecodeBytes = Base64.getDecoder().decode(selfDeclarationImage);
						}

						String selfDeclarationfileType = MyConstants.detectFileType(selfDeclarationDecodeBytes);
						if (selfDeclarationfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile selfDeclaration = MyConstants.convertToMultipartFile(selfDeclarationDecodeBytes,
								selfDeclarationfileType);

						upLoadFileOnServer("secondForm-empLetterFile", selfDeclaration, instance.getInfrastructureId());
					}

					String buildingPlanImage = rfRequest.getBuildingPlan();
					if (buildingPlanImage != null) {
						byte[] buildingPlanDecodeBytes = null;
						if (buildingPlanImage != null) {
							buildingPlanDecodeBytes = Base64.getDecoder().decode(buildingPlanImage);
						}

						String buildingPlanfileType = MyConstants.detectFileType(buildingPlanDecodeBytes);
						if (buildingPlanfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile buildingPlan = MyConstants.convertToMultipartFile(buildingPlanDecodeBytes,
								buildingPlanfileType);
						upLoadFileOnServer("secondForm-buildingPlan", buildingPlan, instance.getInfrastructureId());
					}

					String photosBuildingImage = rfRequest.getPhotosBuilding();
					if (photosBuildingImage != null) {
						byte[] photosBuildingDecodeBytes = null;
						if (photosBuildingImage != null) {
							photosBuildingDecodeBytes = Base64.getDecoder().decode(photosBuildingImage);
						}

						String photosBuildingfileType = MyConstants.detectFileType(photosBuildingDecodeBytes);
						if (photosBuildingfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile photosBuilding = MyConstants.convertToMultipartFile(photosBuildingDecodeBytes,
								photosBuildingfileType);
						upLoadFileOnServer("secondForm-photosBuilding", photosBuilding, instance.getInfrastructureId());
					}

					String photosWallsImage = rfRequest.getPhotosWalls();
					if (photosWallsImage != null) {
						byte[] photosWallsDecodeBytes = null;
						if (photosWallsImage != null) {
							photosWallsDecodeBytes = Base64.getDecoder().decode(photosWallsImage);
						}

						String photosWallsfileType = MyConstants.detectFileType(photosWallsDecodeBytes);
						if (photosWallsfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile photosWalls = MyConstants.convertToMultipartFile(photosWallsDecodeBytes,
								photosWallsfileType);
						upLoadFileOnServer("secondForm-photosWalls", photosWalls, instance.getInfrastructureId());
					}

				} else {
					SecondInfrastructureDetails obj = new SecondInfrastructureDetails();
					obj.setSanctionOrder(rfRequest.getSanctionOrder());
					obj.setTrainingCentre(rfRequest.getTrainingCentre());
					obj.setFacilityId(rfRequest.getFacilityId());
					obj.setOwnership(rfRequest.getOwnership());
					obj.setBuildingArea(rfRequest.getBuildingArea());
					obj.setRoof(rfRequest.getRoof());
					obj.setPlastering(rfRequest.getPlastering());
					obj.setCreatedBy(loginId);
					obj.setCreatedOn(new Date());
					obj.setOrgId(loginVo.getOrgId());
					obj.setHrId(loginVo.getHrId());
					obj.setEntityCode(loginVo.getEntityCode());
					obj.setEmpLetterFile("_empLetterFile");
					obj.setBuildingPlan("_buildingPlan");
					obj.setPhotosBuilding("_photosBuilding");
					obj.setPhotosWalls("_photosWalls");

					SecondInfrastructureDetails objEntity = (SecondInfrastructureDetails) SecondInfrsStructureRepo
							.save(obj);

					String selfDeclarationImage = rfRequest.getEmpLetterFile();
					if (selfDeclarationImage != null) {
						byte[] selfDeclarationDecodeBytes = null;
						if (selfDeclarationImage != null) {
							selfDeclarationDecodeBytes = Base64.getDecoder().decode(selfDeclarationImage);
						}

						String selfDeclarationfileType = MyConstants.detectFileType(selfDeclarationDecodeBytes);
						if (selfDeclarationfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile selfDeclaration = MyConstants.convertToMultipartFile(selfDeclarationDecodeBytes,
								selfDeclarationfileType);

						upLoadFileOnServer("secondForm-empLetterFile", selfDeclaration,
								objEntity.getInfrastructureId());
					}

					String buildingPlanImage = rfRequest.getBuildingPlan();
					if (buildingPlanImage != null) {
						byte[] buildingPlanDecodeBytes = null;
						if (buildingPlanImage != null) {
							buildingPlanDecodeBytes = Base64.getDecoder().decode(buildingPlanImage);
						}

						String buildingPlanfileType = MyConstants.detectFileType(buildingPlanDecodeBytes);
						if (buildingPlanfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile buildingPlan = MyConstants.convertToMultipartFile(buildingPlanDecodeBytes,
								buildingPlanfileType);
						upLoadFileOnServer("secondForm-buildingPlan", buildingPlan, objEntity.getInfrastructureId());
					}

					String photosBuildingImage = rfRequest.getPhotosBuilding();
					if (photosBuildingImage != null) {
						byte[] photosBuildingDecodeBytes = null;
						if (photosBuildingImage != null) {
							photosBuildingDecodeBytes = Base64.getDecoder().decode(photosBuildingImage);
						}

						String photosBuildingfileType = MyConstants.detectFileType(photosBuildingDecodeBytes);
						if (photosBuildingfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile photosBuilding = MyConstants.convertToMultipartFile(photosBuildingDecodeBytes,
								photosBuildingfileType);
						upLoadFileOnServer("secondForm-photosBuilding", photosBuilding,
								objEntity.getInfrastructureId());
					}

					String photosWallsImage = rfRequest.getPhotosWalls();
					if (photosWallsImage != null) {
						byte[] photosWallsDecodeBytes = null;
						if (photosWallsImage != null) {
							photosWallsDecodeBytes = Base64.getDecoder().decode(photosWallsImage);
						}

						String photosWallsfileType = MyConstants.detectFileType(photosWallsDecodeBytes);
						if (photosWallsfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile photosWalls = MyConstants.convertToMultipartFile(photosWallsDecodeBytes,
								photosWallsfileType);
						upLoadFileOnServer("secondForm-photosWalls", photosWalls, objEntity.getInfrastructureId());
					}

				}

				ThirdConformanceOfStandard thiredInstance = ThirdConformanceRepo
						.getThirdConformanceOfStandardInstanceById(rfRequest.getTrainingCentre(),
								rfRequest.getSanctionOrder(), rfRequest.getFacilityId());

				if (thiredInstance == null) {
					ThirdConformanceOfStandard obj = new ThirdConformanceOfStandard();

					obj.setFacilityId(rfRequest.getFacilityId());
					obj.setSactionStatus(1);
					obj.setTrainingCentre(rfRequest.getTrainingCentre());
					obj.setSanctionOrder(rfRequest.getSanctionOrder());
					obj.setCreatedBy(loginId);
					obj.setCreatedOn(new Date());
					obj.setOrgId(loginVo.getOrgId());
					obj.setHrId(loginVo.getHrId());
					obj.setEntityCode(loginVo.getEntityCode());
					obj.setLeakages(rfRequest.getLeakages());
					obj.setConformanceDDU(rfRequest.getConformanceDDU());
					obj.setProtectionStairs(rfRequest.getProtectionStairs());
					obj.setCirculatingArea(rfRequest.getCirculatingArea());
					obj.setCorridor(rfRequest.getCorridor());
					obj.setSecuringWiresDone(rfRequest.getSecuringWiresDone());
					obj.setSwitchBoardsPanelBoards(rfRequest.getSwitchBoardsPanelBoards());
					obj.setHostelNameBoard(rfRequest.getHostelNameBoard());
					obj.setStudentEntitlementBoard(rfRequest.getStudentEntitlementBoard());
					obj.setContactDetailImportantPeople(rfRequest.getContactDetailImportantPeople());
					obj.setBasicInformationBoard(rfRequest.getBasicInformationBoard());
					obj.setFoodSpecificationBoard(rfRequest.getFoodSpecificationBoard());
					obj.setOpenSpaceArea(rfRequest.getOpenSpaceArea());
					obj.setLeakagesProof("_leakagesProof");
					obj.setConformanceDDUProof("_conformanceDDUProof");
					obj.setProtectionStairsProof("_protectionStairsProof");
					obj.setCirculatingAreaProof("_circulatingAreaProof");
					obj.setCorridorProof("_corridorProof");
					obj.setSecuringWiresDoneProof("_securingWiresDoneProof");
					obj.setSwitchBoardsPanelBoardsProof("_switchBoardsPanelBoardsProof");
					obj.setHostelNameBoardProof("_hostelNameBoardproof");
					obj.setStudentEntitlementBoardProof("_studentEntitlementBoardproof");
					obj.setContactDetailImportantPeopleproof("_contactDetailImportantPeopleproof");
					obj.setBasicInformationBoardproof("_basicInformationBoardproof");
					obj.setFoodSpecificationBoardproof("_foodSpecificationBoardproof");

					ThirdConformanceOfStandard objEntity = (ThirdConformanceOfStandard) ThirdConformanceRepo.save(obj);

					String leakagesProofImage = rfRequest.getLeakagesProof();
					if (leakagesProofImage != null) {
						byte[] leakagesProofDecodeBytes = null;
						if (leakagesProofImage != null) {
							leakagesProofDecodeBytes = Base64.getDecoder().decode(leakagesProofImage);
						}

						String leakagesProoffileType = MyConstants.detectFileType(leakagesProofDecodeBytes);
						if (leakagesProoffileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile leakagesProof = MyConstants.convertToMultipartFile(leakagesProofDecodeBytes,
								leakagesProoffileType);
						upLoadFileOnServer("thirdForm-leakagesProof", leakagesProof, objEntity.getConformanceId());
					}

					String conformanceDDUProofImage = rfRequest.getConformanceDDUProof();
					if (conformanceDDUProofImage != null) {
						byte[] conformanceDDUProofDecodeBytes = null;
						if (conformanceDDUProofImage != null) {
							conformanceDDUProofDecodeBytes = Base64.getDecoder().decode(conformanceDDUProofImage);
						}

						String conformanceDDUProoffileType = MyConstants.detectFileType(conformanceDDUProofDecodeBytes);
						if (conformanceDDUProoffileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile conformanceDDUProof = MyConstants
								.convertToMultipartFile(conformanceDDUProofDecodeBytes, conformanceDDUProoffileType);
						upLoadFileOnServer("thirdForm-conformanceDDUProof", conformanceDDUProof,
								objEntity.getConformanceId());
					}

					String protectionStairsProofImage = rfRequest.getProtectionStairsProof();
					if (protectionStairsProofImage != null) {
						byte[] protectionStairsProofDecodeBytes = null;
						if (protectionStairsProofImage != null) {
							protectionStairsProofDecodeBytes = Base64.getDecoder().decode(protectionStairsProofImage);
						}

						String protectionStairsProoffileType = MyConstants
								.detectFileType(protectionStairsProofDecodeBytes);
						if (protectionStairsProoffileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile protectionStairsProof = MyConstants.convertToMultipartFile(
								protectionStairsProofDecodeBytes, protectionStairsProoffileType);
						upLoadFileOnServer("thirdForm-protectionStairsProof", protectionStairsProof,
								objEntity.getConformanceId());
					}

					String circulatingAreaImage = rfRequest.getCirculatingAreaProof();
					if (circulatingAreaImage != null) {
						byte[] circulatingAreaDecodeBytes = null;
						if (circulatingAreaImage != null) {
							circulatingAreaDecodeBytes = Base64.getDecoder().decode(circulatingAreaImage);
						}

						String circulatingAreafileType = MyConstants.detectFileType(circulatingAreaDecodeBytes);
						if (circulatingAreafileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile circulatingAreaProof = MyConstants
								.convertToMultipartFile(circulatingAreaDecodeBytes, circulatingAreafileType);
						upLoadFileOnServer("thirdForm-circulatingAreaProof", circulatingAreaProof,
								objEntity.getConformanceId());
					}

					String corridorImage = rfRequest.getCorridorProof();
					if (corridorImage != null) {
						byte[] corridorDecodeBytes = null;
						if (corridorImage != null) {
							corridorDecodeBytes = Base64.getDecoder().decode(corridorImage);
						}

						String corridorfileType = MyConstants.detectFileType(corridorDecodeBytes);
						if (corridorfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile corridorProof = MyConstants.convertToMultipartFile(corridorDecodeBytes,
								corridorfileType);
						upLoadFileOnServer("thirdForm-corridorProof", corridorProof, objEntity.getConformanceId());
					}

					String securingWiresDoneImage = rfRequest.getSecuringWiresDoneProof();
					if (securingWiresDoneImage != null) {
						byte[] securingWiresDoneDecodeBytes = null;
						if (securingWiresDoneImage != null) {
							securingWiresDoneDecodeBytes = Base64.getDecoder().decode(securingWiresDoneImage);
						}

						String securingWiresDonefileType = MyConstants.detectFileType(securingWiresDoneDecodeBytes);
						if (securingWiresDonefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile securingWiresDoneProof = MyConstants
								.convertToMultipartFile(securingWiresDoneDecodeBytes, securingWiresDonefileType);
						upLoadFileOnServer("thirdForm-securingWiresDoneProof", securingWiresDoneProof,
								objEntity.getConformanceId());
					}

					String switchBoardsPanelBoardsImage = rfRequest.getSwitchBoardsPanelBoardsProof();
					if (switchBoardsPanelBoardsImage != null) {
						byte[] switchBoardsPanelBoardsDecodeBytes = null;
						if (switchBoardsPanelBoardsImage != null) {
							switchBoardsPanelBoardsDecodeBytes = Base64.getDecoder()
									.decode(switchBoardsPanelBoardsImage);
						}

						String switchBoardsPanelBoardsfileType = MyConstants
								.detectFileType(switchBoardsPanelBoardsDecodeBytes);
						if (switchBoardsPanelBoardsfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile switchBoardsPanelBoardsProof = MyConstants.convertToMultipartFile(
								switchBoardsPanelBoardsDecodeBytes, switchBoardsPanelBoardsfileType);
						upLoadFileOnServer("thirdForm-switchBoardsPanelBoardsProof", switchBoardsPanelBoardsProof,
								objEntity.getConformanceId());
					}

					String hostelNameBoardImage = rfRequest.getHostelNameBoardProof();
					if (hostelNameBoardImage != null) {
						byte[] hostelNameBoardDecodeBytes = null;
						if (hostelNameBoardImage != null) {
							hostelNameBoardDecodeBytes = Base64.getDecoder().decode(hostelNameBoardImage);
						}

						String hostelNameBoardfileType = MyConstants.detectFileType(hostelNameBoardDecodeBytes);
						if (hostelNameBoardfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile hostelNameBoardproof = MyConstants
								.convertToMultipartFile(hostelNameBoardDecodeBytes, hostelNameBoardfileType);
						upLoadFileOnServer("thirdForm-hostelNameBoardproof", hostelNameBoardproof,
								objEntity.getConformanceId());
					}

					String studentEntitlementBoardImage = rfRequest.getStudentEntitlementBoardProof();
					if (studentEntitlementBoardImage != null) {
						byte[] studentEntitlementBoardDecodeBytes = null;
						if (studentEntitlementBoardImage != null) {
							studentEntitlementBoardDecodeBytes = Base64.getDecoder()
									.decode(studentEntitlementBoardImage);
						}

						String studentEntitlementBoardfileType = MyConstants
								.detectFileType(studentEntitlementBoardDecodeBytes);
						if (studentEntitlementBoardfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile studentEntitlementBoardproof = MyConstants.convertToMultipartFile(
								studentEntitlementBoardDecodeBytes, studentEntitlementBoardfileType);

						upLoadFileOnServer("thirdForm-studentEntitlementBoardproof", studentEntitlementBoardproof,
								objEntity.getConformanceId());
					}

					String contactDetailImportantPeopleImage = rfRequest.getContactDetailImportantPeopleproof();
					if (contactDetailImportantPeopleImage != null) {
						byte[] contactDetailImportantPeopleDecodeBytes = null;
						if (contactDetailImportantPeopleImage != null) {
							contactDetailImportantPeopleDecodeBytes = Base64.getDecoder()
									.decode(contactDetailImportantPeopleImage);
						}

						String contactDetailImportantPeoplefileType = MyConstants
								.detectFileType(contactDetailImportantPeopleDecodeBytes);
						if (contactDetailImportantPeoplefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile contactDetailImportantPeopleproof = MyConstants.convertToMultipartFile(
								contactDetailImportantPeopleDecodeBytes, contactDetailImportantPeoplefileType);
						upLoadFileOnServer("thirdForm-contactDetailImportantPeopleproof",
								contactDetailImportantPeopleproof, objEntity.getConformanceId());
					}

					String basicInformationBoardImage = rfRequest.getBasicInformationBoardproof();
					if (basicInformationBoardImage != null) {
						byte[] basicInformationBoardDecodeBytes = null;
						if (basicInformationBoardImage != null) {
							basicInformationBoardDecodeBytes = Base64.getDecoder().decode(basicInformationBoardImage);
						}

						String basicInformationBoardfileType = MyConstants
								.detectFileType(basicInformationBoardDecodeBytes);
						if (basicInformationBoardfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile basicInformationBoardproof = MyConstants.convertToMultipartFile(
								basicInformationBoardDecodeBytes, basicInformationBoardfileType);
						upLoadFileOnServer("thirdForm-basicInformationBoardproof", basicInformationBoardproof,
								objEntity.getConformanceId());
					}

					String foodSpecificationBoardImage = rfRequest.getFoodSpecificationBoardproof();
					if (foodSpecificationBoardImage != null) {
						byte[] foodSpecificationBoardDecodeBytes = null;
						if (foodSpecificationBoardImage != null) {
							foodSpecificationBoardDecodeBytes = Base64.getDecoder().decode(foodSpecificationBoardImage);
						}

						String foodSpecificationBoardfileType = MyConstants
								.detectFileType(foodSpecificationBoardDecodeBytes);
						if (foodSpecificationBoardfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile foodSpecificationBoardproof = MyConstants.convertToMultipartFile(
								foodSpecificationBoardDecodeBytes, foodSpecificationBoardfileType);
						upLoadFileOnServer("thirdForm-foodSpecificationBoardproof", foodSpecificationBoardproof,
								objEntity.getConformanceId());
					}

				} else {

					thiredInstance.setLeakages(rfRequest.getLeakages());
					thiredInstance.setConformanceDDU(rfRequest.getConformanceDDU());
					thiredInstance.setProtectionStairs(rfRequest.getProtectionStairs());
					thiredInstance.setCirculatingArea(rfRequest.getCirculatingArea());
					thiredInstance.setCorridor(rfRequest.getCorridor());
					thiredInstance.setSecuringWiresDone(rfRequest.getSecuringWiresDone());
					thiredInstance.setSwitchBoardsPanelBoards(rfRequest.getSwitchBoardsPanelBoards());
					thiredInstance.setHostelNameBoard(rfRequest.getHostelNameBoard());
					thiredInstance.setStudentEntitlementBoard(rfRequest.getStudentEntitlementBoard());
					thiredInstance.setContactDetailImportantPeople(rfRequest.getContactDetailImportantPeople());
					thiredInstance.setBasicInformationBoard(rfRequest.getBasicInformationBoard());
					thiredInstance.setFoodSpecificationBoard(rfRequest.getFoodSpecificationBoard());
					thiredInstance.setOpenSpaceArea(rfRequest.getOpenSpaceArea());
					thiredInstance.setLeakagesProof("_leakagesProof");
					thiredInstance.setConformanceDDUProof("_conformanceDDUProof");
					thiredInstance.setProtectionStairsProof("_protectionStairsProof");
					thiredInstance.setCirculatingAreaProof("_circulatingAreaProof");
					thiredInstance.setCorridorProof("_corridorProof");
					thiredInstance.setSecuringWiresDoneProof("_securingWiresDoneProof");
					thiredInstance.setSwitchBoardsPanelBoardsProof("_switchBoardsPanelBoardsProof");
					thiredInstance.setHostelNameBoardProof("_hostelNameBoardproof");
					thiredInstance.setStudentEntitlementBoardProof("_studentEntitlementBoardproof");
					thiredInstance.setContactDetailImportantPeopleproof("_contactDetailImportantPeopleproof");
					thiredInstance.setBasicInformationBoardproof("_basicInformationBoardproof");
					thiredInstance.setFoodSpecificationBoardproof("_foodSpecificationBoardproof");
					ThirdConformanceRepo.save(thiredInstance);

					String leakagesProofImage = rfRequest.getLeakagesProof();
					if (leakagesProofImage != null) {
						byte[] leakagesProofDecodeBytes = null;
						if (leakagesProofImage != null) {
							leakagesProofDecodeBytes = Base64.getDecoder().decode(leakagesProofImage);
						}

						String leakagesProoffileType = MyConstants.detectFileType(leakagesProofDecodeBytes);
						if (leakagesProoffileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile leakagesProof = MyConstants.convertToMultipartFile(leakagesProofDecodeBytes,
								leakagesProoffileType);
						upLoadFileOnServer("thirdForm-leakagesProof", leakagesProof, thiredInstance.getConformanceId());
					}

					String conformanceDDUProofImage = rfRequest.getConformanceDDUProof();
					if (conformanceDDUProofImage != null) {
						byte[] conformanceDDUProofDecodeBytes = null;
						if (conformanceDDUProofImage != null) {
							conformanceDDUProofDecodeBytes = Base64.getDecoder().decode(conformanceDDUProofImage);
						}

						String conformanceDDUProoffileType = MyConstants.detectFileType(conformanceDDUProofDecodeBytes);
						if (conformanceDDUProoffileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile conformanceDDUProof = MyConstants
								.convertToMultipartFile(conformanceDDUProofDecodeBytes, conformanceDDUProoffileType);
						upLoadFileOnServer("thirdForm-conformanceDDUProof", conformanceDDUProof,
								thiredInstance.getConformanceId());
					}

					String protectionStairsProofImage = rfRequest.getProtectionStairsProof();
					if (protectionStairsProofImage != null) {
						byte[] protectionStairsProofDecodeBytes = null;
						if (protectionStairsProofImage != null) {
							protectionStairsProofDecodeBytes = Base64.getDecoder().decode(protectionStairsProofImage);
						}

						String protectionStairsProoffileType = MyConstants
								.detectFileType(protectionStairsProofDecodeBytes);
						if (protectionStairsProoffileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile protectionStairsProof = MyConstants.convertToMultipartFile(
								protectionStairsProofDecodeBytes, protectionStairsProoffileType);
						upLoadFileOnServer("thirdForm-protectionStairsProof", protectionStairsProof,
								thiredInstance.getConformanceId());
					}

					String circulatingAreaImage = rfRequest.getCirculatingAreaProof();
					if (circulatingAreaImage != null) {
						byte[] circulatingAreaDecodeBytes = null;
						if (circulatingAreaImage != null) {
							circulatingAreaDecodeBytes = Base64.getDecoder().decode(circulatingAreaImage);
						}

						String circulatingAreafileType = MyConstants.detectFileType(circulatingAreaDecodeBytes);
						if (circulatingAreafileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile circulatingAreaProof = MyConstants
								.convertToMultipartFile(circulatingAreaDecodeBytes, circulatingAreafileType);
						upLoadFileOnServer("thirdForm-circulatingAreaProof", circulatingAreaProof,
								thiredInstance.getConformanceId());
					}

					String corridorImage = rfRequest.getCorridorProof();
					if (corridorImage != null) {
						byte[] corridorDecodeBytes = null;
						if (corridorImage != null) {
							corridorDecodeBytes = Base64.getDecoder().decode(corridorImage);
						}

						String corridorfileType = MyConstants.detectFileType(corridorDecodeBytes);
						if (corridorfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile corridorProof = MyConstants.convertToMultipartFile(corridorDecodeBytes,
								corridorfileType);
						upLoadFileOnServer("thirdForm-corridorProof", corridorProof, thiredInstance.getConformanceId());
					}

					String securingWiresDoneImage = rfRequest.getSecuringWiresDoneProof();
					if (securingWiresDoneImage != null) {
						byte[] securingWiresDoneDecodeBytes = null;
						if (securingWiresDoneImage != null) {
							securingWiresDoneDecodeBytes = Base64.getDecoder().decode(securingWiresDoneImage);
						}

						String securingWiresDonefileType = MyConstants.detectFileType(securingWiresDoneDecodeBytes);
						if (securingWiresDonefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile securingWiresDoneProof = MyConstants
								.convertToMultipartFile(securingWiresDoneDecodeBytes, securingWiresDonefileType);
						upLoadFileOnServer("thirdForm-securingWiresDoneProof", securingWiresDoneProof,
								thiredInstance.getConformanceId());
					}

					String switchBoardsPanelBoardsImage = rfRequest.getSwitchBoardsPanelBoardsProof();
					if (switchBoardsPanelBoardsImage != null) {
						byte[] switchBoardsPanelBoardsDecodeBytes = null;
						if (switchBoardsPanelBoardsImage != null) {
							switchBoardsPanelBoardsDecodeBytes = Base64.getDecoder()
									.decode(switchBoardsPanelBoardsImage);
						}

						String switchBoardsPanelBoardsfileType = MyConstants
								.detectFileType(switchBoardsPanelBoardsDecodeBytes);
						if (switchBoardsPanelBoardsfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile switchBoardsPanelBoardsProof = MyConstants.convertToMultipartFile(
								switchBoardsPanelBoardsDecodeBytes, switchBoardsPanelBoardsfileType);
						upLoadFileOnServer("thirdForm-switchBoardsPanelBoardsProof", switchBoardsPanelBoardsProof,
								thiredInstance.getConformanceId());
					}

					String hostelNameBoardImage = rfRequest.getHostelNameBoardProof();
					if (hostelNameBoardImage != null) {
						byte[] hostelNameBoardDecodeBytes = null;
						if (hostelNameBoardImage != null) {
							hostelNameBoardDecodeBytes = Base64.getDecoder().decode(hostelNameBoardImage);
						}

						String hostelNameBoardfileType = MyConstants.detectFileType(hostelNameBoardDecodeBytes);
						if (hostelNameBoardfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile hostelNameBoardproof = MyConstants
								.convertToMultipartFile(hostelNameBoardDecodeBytes, hostelNameBoardfileType);
						upLoadFileOnServer("thirdForm-hostelNameBoardproof", hostelNameBoardproof,
								thiredInstance.getConformanceId());
					}

					String studentEntitlementBoardImage = rfRequest.getStudentEntitlementBoardProof();
					if (studentEntitlementBoardImage != null) {
						byte[] studentEntitlementBoardDecodeBytes = null;
						if (studentEntitlementBoardImage != null) {
							studentEntitlementBoardDecodeBytes = Base64.getDecoder()
									.decode(studentEntitlementBoardImage);
						}

						String studentEntitlementBoardfileType = MyConstants
								.detectFileType(studentEntitlementBoardDecodeBytes);
						if (studentEntitlementBoardfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile studentEntitlementBoardproof = MyConstants.convertToMultipartFile(
								studentEntitlementBoardDecodeBytes, studentEntitlementBoardfileType);

						upLoadFileOnServer("thirdForm-studentEntitlementBoardproof", studentEntitlementBoardproof,
								thiredInstance.getConformanceId());
					}

					String contactDetailImportantPeopleImage = rfRequest.getContactDetailImportantPeopleproof();
					if (contactDetailImportantPeopleImage != null) {
						byte[] contactDetailImportantPeopleDecodeBytes = null;
						if (contactDetailImportantPeopleImage != null) {
							contactDetailImportantPeopleDecodeBytes = Base64.getDecoder()
									.decode(contactDetailImportantPeopleImage);
						}

						String contactDetailImportantPeoplefileType = MyConstants
								.detectFileType(contactDetailImportantPeopleDecodeBytes);
						if (contactDetailImportantPeoplefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile contactDetailImportantPeopleproof = MyConstants.convertToMultipartFile(
								contactDetailImportantPeopleDecodeBytes, contactDetailImportantPeoplefileType);
						upLoadFileOnServer("thirdForm-contactDetailImportantPeopleproof",
								contactDetailImportantPeopleproof, thiredInstance.getConformanceId());
					}

					String basicInformationBoardImage = rfRequest.getBasicInformationBoardproof();
					if (basicInformationBoardImage != null) {
						byte[] basicInformationBoardDecodeBytes = null;
						if (basicInformationBoardImage != null) {
							basicInformationBoardDecodeBytes = Base64.getDecoder().decode(basicInformationBoardImage);
						}

						String basicInformationBoardfileType = MyConstants
								.detectFileType(basicInformationBoardDecodeBytes);
						if (basicInformationBoardfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile basicInformationBoardproof = MyConstants.convertToMultipartFile(
								basicInformationBoardDecodeBytes, basicInformationBoardfileType);
						upLoadFileOnServer("thirdForm-basicInformationBoardproof", basicInformationBoardproof,
								thiredInstance.getConformanceId());
					}

					String foodSpecificationBoardImage = rfRequest.getFoodSpecificationBoardproof();
					if (foodSpecificationBoardImage != null) {
						byte[] foodSpecificationBoardDecodeBytes = null;
						if (foodSpecificationBoardImage != null) {
							foodSpecificationBoardDecodeBytes = Base64.getDecoder().decode(foodSpecificationBoardImage);
						}

						String foodSpecificationBoardfileType = MyConstants
								.detectFileType(foodSpecificationBoardDecodeBytes);
						if (foodSpecificationBoardfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile foodSpecificationBoardproof = MyConstants.convertToMultipartFile(
								foodSpecificationBoardDecodeBytes, foodSpecificationBoardfileType);
						upLoadFileOnServer("thirdForm-foodSpecificationBoardproof", foodSpecificationBoardproof,
								thiredInstance.getConformanceId());
					}

				}

				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc("Details Saved Successfully.");

			} else {
				response.setResponseCode(MyConstant.appVersionCodeErr);
				response.setResponseDesc(MyConstant.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return response;
	}

	@Transactional
	public Response<Map<String, Object>> insertRfLivingAreaInformation(FourthLivingAreaRequestEntityBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean appStatusFlag = logrepo.appVersionStatus(rfRequest.getAppVersion());
		int count = 1;
		List<Integer> roomNumberList = fourthLivingRoomRepo.getRoomNumbers(rfRequest.getTrainingCentre(),
				rfRequest.getSanctionOrder(), rfRequest.getFacilityId());
		try {
			if (appStatusFlag) {

				FourthLivingAreaRequestEntity obj = new FourthLivingAreaRequestEntity();
				obj.setFacilityId(rfRequest.getFacilityId());
				obj.setSactionStatus(1);
				obj.setTrainingCentre(rfRequest.getTrainingCentre());
				obj.setSanctionOrder(rfRequest.getSanctionOrder());
				obj.setCreatedBy(loginVo.getLoginId());
				obj.setCreatedOn(new Date());
				obj.setModifyBy(loginVo.getLoginId());
				obj.setModifyOn(new Date());
				obj.setOrgId(loginVo.getOrgId());
				obj.setHrId(loginVo.getHrId());
				obj.setEntityCode(loginVo.getEntityCode());

				if (roomNumberList != null && !roomNumberList.isEmpty()) {
					List<Integer> sorted = new ArrayList<>(roomNumberList);
					Collections.sort(sorted);

					int start = sorted.get(0);
					int end = sorted.get(sorted.size() - 1);

					Set<Integer> existing = new HashSet<>(sorted);

					boolean assigned = false;
					for (int expected = start; expected <= end; expected++) {
						if (!existing.contains(expected)) {
							obj.setRoomNumber(expected);
							assigned = true;
							break;
						}
					}

					if (!assigned) {
						obj.setRoomNumber(end + 1);
					}
				} else {
					obj.setRoomNumber(count);
				}

				obj.setRoofType(rfRequest.getRoofType());
				obj.setFalseCeiling(rfRequest.getFalseCeiling());
				obj.setCeilingHeight(rfRequest.getCeilingHeight());
				obj.setLength(rfRequest.getLength());
				obj.setWidth(rfRequest.getWidth());
				obj.setArea(rfRequest.getArea());
				obj.setWindowArea(rfRequest.getWindowArea());
				obj.setAirConditioning(rfRequest.getAirConditioning());
				obj.setCot(rfRequest.getCot());
				obj.setMattress(rfRequest.getMattress());
				obj.setBedSheet(rfRequest.getBedSheet());
				obj.setStorage(rfRequest.getStorage());
				obj.setInfoBoard(rfRequest.getInfoBoard());
				obj.setStudentsPermitted(rfRequest.getStudentsPermitted());
				obj.setLights(rfRequest.getLights());
				obj.setFans(rfRequest.getFans());
				obj.setTypeOfRoofFilePath("_typeOfRoofFile");
				obj.setFalseCeilingFilePath("_falseCeilingFile");
				obj.setCeilingHeightFilePath("_ceilingHeightFile");
				obj.setAreaFilePath("_areaFile");
				obj.setWindowAreaFilePath("_windowAreaFile");
				obj.setAirConditioningFilePath("_airConditioningFile");
				obj.setCotFilePath("_cotFile");
				obj.setMattressFilePath("_mattressFile");
				obj.setBedSheetFilePath("_bedSheetFile");
				obj.setStorageFilePath("_storageFile");
				obj.setInfoBoardFilePath("_infoBoardFile");
				obj.setLightsFilePath("_lightsFile");
				obj.setFansFilePath("_fansFile");

				FourthLivingAreaRequestEntity objEntity = (FourthLivingAreaRequestEntity) fourthLivingRoomRepo
						.save(obj);

				int totalRfCapacity = repo.getTotalCapacity(rfRequest.getSanctionOrder(), objEntity.getRoomNumber(),
						rfRequest.getFacilityId());

				objEntity.setRfRoomCapacity(totalRfCapacity);
				fourthLivingRoomRepo.save(objEntity);

				String typeOfRoofImage = rfRequest.getTypeOfRoofFilePath();
				if (typeOfRoofImage != null) {
					byte[] typeOfRoofDecodeBytes = null;
					if (typeOfRoofImage != null) {
						typeOfRoofDecodeBytes = Base64.getDecoder().decode(typeOfRoofImage);
					}

					String typeOfRooffileType = MyConstants.detectFileType(typeOfRoofDecodeBytes);
					if (typeOfRooffileType.equals("4044")) {
						response.setResponseCode(MyConstants.fileFormatCodeErr);
						response.setResponseDesc(MyConstants.fileFormatNameErr);
						return response;
					}
					MultipartFile typeOfRoofFile = MyConstants.convertToMultipartFile(typeOfRoofDecodeBytes,
							typeOfRooffileType);
					upLoadFileOnServer("fourthForm-typeOfRoofFile", typeOfRoofFile, objEntity.getLivingAreaId());
				}

				String falseCeilingImage = rfRequest.getFalseCeilingFilePath();
				if (falseCeilingImage != null) {
					byte[] falseCeilingDecodeBytes = null;
					if (falseCeilingImage != null) {
						falseCeilingDecodeBytes = Base64.getDecoder().decode(falseCeilingImage);
					}

					String falseCeilingfileType = MyConstants.detectFileType(falseCeilingDecodeBytes);
					if (falseCeilingfileType.equals("4044")) {
						response.setResponseCode(MyConstants.fileFormatCodeErr);
						response.setResponseDesc(MyConstants.fileFormatNameErr);
						return response;
					}
					MultipartFile falseCeilingFile = MyConstants.convertToMultipartFile(falseCeilingDecodeBytes,
							falseCeilingfileType);
					upLoadFileOnServer("fourthForm-falseCeilingFile", falseCeilingFile, objEntity.getLivingAreaId());
				}

				String ceilingHeightImage = rfRequest.getCeilingHeightFilePath();
				if (ceilingHeightImage != null) {
					byte[] ceilingHeightDecodeBytes = null;
					if (ceilingHeightImage != null) {
						ceilingHeightDecodeBytes = Base64.getDecoder().decode(ceilingHeightImage);
					}

					String ceilingHeightfileType = MyConstants.detectFileType(ceilingHeightDecodeBytes);
					if (ceilingHeightfileType.equals("4044")) {
						response.setResponseCode(MyConstants.fileFormatCodeErr);
						response.setResponseDesc(MyConstants.fileFormatNameErr);
						return response;
					}
					MultipartFile ceilingHeightFile = MyConstants.convertToMultipartFile(ceilingHeightDecodeBytes,
							ceilingHeightfileType);
					upLoadFileOnServer("fourthForm-ceilingHeightFile", ceilingHeightFile, objEntity.getLivingAreaId());
				}

				String areaImage = rfRequest.getAreaFilePath();
				if (areaImage != null) {
					byte[] areaDecodeBytes = null;
					if (areaImage != null) {
						areaDecodeBytes = Base64.getDecoder().decode(areaImage);
					}

					String areafileType = MyConstants.detectFileType(areaDecodeBytes);
					if (areafileType.equals("4044")) {
						response.setResponseCode(MyConstants.fileFormatCodeErr);
						response.setResponseDesc(MyConstants.fileFormatNameErr);
						return response;
					}
					MultipartFile areaFile = MyConstants.convertToMultipartFile(areaDecodeBytes, areafileType);
					upLoadFileOnServer("fourthForm-areaFile", areaFile, objEntity.getLivingAreaId());
				}

				String windowAreaImage = rfRequest.getWindowAreaFilePath();
				if (windowAreaImage != null) {
					byte[] windowAreaDecodeBytes = null;
					if (windowAreaImage != null) {
						windowAreaDecodeBytes = Base64.getDecoder().decode(windowAreaImage);
					}

					String windowAreafileType = MyConstants.detectFileType(windowAreaDecodeBytes);
					if (windowAreafileType.equals("4044")) {
						response.setResponseCode(MyConstants.fileFormatCodeErr);
						response.setResponseDesc(MyConstants.fileFormatNameErr);
						return response;
					}
					MultipartFile windowAreaFile = MyConstants.convertToMultipartFile(windowAreaDecodeBytes,
							windowAreafileType);
					upLoadFileOnServer("fourthForm-windowAreaFile", windowAreaFile, objEntity.getLivingAreaId());
				}

				String airConditioningImage = rfRequest.getAirConditioningFilePath();
				if (airConditioningImage != null) {
					byte[] airConditioningDecodeBytes = null;
					if (airConditioningImage != null) {
						airConditioningDecodeBytes = Base64.getDecoder().decode(airConditioningImage);
					}

					String airConditioningfileType = MyConstants.detectFileType(airConditioningDecodeBytes);
					if (airConditioningfileType.equals("4044")) {
						response.setResponseCode(MyConstants.fileFormatCodeErr);
						response.setResponseDesc(MyConstants.fileFormatNameErr);
						return response;
					}
					MultipartFile airConditioningFile = MyConstants.convertToMultipartFile(airConditioningDecodeBytes,
							airConditioningfileType);
					upLoadFileOnServer("fourthForm-airConditioningFile", airConditioningFile,
							objEntity.getLivingAreaId());
				}

				String cotImage = rfRequest.getCotFilePath();
				if (cotImage != null) {
					byte[] cotDecodeBytes = null;
					if (cotImage != null) {
						cotDecodeBytes = Base64.getDecoder().decode(cotImage);
					}

					String cotfileType = MyConstants.detectFileType(cotDecodeBytes);
					if (cotfileType.equals("4044")) {
						response.setResponseCode(MyConstants.fileFormatCodeErr);
						response.setResponseDesc(MyConstants.fileFormatNameErr);
						return response;
					}
					MultipartFile cotFile = MyConstants.convertToMultipartFile(cotDecodeBytes, cotfileType);
					upLoadFileOnServer("fourthForm-cotFile", cotFile, objEntity.getLivingAreaId());
				}

				String mattressImage = rfRequest.getMattressFilePath();
				if (mattressImage != null) {
					byte[] mattressDecodeBytes = null;
					if (mattressImage != null) {
						mattressDecodeBytes = Base64.getDecoder().decode(mattressImage);
					}

					String mattressfileType = MyConstants.detectFileType(mattressDecodeBytes);
					if (mattressfileType.equals("4044")) {
						response.setResponseCode(MyConstants.fileFormatCodeErr);
						response.setResponseDesc(MyConstants.fileFormatNameErr);
						return response;
					}
					MultipartFile mattressFile = MyConstants.convertToMultipartFile(mattressDecodeBytes,
							mattressfileType);
					upLoadFileOnServer("fourthForm-mattressFile", mattressFile, objEntity.getLivingAreaId());
				}

				String bedSheetImage = rfRequest.getBedSheetFilePath();
				if (bedSheetImage != null) {
					byte[] bedSheetDecodeBytes = null;
					if (bedSheetImage != null) {
						bedSheetDecodeBytes = Base64.getDecoder().decode(bedSheetImage);
					}

					String bedSheetfileType = MyConstants.detectFileType(bedSheetDecodeBytes);
					if (bedSheetfileType.equals("4044")) {
						response.setResponseCode(MyConstants.fileFormatCodeErr);
						response.setResponseDesc(MyConstants.fileFormatNameErr);
						return response;
					}
					MultipartFile bedSheetFile = MyConstants.convertToMultipartFile(bedSheetDecodeBytes,
							bedSheetfileType);
					upLoadFileOnServer("fourthForm-bedSheetFile", bedSheetFile, objEntity.getLivingAreaId());
				}

				String storageImage = rfRequest.getStorageFilePath();
				if (storageImage != null) {
					byte[] storageDecodeBytes = null;
					if (storageImage != null) {
						storageDecodeBytes = Base64.getDecoder().decode(storageImage);
					}

					String storagefileType = MyConstants.detectFileType(storageDecodeBytes);
					if (storagefileType.equals("4044")) {
						response.setResponseCode(MyConstants.fileFormatCodeErr);
						response.setResponseDesc(MyConstants.fileFormatNameErr);
						return response;
					}
					MultipartFile storageFile = MyConstants.convertToMultipartFile(storageDecodeBytes, storagefileType);
					upLoadFileOnServer("fourthForm-storageFile", storageFile, objEntity.getLivingAreaId());
				}

				String infoBoardImage = rfRequest.getInfoBoardFilePath();
				if (infoBoardImage != null) {
					byte[] infoBoardDecodeBytes = null;
					if (infoBoardImage != null) {
						infoBoardDecodeBytes = Base64.getDecoder().decode(infoBoardImage);
					}

					String infoBoardfileType = MyConstants.detectFileType(infoBoardDecodeBytes);
					if (infoBoardfileType.equals("4044")) {
						response.setResponseCode(MyConstants.fileFormatCodeErr);
						response.setResponseDesc(MyConstants.fileFormatNameErr);
						return response;
					}
					MultipartFile infoBoardFile = MyConstants.convertToMultipartFile(infoBoardDecodeBytes,
							infoBoardfileType);
					upLoadFileOnServer("fourthForm-infoBoardFile", infoBoardFile, objEntity.getLivingAreaId());
				}

				String lightsImage = rfRequest.getLightsFilePath();
				if (lightsImage != null) {
					byte[] lightsDecodeBytes = null;
					if (lightsImage != null) {
						lightsDecodeBytes = Base64.getDecoder().decode(lightsImage);
					}

					String lightsfileType = MyConstants.detectFileType(lightsDecodeBytes);
					if (lightsfileType.equals("4044")) {
						response.setResponseCode(MyConstants.fileFormatCodeErr);
						response.setResponseDesc(MyConstants.fileFormatNameErr);
						return response;
					}
					MultipartFile lightsFile = MyConstants.convertToMultipartFile(lightsDecodeBytes, lightsfileType);
					upLoadFileOnServer("fourthForm-lightsFile", lightsFile, objEntity.getLivingAreaId());
				}

				String fansImage = rfRequest.getFansFilePath();
				if (fansImage != null) {
					byte[] fansDecodeBytes = null;
					if (fansImage != null) {
						fansDecodeBytes = Base64.getDecoder().decode(fansImage);
					}

					String fansfileType = MyConstants.detectFileType(fansDecodeBytes);
					if (fansfileType.equals("4044")) {
						response.setResponseCode(MyConstants.fileFormatCodeErr);
						response.setResponseDesc(MyConstants.fileFormatNameErr);
						return response;
					}
					MultipartFile fansFile = MyConstants.convertToMultipartFile(fansDecodeBytes, fansfileType);
					upLoadFileOnServer("fourthForm-fansFile", fansFile, objEntity.getLivingAreaId());
				}

				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc("Details Saved Successfully.");

			} else {
				response.setResponseCode(MyConstant.appVersionCodeErr);
				response.setResponseDesc(MyConstant.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return response;
	}

	@Transactional
	public Response<Map<String, Object>> insertRfToiletRoomInformation(FifthToiletsDetialsBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean appStatusFlag = logrepo.appVersionStatus(rfRequest.getAppVersion());
		try {
			if (appStatusFlag) {

				FifthToiletsDetialsEntity obj = new FifthToiletsDetialsEntity();
				obj.setSactionStatus(1);
				obj.setFacilityId(rfRequest.getFacilityId());
				obj.setTrainingCentre(rfRequest.getTrainingCentre());
				obj.setSanctionOrder(rfRequest.getSanctionOrder());
				obj.setType(rfRequest.getType());
				obj.setLights(rfRequest.getLights());
				obj.setFlooring(rfRequest.getFlooring());
				obj.setRunningWater(rfRequest.getRunningWater());
				obj.setCreatedBy(loginVo.getLoginId());
				obj.setCreatedOn(new Date());
				obj.setModifyBy(loginVo.getLoginId());
				obj.setModifyOn(new Date());
				obj.setOrgId(loginVo.getOrgId());
				obj.setHrId(loginVo.getHrId());
				obj.setEntityCode(loginVo.getEntityCode());
				obj.setProofFloor("_floorProof");
				obj.setProofLight("_lightProof");
				obj.setRunningWaterFile("_runningWater");
				FifthToiletsDetialsEntity objEntity = (FifthToiletsDetialsEntity) FifthToiletsDetailsRepo.save(obj);

				String floorProofImage = rfRequest.getProofFloor();
				if (floorProofImage != null) {
					byte[] floorProofDecodeBytes = null;
					if (floorProofImage != null) {
						floorProofDecodeBytes = Base64.getDecoder().decode(floorProofImage);
					}
					String floorProoffileType = MyConstants.detectFileType(floorProofDecodeBytes);
					if (floorProoffileType.equals("4044")) {
						response.setResponseCode(MyConstants.fileFormatCodeErr);
						response.setResponseDesc(MyConstants.fileFormatNameErr);
						return response;
					}
					MultipartFile floorProof = MyConstants.convertToMultipartFile(floorProofDecodeBytes,
							floorProoffileType);
					upLoadFileOnServer("fifthForm-floorProof", floorProof, objEntity.getResToiletId());
				}

				String lightProofImage = rfRequest.getProofLight();
				if (lightProofImage != null) {
					byte[] lightProofDecodeBytes = null;
					if (lightProofImage != null) {
						lightProofDecodeBytes = Base64.getDecoder().decode(lightProofImage);
					}
					String lightProoffileType = MyConstants.detectFileType(lightProofDecodeBytes);
					if (lightProoffileType.equals("4044")) {
						response.setResponseCode(MyConstants.fileFormatCodeErr);
						response.setResponseDesc(MyConstants.fileFormatNameErr);
						return response;
					}
					MultipartFile lightProof = MyConstants.convertToMultipartFile(lightProofDecodeBytes,
							lightProoffileType);
					upLoadFileOnServer("fifthForm-lightProof", lightProof, objEntity.getResToiletId());
				}

				String runningWaterImage = rfRequest.getRunningWaterFile();
				if (runningWaterImage != null) {
					byte[] runningWaterDecodeBytes = null;
					if (runningWaterImage != null) {
						runningWaterDecodeBytes = Base64.getDecoder().decode(runningWaterImage);
					}
					String runningWaterfileType = MyConstants.detectFileType(runningWaterDecodeBytes);
					if (runningWaterfileType.equals("4044")) {
						response.setResponseCode(MyConstants.fileFormatCodeErr);
						response.setResponseDesc(MyConstants.fileFormatNameErr);
						return response;
					}
					MultipartFile runningWater = MyConstants.convertToMultipartFile(runningWaterDecodeBytes,
							runningWaterfileType);
					upLoadFileOnServer("fifthForm-runningWater", runningWater, objEntity.getResToiletId());
				}

				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc("Details Saved Successfully.");

			} else {
				response.setResponseCode(MyConstant.appVersionCodeErr);
				response.setResponseDesc(MyConstant.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return response;

	}

	public Response<Map<String, Object>> insertRfNonLivingAreaInformation(SeventhRequestBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean appStatusFlag = logrepo.appVersionStatus(rfRequest.getAppVersion());
		try {
			if (appStatusFlag) {

				SeventhRequestEntity instanse = SeventhFormRepo.getSeventhRequestInstance(rfRequest.getTrainingCentre(),
						rfRequest.getSanctionOrder(), rfRequest.getFacilityId());

				if (instanse == null) {
					SeventhRequestEntity obj = new SeventhRequestEntity();
					obj.setSactionStatus(1);
					obj.setFacilityId(rfRequest.getFacilityId());
					obj.setTrainingCentre(rfRequest.getTrainingCentre());
					obj.setSanctionOrder(rfRequest.getSanctionOrder());
					obj.setCreatedBy(loginVo.getLoginId());
					obj.setCreatedOn(new Date());
					obj.setModifyBy(loginVo.getLoginId());
					obj.setModifyOn(new Date());
					obj.setOrgId(loginVo.getOrgId());
					obj.setHrId(loginVo.getHrId());
					obj.setEntityCode(loginVo.getEntityCode());
					obj.setPreparedFood(rfRequest.getPreparedFood());

					if (rfRequest.getPreparedFood().trim().equals("Yes")) {
						obj.setKitchenLength(rfRequest.getKitchenLength());
						obj.setKitchenWidth(rfRequest.getKitchenWidth());
						obj.setKitchenArea(rfRequest.getKitchenArea());
					}

					obj.setSeparateAreas(rfRequest.getSeparateAreas());
					if (rfRequest.getSeparateAreas().trim().equals("No")) {
						obj.setDiningRecreationLength(rfRequest.getDiningRecreationLength());
						obj.setDiningRecreationWidth(rfRequest.getDiningRecreationWidth());
						obj.setDiningRecreationArea(rfRequest.getDiningRecreationArea());
					}

					obj.setNoOfSeats(rfRequest.getNoOfSeats());
					obj.setWashArea(rfRequest.getWashArea());
					obj.setTvAvailable(rfRequest.getTvAvailable());
					obj.setDiningLength(rfRequest.getDiningLength());
					obj.setDiningWidth(rfRequest.getDiningWidth());
					obj.setDiningArea(rfRequest.getDiningArea());
					obj.setRecreationLength(rfRequest.getRecreationLength());
					obj.setRecreationWidth(rfRequest.getRecreationWidth());
					obj.setRecreationArea(rfRequest.getRecreationArea());
					obj.setReceptionArea(rfRequest.getReceptionArea());
					obj.setPreparedFoodFile("_preparedFood");
					obj.setReceptionAreaFile("_receptionArea");
					obj.setDiningAreaFile("_diningArea");
					obj.setRecreationAreaFile("_recreationArea");
					obj.setDiningRecreationAreaFile("_diningRecreationArea");

					SeventhRequestEntity objEntity = (SeventhRequestEntity) SeventhFormRepo.save(obj);

					String preparedFood = rfRequest.getPreparedFoodFile();
					if (preparedFood != null) {
						byte[] preparedFoodDecodeBytes = null;
						if (preparedFood != null) {
							preparedFoodDecodeBytes = Base64.getDecoder().decode(preparedFood);
						}
						String preparedFoodfileType = MyConstants.detectFileType(preparedFoodDecodeBytes);
						if (preparedFoodfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile preparedFoodFile = MyConstants.convertToMultipartFile(preparedFoodDecodeBytes,
								preparedFoodfileType);
						upLoadFileOnServer("seventhForm-preparedFood", preparedFoodFile, objEntity.getNonLivingId());
					}

					String receptionAreaImage = rfRequest.getReceptionAreaFile();
					if (receptionAreaImage != null) {
						byte[] receptionAreaDecodeBytes = null;
						if (receptionAreaImage != null) {
							receptionAreaDecodeBytes = Base64.getDecoder().decode(receptionAreaImage);
						}
						String receptionAreafileType = MyConstants.detectFileType(receptionAreaDecodeBytes);
						if (receptionAreafileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile receptionArea = MyConstants.convertToMultipartFile(receptionAreaDecodeBytes,
								receptionAreafileType);
						upLoadFileOnServer("seventhForm-receptionArea", receptionArea, objEntity.getNonLivingId());
					}

					String diningAreaImage = rfRequest.getDiningAreaFile();
					if (diningAreaImage != null) {
						byte[] diningAreaDecodeBytes = null;
						if (diningAreaImage != null) {
							diningAreaDecodeBytes = Base64.getDecoder().decode(diningAreaImage);
						}
						String diningAreafileType = MyConstants.detectFileType(diningAreaDecodeBytes);
						if (diningAreafileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile diningArea = MyConstants.convertToMultipartFile(diningAreaDecodeBytes,
								diningAreafileType);
						upLoadFileOnServer("seventhForm-diningArea", diningArea, objEntity.getNonLivingId());
					}

					String recreationAreaImage = rfRequest.getRecreationAreaFile();
					if (recreationAreaImage != null) {
						byte[] recreationAreaDecodeBytes = null;
						if (recreationAreaImage != null) {
							recreationAreaDecodeBytes = Base64.getDecoder().decode(recreationAreaImage);
						}
						String recreationAreafileType = MyConstants.detectFileType(recreationAreaDecodeBytes);
						if (recreationAreafileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile recreationArea = MyConstants.convertToMultipartFile(recreationAreaDecodeBytes,
								recreationAreafileType);
						upLoadFileOnServer("seventhForm-recreationArea", recreationArea, objEntity.getNonLivingId());
					}

					String diningRecreationAreaImage = rfRequest.getDiningRecreationAreaFile();
					if (diningRecreationAreaImage != null) {
						byte[] diningRecreationAreaDecodeBytes = null;
						if (diningRecreationAreaImage != null) {
							diningRecreationAreaDecodeBytes = Base64.getDecoder().decode(diningRecreationAreaImage);
						}
						String diningRecreationAreafileType = MyConstants
								.detectFileType(diningRecreationAreaDecodeBytes);
						if (diningRecreationAreafileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile diningRecreationArea = MyConstants
								.convertToMultipartFile(diningRecreationAreaDecodeBytes, diningRecreationAreafileType);
						upLoadFileOnServer("seventhForm-diningRecreationArea", diningRecreationArea,
								objEntity.getNonLivingId());
					}

				} else {

					instanse.setModifyBy(loginVo.getLoginId());
					instanse.setModifyOn(new Date());
					instanse.setPreparedFood(rfRequest.getPreparedFood());

					if (rfRequest.getPreparedFood().trim().equals("Yes")) {
						instanse.setKitchenLength(rfRequest.getKitchenLength());
						instanse.setKitchenWidth(rfRequest.getKitchenWidth());
						instanse.setKitchenArea(rfRequest.getKitchenArea());
					}

					instanse.setSeparateAreas(rfRequest.getSeparateAreas());
					if (rfRequest.getSeparateAreas().trim().equals("No")) {
						instanse.setDiningRecreationLength(rfRequest.getDiningRecreationLength());
						instanse.setDiningRecreationWidth(rfRequest.getDiningRecreationWidth());
						instanse.setDiningRecreationArea(rfRequest.getDiningRecreationArea());
					}
					instanse.setNoOfSeats(rfRequest.getNoOfSeats());
					instanse.setWashArea(rfRequest.getWashArea());
					instanse.setTvAvailable(rfRequest.getTvAvailable());
					instanse.setDiningLength(rfRequest.getDiningLength());
					instanse.setDiningWidth(rfRequest.getDiningWidth());
					instanse.setDiningArea(rfRequest.getDiningArea());
					instanse.setRecreationLength(rfRequest.getRecreationLength());
					instanse.setRecreationWidth(rfRequest.getRecreationWidth());
					instanse.setRecreationArea(rfRequest.getRecreationArea());
					instanse.setReceptionArea(rfRequest.getReceptionArea());
					instanse.setPreparedFoodFile("_preparedFood");
					instanse.setReceptionAreaFile("_receptionArea");
					instanse.setDiningAreaFile("_diningArea");
					instanse.setRecreationAreaFile("_recreationArea");
					instanse.setDiningRecreationAreaFile("_diningRecreationArea");

					SeventhFormRepo.save(instanse);

					String preparedFood = rfRequest.getPreparedFoodFile();
					if (preparedFood != null) {
						byte[] preparedFoodDecodeBytes = null;
						if (preparedFood != null) {
							preparedFoodDecodeBytes = Base64.getDecoder().decode(preparedFood);
						}
						String preparedFoodfileType = MyConstants.detectFileType(preparedFoodDecodeBytes);
						if (preparedFoodfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile preparedFoodFile = MyConstants.convertToMultipartFile(preparedFoodDecodeBytes,
								preparedFoodfileType);
						upLoadFileOnServer("seventhForm-preparedFood", preparedFoodFile, instanse.getNonLivingId());
					}

					String receptionAreaImage = rfRequest.getReceptionAreaFile();
					if (receptionAreaImage != null) {
						byte[] receptionAreaDecodeBytes = null;
						if (receptionAreaImage != null) {
							receptionAreaDecodeBytes = Base64.getDecoder().decode(receptionAreaImage);
						}
						String receptionAreafileType = MyConstants.detectFileType(receptionAreaDecodeBytes);
						if (receptionAreafileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile receptionArea = MyConstants.convertToMultipartFile(receptionAreaDecodeBytes,
								receptionAreafileType);
						upLoadFileOnServer("seventhForm-receptionArea", receptionArea, instanse.getNonLivingId());
					}
					String diningAreaImage = rfRequest.getDiningAreaFile();
					if (diningAreaImage != null) {
						byte[] diningAreaDecodeBytes = null;
						if (diningAreaImage != null) {
							diningAreaDecodeBytes = Base64.getDecoder().decode(diningAreaImage);
						}
						String diningAreafileType = MyConstants.detectFileType(diningAreaDecodeBytes);
						if (diningAreafileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile diningArea = MyConstants.convertToMultipartFile(diningAreaDecodeBytes,
								diningAreafileType);
						upLoadFileOnServer("seventhForm-diningArea", diningArea, instanse.getNonLivingId());
					}

					String recreationAreaImage = rfRequest.getRecreationAreaFile();
					if (recreationAreaImage != null) {
						byte[] recreationAreaDecodeBytes = null;
						if (recreationAreaImage != null) {
							recreationAreaDecodeBytes = Base64.getDecoder().decode(recreationAreaImage);
						}
						String recreationAreafileType = MyConstants.detectFileType(recreationAreaDecodeBytes);
						if (recreationAreafileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile recreationArea = MyConstants.convertToMultipartFile(recreationAreaDecodeBytes,
								recreationAreafileType);
						upLoadFileOnServer("seventhForm-recreationArea", recreationArea, instanse.getNonLivingId());
					}

					String diningRecreationAreaImage = rfRequest.getDiningRecreationAreaFile();
					if (diningRecreationAreaImage != null) {
						byte[] diningRecreationAreaDecodeBytes = null;
						if (diningRecreationAreaImage != null) {
							diningRecreationAreaDecodeBytes = Base64.getDecoder().decode(diningRecreationAreaImage);
						}
						String diningRecreationAreafileType = MyConstants
								.detectFileType(diningRecreationAreaDecodeBytes);
						if (diningRecreationAreafileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile diningRecreationArea = MyConstants
								.convertToMultipartFile(diningRecreationAreaDecodeBytes, diningRecreationAreafileType);
						upLoadFileOnServer("seventhForm-diningRecreationArea", diningRecreationArea,
								instanse.getNonLivingId());
					}

				}

				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc("Details Saved Successfully.");

			} else {
				response.setResponseCode(MyConstant.appVersionCodeErr);
				response.setResponseDesc(MyConstant.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return response;

	}

	public Response<Map<String, Object>> insertRfIndoorGameDetails(SeventhRequestBean req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		try {
			if (appStatusFlag) {

				EighthEntity instance = EighthRepo.getEighthInstance(req.getFacilityId(), req.getTrainingCentre(),
						req.getSanctionOrder());
				if (instance != null) {
					EighthRepo.deleteEightInstance(req.getFacilityId(), req.getTrainingCentre(),
							req.getSanctionOrder());
				}

				for (int i = 0; i < req.getFinalArray().size(); i++) {

					EighthEntity obj = new EighthEntity();
					// FacilityID
					obj.setFacilityId(req.getFacilityId());
					obj.setTrainingCentre(req.getTrainingCentre());
					obj.setSanctionOrder(req.getSanctionOrder());
					obj.setSactionStatus(1);
					obj.setIndoreGameName(req.getFinalArray().get(i).getIndoreGameName());
					obj.setIndoreGameFile("_indoreGameFile");

					obj.setCreatedBy(loginVo.getLoginId());
					obj.setCreatedOn(new Date());
					obj.setOrgId(loginVo.getOrgId());
					obj.setHrId(loginVo.getHrId());
					obj.setEntityCode(loginVo.getEntityCode());
					// Save Data
					EighthEntity save = EighthRepo.save(obj);

					String indoorGameImage = req.getFinalArray().get(i).getIndoreGameFile();
					if (indoorGameImage != null) {
						byte[] indoorGameDecodeBytes = null;
						if (indoorGameImage != null) {
							indoorGameDecodeBytes = Base64.getDecoder().decode(indoorGameImage);
						}
						String indoorGamefileType = MyConstants.detectFileType(indoorGameDecodeBytes);
						if (indoorGamefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile indoorGame = MyConstants.convertToMultipartFile(indoorGameDecodeBytes,
								indoorGamefileType);

						upLoadFileOnServer("eighthForm-indoreGameFile", indoorGame, save.getIndoorId());
					}
				}

				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc("Details Saved Successfully.");

			} else {
				response.setResponseCode(MyConstant.appVersionCodeErr);
				response.setResponseDesc(MyConstant.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> insertResidentialFacilitiesAvailable(NinthFormRequestBean req,
			HttpServletRequest request, HttpServletResponse res) {

		Response<Map<String, Object>> response = new Response<>();
		LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		try {
			if (appStatusFlag) {

				NinthFormRequestEntity instance = NinthFormRepo.getNinthFormRequestInstance(req.getTrainingCentre(),
						req.getSanctionOrder(), req.getFacilityId());

				if (instance == null) {
					NinthFormRequestEntity hostelData = new NinthFormRequestEntity();

					hostelData.setFacilityId(req.getFacilityId());
					hostelData.setCreatedBy(loginVo.getLoginId());
					hostelData.setCreatedOn(new Date());
					hostelData.setOrgId(loginVo.getOrgId());
					hostelData.setHrId(loginVo.getHrId());
					hostelData.setEntityCode(loginVo.getEntityCode());
					hostelData.setTrainingCentre(req.getTrainingCentre());
					hostelData.setSactionStatus(1);
					hostelData.setSanctionOrder(req.getSanctionOrder());

					hostelData.setHostelsSeparated(req.getHostelsSeparated());
					hostelData.setWardenCaretakerFemale(req.getWardenCaretakerFemale());
					hostelData.setWardenCaretakerMale(req.getWardenCaretakerMale());
					hostelData.setSecurityGuards(req.getSecurityGuards());
					hostelData.setMaleDoctor(req.getMaleDoctor());
					hostelData.setFemaleDoctor(req.getFemaleDoctor());
					hostelData.setHostelsSeparatedFile("_hostelsSeparatedFile");
					hostelData.setWardenCaretakerMaleFile("_wardenCaretakerMaleFile");
					hostelData.setWardenCaretakerFemaleFile("_wardenCaretakerFemaleFile");
					hostelData.setSecurityGuardsFile("_securityGuardsFile");
					hostelData.setMaleDoctorFile("_maleDoctorFile");
					hostelData.setFemaleDoctorFile("_femaleDoctorFile");

					// Save Data
					NinthFormRequestEntity objEntity = (NinthFormRequestEntity) NinthFormRepo.save(hostelData);

					String hostelsSeparated = req.getHostelsSeparatedFile();
					if (hostelsSeparated != null) {
						byte[] hostelsSeparatedDecodeBytes = null;
						if (hostelsSeparated != null) {
							hostelsSeparatedDecodeBytes = Base64.getDecoder().decode(hostelsSeparated);
						}
						String hostelsSeparatedfileType = MyConstants.detectFileType(hostelsSeparatedDecodeBytes);
						if (hostelsSeparatedfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile hostelsSeparatedFile = MyConstants
								.convertToMultipartFile(hostelsSeparatedDecodeBytes, hostelsSeparatedfileType);
						upLoadFileOnServer("ninthForm-hostelsSeparatedFile", hostelsSeparatedFile,
								objEntity.getHostelId());
					}

					String wardenCaretakerFemale = req.getWardenCaretakerFemaleFile();
					if (wardenCaretakerFemale != null) {
						byte[] wardenCaretakerFemaleDecodeBytes = null;
						if (wardenCaretakerFemale != null) {
							wardenCaretakerFemaleDecodeBytes = Base64.getDecoder().decode(wardenCaretakerFemale);
						}
						String wardenCaretakerFemalefileType = MyConstants
								.detectFileType(wardenCaretakerFemaleDecodeBytes);
						if (wardenCaretakerFemalefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile wardenCaretakerFemaleFile = MyConstants.convertToMultipartFile(
								wardenCaretakerFemaleDecodeBytes, wardenCaretakerFemalefileType);
						upLoadFileOnServer("ninthForm-wardenCaretakerFemaleFile", wardenCaretakerFemaleFile,
								objEntity.getHostelId());
					}

					String wardenCaretakerMale = req.getWardenCaretakerMaleFile();
					if (wardenCaretakerMale != null) {
						byte[] wardenCaretakerMaleDecodeBytes = null;
						if (wardenCaretakerMale != null) {
							wardenCaretakerMaleDecodeBytes = Base64.getDecoder().decode(wardenCaretakerMale);
						}
						String wardenCaretakerMalefileType = MyConstants.detectFileType(wardenCaretakerMaleDecodeBytes);
						if (wardenCaretakerMalefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile wardenCaretakerMaleFile = MyConstants
								.convertToMultipartFile(wardenCaretakerMaleDecodeBytes, wardenCaretakerMalefileType);
						upLoadFileOnServer("ninthForm-wardenCaretakerMaleFile", wardenCaretakerMaleFile,
								objEntity.getHostelId());
					}

					String securityGuards = req.getSecurityGuardsFile();
					if (securityGuards != null) {
						byte[] securityGuardsDecodeBytes = null;
						if (securityGuards != null) {
							securityGuardsDecodeBytes = Base64.getDecoder().decode(securityGuards);
						}
						String securityGuardsfileType = MyConstants.detectFileType(securityGuardsDecodeBytes);
						if (securityGuardsfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile securityGuardsFile = MyConstants.convertToMultipartFile(securityGuardsDecodeBytes,
								securityGuardsfileType);
						upLoadFileOnServer("ninthForm-securityGuardsFile", securityGuardsFile, objEntity.getHostelId());
					}

					String maleDoctor = req.getMaleDoctorFile();
					if (maleDoctor != null) {
						byte[] maleDoctorDecodeBytes = null;
						if (maleDoctor != null) {
							maleDoctorDecodeBytes = Base64.getDecoder().decode(maleDoctor);
						}
						String maleDoctorfileType = MyConstants.detectFileType(maleDoctorDecodeBytes);
						if (maleDoctorfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile maleDoctorFile = MyConstants.convertToMultipartFile(maleDoctorDecodeBytes,
								maleDoctorfileType);
						upLoadFileOnServer("ninthForm-maleDoctorFile", maleDoctorFile, objEntity.getHostelId());
					}

					String femaleDoctor = req.getFemaleDoctorFile();
					if (femaleDoctor != null) {
						byte[] femaleDoctorDecodeBytes = null;
						if (femaleDoctor != null) {
							femaleDoctorDecodeBytes = Base64.getDecoder().decode(femaleDoctor);
						}
						String femaleDoctorfileType = MyConstants.detectFileType(femaleDoctorDecodeBytes);
						if (femaleDoctorfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile femaleDoctorFile = MyConstants.convertToMultipartFile(femaleDoctorDecodeBytes,
								femaleDoctorfileType);
						upLoadFileOnServer("ninthForm-femaleDoctorFile", femaleDoctorFile, objEntity.getHostelId());
					}
				} else {

					instance.setHostelsSeparated(req.getHostelsSeparated());
					instance.setWardenCaretakerFemale(req.getWardenCaretakerFemale());
					instance.setWardenCaretakerMale(req.getWardenCaretakerMale());
					instance.setSecurityGuards(req.getSecurityGuards());
					instance.setMaleDoctor(req.getMaleDoctor());
					instance.setFemaleDoctor(req.getFemaleDoctor());
					instance.setHostelsSeparatedFile("_hostelsSeparatedFile");
					instance.setWardenCaretakerMaleFile("_wardenCaretakerMaleFile");
					instance.setWardenCaretakerFemaleFile("_wardenCaretakerFemaleFile");
					instance.setSecurityGuardsFile("_securityGuardsFile");
					instance.setMaleDoctorFile("_maleDoctorFile");
					instance.setFemaleDoctorFile("_femaleDoctorFile");
					instance.setModifyBy(loginVo.getLoginId());
					instance.setModifyOn(new Date());

					NinthFormRepo.save(instance);

					String hostelsSeparated = req.getHostelsSeparatedFile();
					if (hostelsSeparated != null) {
						byte[] hostelsSeparatedDecodeBytes = null;
						if (hostelsSeparated != null) {
							hostelsSeparatedDecodeBytes = Base64.getDecoder().decode(hostelsSeparated);
						}
						String hostelsSeparatedfileType = MyConstants.detectFileType(hostelsSeparatedDecodeBytes);
						if (hostelsSeparatedfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile hostelsSeparatedFile = MyConstants
								.convertToMultipartFile(hostelsSeparatedDecodeBytes, hostelsSeparatedfileType);
						upLoadFileOnServer("ninthForm-hostelsSeparatedFile", hostelsSeparatedFile,
								instance.getHostelId());
					}

					String wardenCaretakerFemale = req.getWardenCaretakerFemaleFile();
					if (wardenCaretakerFemale != null) {
						byte[] wardenCaretakerFemaleDecodeBytes = null;
						if (wardenCaretakerFemale != null) {
							wardenCaretakerFemaleDecodeBytes = Base64.getDecoder().decode(wardenCaretakerFemale);
						}
						String wardenCaretakerFemalefileType = MyConstants
								.detectFileType(wardenCaretakerFemaleDecodeBytes);
						if (wardenCaretakerFemalefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile wardenCaretakerFemaleFile = MyConstants.convertToMultipartFile(
								wardenCaretakerFemaleDecodeBytes, wardenCaretakerFemalefileType);
						upLoadFileOnServer("ninthForm-wardenCaretakerFemaleFile", wardenCaretakerFemaleFile,
								instance.getHostelId());
					}

					String wardenCaretakerMale = req.getWardenCaretakerMaleFile();
					if (wardenCaretakerMale != null) {
						byte[] wardenCaretakerMaleDecodeBytes = null;
						if (wardenCaretakerMale != null) {
							wardenCaretakerMaleDecodeBytes = Base64.getDecoder().decode(wardenCaretakerMale);
						}
						String wardenCaretakerMalefileType = MyConstants.detectFileType(wardenCaretakerMaleDecodeBytes);
						if (wardenCaretakerMalefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile wardenCaretakerMaleFile = MyConstants
								.convertToMultipartFile(wardenCaretakerMaleDecodeBytes, wardenCaretakerMalefileType);
						upLoadFileOnServer("ninthForm-wardenCaretakerMaleFile", wardenCaretakerMaleFile,
								instance.getHostelId());
					}

					String securityGuards = req.getSecurityGuardsFile();
					if (securityGuards != null) {
						byte[] securityGuardsDecodeBytes = null;
						if (securityGuards != null) {
							securityGuardsDecodeBytes = Base64.getDecoder().decode(securityGuards);
						}
						String securityGuardsfileType = MyConstants.detectFileType(securityGuardsDecodeBytes);
						if (securityGuardsfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile securityGuardsFile = MyConstants.convertToMultipartFile(securityGuardsDecodeBytes,
								securityGuardsfileType);
						upLoadFileOnServer("ninthForm-securityGuardsFile", securityGuardsFile, instance.getHostelId());
					}

					String maleDoctor = req.getMaleDoctorFile();
					if (maleDoctor != null) {
						byte[] maleDoctorDecodeBytes = null;
						if (maleDoctor != null) {
							maleDoctorDecodeBytes = Base64.getDecoder().decode(maleDoctor);
						}
						String maleDoctorfileType = MyConstants.detectFileType(maleDoctorDecodeBytes);
						if (maleDoctorfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile maleDoctorFile = MyConstants.convertToMultipartFile(maleDoctorDecodeBytes,
								maleDoctorfileType);
						upLoadFileOnServer("ninthForm-maleDoctorFile", maleDoctorFile, instance.getHostelId());
					}

					String femaleDoctor = req.getFemaleDoctorFile();
					if (femaleDoctor != null) {
						byte[] femaleDoctorDecodeBytes = null;
						if (femaleDoctor != null) {
							femaleDoctorDecodeBytes = Base64.getDecoder().decode(femaleDoctor);
						}
						String femaleDoctorfileType = MyConstants.detectFileType(femaleDoctorDecodeBytes);
						if (femaleDoctorfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile femaleDoctorFile = MyConstants.convertToMultipartFile(femaleDoctorDecodeBytes,
								femaleDoctorfileType);
						upLoadFileOnServer("ninthForm-femaleDoctorFile", femaleDoctorFile, instance.getHostelId());
					}

				}

				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc("Details Saved Successfully.");

			} else {
				response.setResponseCode(MyConstant.appVersionCodeErr);
				response.setResponseDesc(MyConstant.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> insertRFSupportFacilitiesAvailable(TenthRequestBean req,
			HttpServletRequest request, HttpServletResponse res) {

		Response<Map<String, Object>> response = new Response<>();
		LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		try {
			if (appStatusFlag) {

				TenthRequestEntity instance = TenthRepo.getTenthRequestInstance(req.getTrainingCentre(),
						req.getSanctionOrder(), req.getFacilityId());

				if (instance == null) {

					TenthRequestEntity obj = new TenthRequestEntity();

					obj.setFacilityId(req.getFacilityId());
					obj.setCreatedBy(loginVo.getLoginId());
					obj.setCreatedOn(new Date());
					obj.setOrgId(loginVo.getOrgId());
					obj.setHrId(loginVo.getHrId());
					obj.setEntityCode(loginVo.getEntityCode());
					obj.setTrainingCentre(req.getTrainingCentre());
					obj.setSactionStatus(1);
					obj.setSanctionOrder(req.getSanctionOrder());
					obj.setSafeDrinking(req.getSafeDrinking());
					obj.setFirstAidKit(req.getFirstAidKit());
					obj.setFireFighting(req.getFireFighting());
					obj.setBiometricDevice(req.getBiometricDevice());
					obj.setGrievanceRegister(req.getGrievanceRegister());
					obj.setPowerBackup(req.getPowerBackup());
					obj.setPowerBackupFile("_powerBackupFile");
					obj.setSafeDrinkingFile("_safeDrinkingFile");
					obj.setFirstAidKitFile("_firstAidKitFile");
					obj.setFireFightingFile("_fireFightingFile");
					obj.setBiometricDeviceFile("_biometricDeviceFile");
					obj.setGrievanceRegisterFile("_grievanceRegisterFile");

					// Save Data
					TenthRequestEntity objEntity = (TenthRequestEntity) TenthRepo.save(obj);

					String powerBackup = req.getPowerBackupFile();
					if (powerBackup != null) {
						byte[] powerBackupDecodeBytes = null;
						if (powerBackup != null) {
							powerBackupDecodeBytes = Base64.getDecoder().decode(powerBackup);
						}
						String powerBackupfileType = MyConstants.detectFileType(powerBackupDecodeBytes);
						if (powerBackupfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile powerBackupFile = MyConstants.convertToMultipartFile(powerBackupDecodeBytes,
								powerBackupfileType);
						upLoadFileOnServer("tenthForm-powerBackupFile", powerBackupFile, objEntity.getSupportId());
					}

					String safeDrinking = req.getSafeDrinkingFile();
					if (safeDrinking != null) {
						byte[] safeDrinkingDecodeBytes = null;
						if (safeDrinking != null) {
							safeDrinkingDecodeBytes = Base64.getDecoder().decode(safeDrinking);
						}
						String safeDrinkingfileType = MyConstants.detectFileType(safeDrinkingDecodeBytes);
						if (safeDrinkingfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile safeDrinkingFile = MyConstants.convertToMultipartFile(safeDrinkingDecodeBytes,
								safeDrinkingfileType);
						upLoadFileOnServer("tenthForm-safeDrinkingFile", safeDrinkingFile, objEntity.getSupportId());
					}

					String firstAidKit = req.getFirstAidKitFile();
					if (firstAidKit != null) {
						byte[] firstAidKitDecodeBytes = null;
						if (firstAidKit != null) {
							firstAidKitDecodeBytes = Base64.getDecoder().decode(firstAidKit);
						}
						String firstAidKitfileType = MyConstants.detectFileType(firstAidKitDecodeBytes);
						if (firstAidKitfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile firstAidKitFile = MyConstants.convertToMultipartFile(firstAidKitDecodeBytes,
								firstAidKitfileType);
						upLoadFileOnServer("tenthForm-firstAidKitFile", firstAidKitFile, objEntity.getSupportId());
					}

					String fireFighting = req.getFireFightingFile();
					if (fireFighting != null) {
						byte[] fireFightingDecodeBytes = null;
						if (fireFighting != null) {
							fireFightingDecodeBytes = Base64.getDecoder().decode(fireFighting);
						}
						String fireFightingfileType = MyConstants.detectFileType(fireFightingDecodeBytes);
						if (fireFightingfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile fireFightingFile = MyConstants.convertToMultipartFile(fireFightingDecodeBytes,
								fireFightingfileType);
						upLoadFileOnServer("tenthForm-fireFightingFile", fireFightingFile, objEntity.getSupportId());
					}

					String biometricDevice = req.getBiometricDeviceFile();
					if (biometricDevice != null) {
						byte[] biometricDeviceDecodeBytes = null;
						if (biometricDevice != null) {
							biometricDeviceDecodeBytes = Base64.getDecoder().decode(biometricDevice);
						}
						String biometricDevicefileType = MyConstants.detectFileType(biometricDeviceDecodeBytes);
						if (biometricDevicefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile biometricDeviceFile = MyConstants
								.convertToMultipartFile(biometricDeviceDecodeBytes, biometricDevicefileType);
						upLoadFileOnServer("tenthForm-biometricDeviceFile", biometricDeviceFile,
								objEntity.getSupportId());
					}

					String grievanceRegister = req.getGrievanceRegisterFile();
					if (grievanceRegister != null) {
						byte[] grievanceRegisterDecodeBytes = null;
						if (grievanceRegister != null) {
							grievanceRegisterDecodeBytes = Base64.getDecoder().decode(grievanceRegister);
						}
						String grievanceRegisterfileType = MyConstants.detectFileType(grievanceRegisterDecodeBytes);
						if (grievanceRegisterfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile grievanceRegisterFile = MyConstants
								.convertToMultipartFile(grievanceRegisterDecodeBytes, grievanceRegisterfileType);
						upLoadFileOnServer("tenthForm-grievanceRegisterFile", grievanceRegisterFile,
								objEntity.getSupportId());
					}
				} else {
					instance.setSafeDrinking(req.getSafeDrinking());
					instance.setFirstAidKit(req.getFirstAidKit());
					instance.setFireFighting(req.getFireFighting());
					instance.setBiometricDevice(req.getBiometricDevice());
					instance.setGrievanceRegister(req.getGrievanceRegister());
					instance.setPowerBackup(req.getPowerBackup());
					instance.setPowerBackupFile("_powerBackupFile");
					instance.setSafeDrinkingFile("_safeDrinkingFile");
					instance.setFirstAidKitFile("_firstAidKitFile");
					instance.setFireFightingFile("_fireFightingFile");
					instance.setBiometricDeviceFile("_biometricDeviceFile");
					instance.setGrievanceRegisterFile("_grievanceRegisterFile");
					instance.setModifyBy(loginVo.getLoginId());
					instance.setModifyOn(new Date());

					// Save Data
					TenthRepo.save(instance);

					String powerBackup = req.getPowerBackupFile();
					if (powerBackup != null) {
						byte[] powerBackupDecodeBytes = null;
						if (powerBackup != null) {
							powerBackupDecodeBytes = Base64.getDecoder().decode(powerBackup);
						}
						String powerBackupfileType = MyConstants.detectFileType(powerBackupDecodeBytes);
						if (powerBackupfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile powerBackupFile = MyConstants.convertToMultipartFile(powerBackupDecodeBytes,
								powerBackupfileType);
						upLoadFileOnServer("tenthForm-powerBackupFile", powerBackupFile, instance.getSupportId());
					}

					String safeDrinking = req.getSafeDrinkingFile();
					if (safeDrinking != null) {
						byte[] safeDrinkingDecodeBytes = null;
						if (safeDrinking != null) {
							safeDrinkingDecodeBytes = Base64.getDecoder().decode(safeDrinking);
						}
						String safeDrinkingfileType = MyConstants.detectFileType(safeDrinkingDecodeBytes);
						if (safeDrinkingfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile safeDrinkingFile = MyConstants.convertToMultipartFile(safeDrinkingDecodeBytes,
								safeDrinkingfileType);
						upLoadFileOnServer("tenthForm-safeDrinkingFile", safeDrinkingFile, instance.getSupportId());
					}

					String firstAidKit = req.getFirstAidKitFile();
					if (firstAidKit != null) {
						byte[] firstAidKitDecodeBytes = null;
						if (firstAidKit != null) {
							firstAidKitDecodeBytes = Base64.getDecoder().decode(firstAidKit);
						}
						String firstAidKitfileType = MyConstants.detectFileType(firstAidKitDecodeBytes);
						if (firstAidKitfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile firstAidKitFile = MyConstants.convertToMultipartFile(firstAidKitDecodeBytes,
								firstAidKitfileType);
						upLoadFileOnServer("tenthForm-firstAidKitFile", firstAidKitFile, instance.getSupportId());
					}

					String fireFighting = req.getFireFightingFile();
					if (fireFighting != null) {
						byte[] fireFightingDecodeBytes = null;
						if (fireFighting != null) {
							fireFightingDecodeBytes = Base64.getDecoder().decode(fireFighting);
						}
						String fireFightingfileType = MyConstants.detectFileType(fireFightingDecodeBytes);
						if (fireFightingfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile fireFightingFile = MyConstants.convertToMultipartFile(fireFightingDecodeBytes,
								fireFightingfileType);
						upLoadFileOnServer("tenthForm-fireFightingFile", fireFightingFile, instance.getSupportId());
					}

					String biometricDevice = req.getBiometricDeviceFile();
					if (biometricDevice != null) {
						byte[] biometricDeviceDecodeBytes = null;
						if (biometricDevice != null) {
							biometricDeviceDecodeBytes = Base64.getDecoder().decode(biometricDevice);
						}
						String biometricDevicefileType = MyConstants.detectFileType(biometricDeviceDecodeBytes);
						if (biometricDevicefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile biometricDeviceFile = MyConstants
								.convertToMultipartFile(biometricDeviceDecodeBytes, biometricDevicefileType);
						upLoadFileOnServer("tenthForm-biometricDeviceFile", biometricDeviceFile,
								instance.getSupportId());
					}

					String grievanceRegister = req.getGrievanceRegisterFile();
					if (grievanceRegister != null) {
						byte[] grievanceRegisterDecodeBytes = null;
						if (grievanceRegister != null) {
							grievanceRegisterDecodeBytes = Base64.getDecoder().decode(grievanceRegister);
						}
						String grievanceRegisterfileType = MyConstants.detectFileType(grievanceRegisterDecodeBytes);
						if (grievanceRegisterfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile grievanceRegisterFile = MyConstants
								.convertToMultipartFile(grievanceRegisterDecodeBytes, grievanceRegisterfileType);
						upLoadFileOnServer("tenthForm-grievanceRegisterFile", grievanceRegisterFile,
								instance.getSupportId());
					}

				}

				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc("Details Saved Successfully.");

			} else {
				response.setResponseCode(MyConstant.appVersionCodeErr);
				response.setResponseDesc(MyConstant.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public Response<Map<String, Object>> insertRFFinalSubmission(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		List<Object[]> sectionList = null;
		int trainingCenterId = Integer.parseInt(req.getTcId());
		String residentialType = repo.getResidentialType(trainingCenterId, req.getSanctionOrder(), req.getFacilityId());
		if(residentialType.equals(null)) {
			response.setResponseCode(MyConstants.dataCodeErr);
			response.setResponseDesc(MyConstants.dataNameErr);
			return response;
		}
		try {
			if (appStatusFlag) {
				sectionList = repo.getRfSectionCompletionList(trainingCenterId, req.getSanctionOrder(),
						req.getFacilityId());

				if (sectionList != null && sectionList.size() != 0) {
					for (int i = 0; i < sectionList.size(); i++) {
						Long basicInfo = Long.parseLong(sectionList.get(i)[0].toString());

						Long infraCompliance = Long.parseLong(sectionList.get(i)[1].toString());
						Long livingArea = Long.parseLong(sectionList.get(i)[2].toString());
						Long toilet = Long.parseLong(sectionList.get(i)[3].toString());
						Long nonLivingArea = Long.parseLong(sectionList.get(i)[4].toString());
						Long indoorGame = Long.parseLong(sectionList.get(i)[5].toString());
						Long rfavailable = Long.parseLong(sectionList.get(i)[6].toString());
						Long sfAvailable = Long.parseLong(sectionList.get(i)[7].toString());
						Long toiletAdditional = Long.parseLong(sectionList.get(i)[8].toString());

						if (basicInfo == 0 || infraCompliance == 0 || livingArea == 0 || toilet == 0
								|| nonLivingArea == 0 || indoorGame == 0 || rfavailable == 0 || sfAvailable == 0
								|| toiletAdditional == 0) {

							response.setResponseCode(MyConstants.dataCodeErr);
							response.setResponseDesc("Please complete all section first.");
						} else {

							int finalCapacity = 0;
							if (residentialType.equals("Male")) {
								finalCapacity = repo.getRfMaleFinalCapacity(req.getSanctionOrder(), req.getFacilityId());
							} else {
								finalCapacity = repo.getRfFemaleFinalCapacity(req.getSanctionOrder(), req.getFacilityId());
							}

							repo.updateFinalCapacity(trainingCenterId, req.getSanctionOrder(), req.getFacilityId(),
									finalCapacity);

							repo.updateResidentialFacilitiesSubmissionStatus(trainingCenterId, req.getSanctionOrder(),
									req.getFacilityId());

							response.setResponseCode(HttpStatus.OK.value());
							response.setResponseDesc(HttpStatus.OK.name());
						}
					}
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstant.appVersionCodeErr);
				response.setResponseDesc(MyConstant.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return response;

	}

	public Response<Map<String, Object>> insertRFQteamVerification(ResidentialQteamVerificationBean req,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		int trainingCenterId = req.getTrainingCentre();
		try {
			if (appStatusFlag) {

				if (trainingCenterId != 0) {
					ResidentialQteamVerificationEntity instance = qteamRepo
							.getResidentialQteamVerificationEntityInstance(trainingCenterId, req.getSanctionOrder());
					if (instance == null) {
						ResidentialQteamVerificationEntity obj = new ResidentialQteamVerificationEntity();

						obj.setTrainingCentre(trainingCenterId);
						obj.setSanctionOrder(req.getSanctionOrder());
						obj.setImeiNo(req.getImeiNo());
						obj.setOrgId(logvo.getOrgId());
						obj.setHrId(logvo.getHrId());
						obj.setEntityCode(logvo.getEntityCode());
						obj.setCreatedBy(logvo.getLoginId());
						obj.setCreatedOn(new Date());
						obj.setBasicInfoStatus(req.getBasicInfoStatus().trim());
						obj.setBasicInfoRemark(req.getBasicInfoRemark());
						obj.setInfraComplianceStatus(req.getInfraComplianceStatus().trim());
						obj.setInfraComplianceRemark(req.getInfraComplianceRemark());
						obj.setLivingAreaInfoStatus(req.getLivingAreaInfoStatus().trim());
						obj.setLivingAreaInfoRemark(req.getLivingAreaInfoRemark());
						obj.setToiletStatus(req.getToiletStatus().trim());
						obj.setToiletRemark(req.getToiletRemark());
						obj.setAddToiletStatus(req.getAddToiletStatus());
						obj.setAddToiletRemark(req.getAddToiletRemark());
						obj.setNonLivingAreaStatus(req.getNonLivingAreaStatus().trim());
						obj.setNonLivingAreaRemark(req.getNonLivingAreaRemark());
						obj.setIndoorGameStatus(req.getIndoorGameStatus().trim());
						obj.setIndoorGameRemark(req.getIndoorGameRemark());
						obj.setRfAvailableStatus(req.getRfAvailableStatus().trim());
						obj.setRfAvailableRemark(req.getRfAvailableRemark());
						obj.setSupportFacilityAvailableStatus(req.getSupportFacilityAvailableStatus().trim());
						obj.setSupportFacilityAvailableRemark(req.getSupportFacilityAvailableRemark());
						obj.setLatitude(req.getLatitude());
						obj.setLongitude(req.getLongitude());
						qteamRepo.save(obj);

						if (req.getBasicInfoStatus().trim().equals("M")
								|| req.getInfraComplianceStatus().trim().equals("M")
								|| req.getLivingAreaInfoStatus().trim().equals("M")
								|| req.getToiletStatus().trim().equals("M")
								|| req.getNonLivingAreaStatus().trim().equals("M")
								|| req.getIndoorGameStatus().trim().equals("M")
								|| req.getRfAvailableStatus().trim().equals("M")
								|| req.getSupportFacilityAvailableStatus().trim().equals("M")) {

							repo.updateResidentialFacilitiesModifyStatus(trainingCenterId, req.getSanctionOrder(),
									req.getFacilityId());

						} else {
							repo.updateResidentialFacilitiesQteamSubmissionStatus(trainingCenterId,
									req.getSanctionOrder(), req.getFacilityId());
						}

					} else {
						instance.setBasicInfoStatus(req.getBasicInfoStatus().trim());
						instance.setBasicInfoRemark(req.getBasicInfoRemark());
						instance.setInfraComplianceStatus(req.getInfraComplianceStatus().trim());
						instance.setInfraComplianceRemark(req.getInfraComplianceRemark());
						instance.setLivingAreaInfoStatus(req.getLivingAreaInfoStatus().trim());
						instance.setLivingAreaInfoRemark(req.getLivingAreaInfoRemark());
						instance.setToiletStatus(req.getToiletStatus().trim());
						instance.setToiletRemark(req.getToiletRemark());
						instance.setAddToiletStatus(req.getAddToiletStatus());
						instance.setAddToiletRemark(req.getAddToiletRemark());
						instance.setNonLivingAreaStatus(req.getNonLivingAreaStatus().trim());
						instance.setNonLivingAreaRemark(req.getNonLivingAreaRemark());
						instance.setIndoorGameStatus(req.getIndoorGameStatus().trim());
						instance.setIndoorGameRemark(req.getIndoorGameRemark());
						instance.setRfAvailableStatus(req.getRfAvailableStatus().trim());
						instance.setRfAvailableRemark(req.getRfAvailableRemark());
						instance.setSupportFacilityAvailableStatus(req.getSupportFacilityAvailableStatus().trim());
						instance.setSupportFacilityAvailableRemark(req.getSupportFacilityAvailableRemark());
						instance.setLatitude(req.getLatitude());
						instance.setLongitude(req.getLongitude());
						qteamRepo.save(instance);

						if (req.getBasicInfoStatus().trim().equals("M")
								|| req.getInfraComplianceStatus().trim().equals("M")
								|| req.getLivingAreaInfoStatus().trim().equals("M")
								|| req.getToiletStatus().trim().equals("M")
								|| req.getNonLivingAreaStatus().trim().equals("M")
								|| req.getIndoorGameStatus().trim().equals("M")
								|| req.getRfAvailableStatus().trim().equals("M")
								|| req.getSupportFacilityAvailableStatus().trim().equals("M")) {

							repo.updateResidentialFacilitiesModifyStatus(trainingCenterId, req.getSanctionOrder(),
									req.getFacilityId());

						} else {
							repo.updateResidentialFacilitiesQteamSubmissionStatus(trainingCenterId,
									req.getSanctionOrder(), req.getFacilityId());
						}

					}

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc("Details Saved Successfully.");

				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc("Training Center Id Not Found.");
				}

			} else {
				response.setResponseCode(MyConstant.appVersionCodeErr);
				response.setResponseDesc(MyConstant.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return response;

	}

	public Response<Map<String, Object>> insertRFSrlmVerification(ResidentialQteamVerificationBean req,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		int trainingCenterId = req.getTrainingCentre();
		try {
			if (appStatusFlag) {

				if (trainingCenterId != 0) {
					ResidentialSrlmVerificationEntity instance = srlmRepo
							.getResidentialSrlmVerificationEntityInstance(trainingCenterId, req.getSanctionOrder());
					if (instance == null) {
						ResidentialSrlmVerificationEntity obj = new ResidentialSrlmVerificationEntity();

						obj.setTrainingCentre(trainingCenterId);
						obj.setSanctionOrder(req.getSanctionOrder());
						obj.setImeiNo(req.getImeiNo());
						obj.setOrgId(logvo.getOrgId());
						obj.setHrId(logvo.getHrId());
						obj.setEntityCode(logvo.getEntityCode());
						obj.setCreatedBy(logvo.getLoginId());
						obj.setCreatedOn(new Date());
						obj.setBasicInfoStatus(req.getBasicInfoStatus().trim());
						obj.setBasicInfoRemark(req.getBasicInfoRemark());
						obj.setInfraComplianceStatus(req.getInfraComplianceStatus().trim());
						obj.setInfraComplianceRemark(req.getInfraComplianceRemark());
						obj.setLivingAreaInfoStatus(req.getLivingAreaInfoStatus().trim());
						obj.setLivingAreaInfoRemark(req.getLivingAreaInfoRemark());
						obj.setToiletStatus(req.getToiletStatus().trim());
						obj.setToiletRemark(req.getToiletRemark());
						obj.setAddToiletStatus(req.getAddToiletStatus());
						obj.setAddToiletRemark(req.getAddToiletRemark());
						obj.setNonLivingAreaStatus(req.getNonLivingAreaStatus().trim());
						obj.setNonLivingAreaRemark(req.getNonLivingAreaRemark());
						obj.setIndoorGameStatus(req.getIndoorGameStatus().trim());
						obj.setIndoorGameRemark(req.getIndoorGameRemark());
						obj.setRfAvailableStatus(req.getRfAvailableStatus().trim());
						obj.setRfAvailableRemark(req.getRfAvailableRemark());
						obj.setSupportFacilityAvailableStatus(req.getSupportFacilityAvailableStatus().trim());
						obj.setSupportFacilityAvailableRemark(req.getSupportFacilityAvailableRemark());
						obj.setLatitude(req.getLatitude());
						obj.setLongitude(req.getLongitude());
						srlmRepo.save(obj);

						if (req.getBasicInfoStatus().trim().equals("M")
								|| req.getInfraComplianceStatus().trim().equals("M")
								|| req.getLivingAreaInfoStatus().trim().equals("M")
								|| req.getToiletStatus().trim().equals("M")
								|| req.getNonLivingAreaStatus().trim().equals("M")
								|| req.getIndoorGameStatus().trim().equals("M")
								|| req.getRfAvailableStatus().trim().equals("M")
								|| req.getSupportFacilityAvailableStatus().trim().equals("M")) {

							repo.updateResidentialFacilitiesSrlmModifyStatus(trainingCenterId, req.getSanctionOrder(),
									req.getFacilityId());

						} else {
							repo.updateResidentialFacilitiesSrlmSubmissionStatus(trainingCenterId,
									req.getSanctionOrder(), req.getFacilityId());
						}

					} else {
						instance.setBasicInfoStatus(req.getBasicInfoStatus().trim());
						instance.setBasicInfoRemark(req.getBasicInfoRemark());
						instance.setInfraComplianceStatus(req.getInfraComplianceStatus().trim());
						instance.setInfraComplianceRemark(req.getInfraComplianceRemark());
						instance.setLivingAreaInfoStatus(req.getLivingAreaInfoStatus().trim());
						instance.setLivingAreaInfoRemark(req.getLivingAreaInfoRemark());
						instance.setToiletStatus(req.getToiletStatus().trim());
						instance.setToiletRemark(req.getToiletRemark());
						instance.setAddToiletStatus(req.getAddToiletStatus());
						instance.setAddToiletRemark(req.getAddToiletRemark());
						instance.setNonLivingAreaStatus(req.getNonLivingAreaStatus().trim());
						instance.setNonLivingAreaRemark(req.getNonLivingAreaRemark());
						instance.setIndoorGameStatus(req.getIndoorGameStatus().trim());
						instance.setIndoorGameRemark(req.getIndoorGameRemark());
						instance.setRfAvailableStatus(req.getRfAvailableStatus().trim());
						instance.setRfAvailableRemark(req.getRfAvailableRemark());
						instance.setSupportFacilityAvailableStatus(req.getSupportFacilityAvailableStatus().trim());
						instance.setSupportFacilityAvailableRemark(req.getSupportFacilityAvailableRemark());
						instance.setLatitude(req.getLatitude());
						instance.setLongitude(req.getLongitude());
						srlmRepo.save(instance);

						if (req.getBasicInfoStatus().trim().equals("M")
								|| req.getInfraComplianceStatus().trim().equals("M")
								|| req.getLivingAreaInfoStatus().trim().equals("M")
								|| req.getToiletStatus().trim().equals("M")
								|| req.getNonLivingAreaStatus().trim().equals("M")
								|| req.getIndoorGameStatus().trim().equals("M")
								|| req.getRfAvailableStatus().trim().equals("M")
								|| req.getSupportFacilityAvailableStatus().trim().equals("M")) {

							repo.updateResidentialFacilitiesSrlmModifyStatus(trainingCenterId, req.getSanctionOrder(),
									req.getFacilityId());

						} else {
							repo.updateResidentialFacilitiesSrlmSubmissionStatus(trainingCenterId,
									req.getSanctionOrder(), req.getFacilityId());
						}

					}

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc("Details Saved Successfully.");

				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc("Training Center Id Not Found.");
				}

			} else {
				response.setResponseCode(MyConstant.appVersionCodeErr);
				response.setResponseDesc(MyConstant.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return response;

	}

	public Response<Map<String, Object>> saveInitialResidentialFacility(FirstFacilityRequestBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean appStatusFlag = logrepo.appVersionStatus(rfRequest.getAppVersion());
		try {
			if (appStatusFlag) {

				FirstFacilityRequestEntity obj = new FirstFacilityRequestEntity();

				obj.setSactionStatus(0);
				obj.setSanctionOrder(rfRequest.getSanctionOrder());
				obj.setTrainingCentre(rfRequest.getTrainingCentre());
				obj.setOrgId(loginVo.getOrgId());
				obj.setHrId(loginVo.getHrId());
				obj.setEntityCode(loginVo.getEntityCode());
				obj.setCreatedBy(loginVo.getLoginId());
				obj.setCreatedOn(new Date());
				FirstFacilityRequestEntity objEntity = (FirstFacilityRequestEntity) FirstStepRepo.save(obj);
				long rfId = objEntity.getResFacilityId();
				int facilityId = (int) rfId;
				response.setFacilityId(facilityId);
				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc("Details Saved Successfully.");

			} else {
				response.setResponseCode(MyConstant.appVersionCodeErr);
				response.setResponseDesc(MyConstant.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return response;
	}

	public Response<Map<String, Object>> insertRfToiletWashRoomDetail(ResidentialFacilityToiletWashroomBean rfRequest,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo loginVo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean appStatusFlag = logrepo.appVersionStatus(rfRequest.getAppVersion());
		String urinalImage = rfRequest.getUrinalFile();
		String wahbasinImage = rfRequest.getWashbasinFile();
		String overheadTankImage = rfRequest.getOverheadTankFile();

		try {
			if (appStatusFlag) {

				ResidentialFacilityToiletWashroomEntity instance = toiletsDetailsRepo
						.getResidentialFacilityToiletWashroomInstance(rfRequest.getFacilityId(),
								rfRequest.getTrainingCentre(), rfRequest.getSanctionOrder());

				if (instance == null) {

					ResidentialFacilityToiletWashroomEntity obj = new ResidentialFacilityToiletWashroomEntity();
					obj.setSactionStatus(1);
					obj.setFacilityId(rfRequest.getFacilityId());
					obj.setTrainingCentre(rfRequest.getTrainingCentre());
					obj.setSanctionOrder(rfRequest.getSanctionOrder());
					obj.setCreatedBy(loginVo.getLoginId());
					obj.setCreatedOn(new Date());
					obj.setOrgId(loginVo.getOrgId());
					obj.setHrId(loginVo.getHrId());
					obj.setEntityCode(loginVo.getEntityCode());
					obj.setUrinal(rfRequest.getUrinal());
					obj.setWashbasin(rfRequest.getWashbasin());
					obj.setOverheadTank(rfRequest.getOverheadTank());
					if (urinalImage != null) {
						obj.setUrinalFile("_urinal");
					}
					if (wahbasinImage != null) {
						obj.setWashbasinFile("_washbasin");
					}
					if (overheadTankImage != null) {
						obj.setOverheadTankFile("_overheadTank");
					}

					ResidentialFacilityToiletWashroomEntity objEntity = (ResidentialFacilityToiletWashroomEntity) toiletsDetailsRepo
							.save(obj);

					if (urinalImage != null) {
						byte[] urinalDecodeBytes = null;
						if (urinalImage != null) {
							urinalDecodeBytes = Base64.getDecoder().decode(urinalImage);
						}
						String urinalfileType = MyConstants.detectFileType(urinalDecodeBytes);
						if (urinalfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile urinal = MyConstants.convertToMultipartFile(urinalDecodeBytes, urinalfileType);
						upLoadFileOnServer("fifthForm-urinal", urinal, objEntity.getRfToiletId());
					}

					if (wahbasinImage != null) {
						byte[] wahbasinDecodeBytes = null;
						if (wahbasinImage != null) {
							wahbasinDecodeBytes = Base64.getDecoder().decode(wahbasinImage);
						}
						String wahbasinfileType = MyConstants.detectFileType(wahbasinDecodeBytes);
						if (wahbasinfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile wahbasin = MyConstants.convertToMultipartFile(wahbasinDecodeBytes,
								wahbasinfileType);
						upLoadFileOnServer("fifthForm-washbasin", wahbasin, objEntity.getRfToiletId());
					}

					if (overheadTankImage != null) {
						byte[] overheadTankDecodeBytes = null;
						if (overheadTankImage != null) {
							overheadTankDecodeBytes = Base64.getDecoder().decode(overheadTankImage);
						}
						String overheadTankfileType = MyConstants.detectFileType(overheadTankDecodeBytes);
						if (overheadTankfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile overheadTank = MyConstants.convertToMultipartFile(overheadTankDecodeBytes,
								overheadTankfileType);
						upLoadFileOnServer("fifthForm-overheadTank", overheadTank, objEntity.getRfToiletId());
					}
				} else {
					instance.setModifyBy(loginVo.getLoginId());
					instance.setModifyOn(new Date());
					instance.setUrinal(rfRequest.getUrinal());
					instance.setWashbasin(rfRequest.getWashbasin());
					instance.setOverheadTank(rfRequest.getOverheadTank());
					if (urinalImage != null) {
						instance.setUrinalFile("_urinal");
					}
					if (wahbasinImage != null) {
						instance.setWashbasinFile("_washbasin");
					}
					if (overheadTankImage != null) {
						instance.setOverheadTankFile("_overheadTank");
					}
					toiletsDetailsRepo.save(instance);

					if (urinalImage != null) {
						byte[] urinalDecodeBytes = null;
						if (urinalImage != null) {
							urinalDecodeBytes = Base64.getDecoder().decode(urinalImage);
						}
						String urinalfileType = MyConstants.detectFileType(urinalDecodeBytes);
						if (urinalfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile urinal = MyConstants.convertToMultipartFile(urinalDecodeBytes, urinalfileType);
						upLoadFileOnServer("fifthForm-urinal", urinal, instance.getRfToiletId());
					}

					if (wahbasinImage != null) {
						byte[] wahbasinDecodeBytes = null;
						if (wahbasinImage != null) {
							wahbasinDecodeBytes = Base64.getDecoder().decode(wahbasinImage);
						}
						String wahbasinfileType = MyConstants.detectFileType(wahbasinDecodeBytes);
						if (wahbasinfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile wahbasin = MyConstants.convertToMultipartFile(wahbasinDecodeBytes,
								wahbasinfileType);
						upLoadFileOnServer("fifthForm-washbasin", wahbasin, instance.getRfToiletId());
					}

					if (overheadTankImage != null) {
						byte[] overheadTankDecodeBytes = null;
						if (overheadTankImage != null) {
							overheadTankDecodeBytes = Base64.getDecoder().decode(overheadTankImage);
						}
						String overheadTankfileType = MyConstants.detectFileType(overheadTankDecodeBytes);
						if (overheadTankfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile overheadTank = MyConstants.convertToMultipartFile(overheadTankDecodeBytes,
								overheadTankfileType);
						upLoadFileOnServer("fifthForm-overheadTank", overheadTank, instance.getRfToiletId());
					}
				}

				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc("Details Saved Successfully.");

			} else {
				response.setResponseCode(MyConstant.appVersionCodeErr);
				response.setResponseDesc(MyConstant.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return response;

	}

}
