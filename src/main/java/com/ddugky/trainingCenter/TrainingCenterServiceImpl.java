package com.ddugky.trainingCenter;

import java.io.File;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import com.ddugky.SecurtiyConfig.JwtHelper.HandledException;
import com.ddugky.SecurtiyConfig.JwtHelper.LoginVo;
import com.ddugky.helper.MyConstant;
import com.ddugky.helper.MyConstants;
import com.ddugky.helper.Request;
import com.ddugky.helper.Response;
import com.ddugky.login.LoginRepository;
import com.ddugky.trainingCenter.entity.TcAvailabilitySupportInfrasructure;
import com.ddugky.trainingCenter.entity.TcAvailabilitySupportInfrasructureRespository;
import com.ddugky.trainingCenter.entity.TrainingCenterAcademicAreaDetails;
import com.ddugky.trainingCenter.entity.TrainingCenterAcademicAreaDetailsRepository;
import com.ddugky.trainingCenter.entity.TrainingCenterBasicInformation;
import com.ddugky.trainingCenter.entity.TrainingCenterBasicInformationRepository;
import com.ddugky.trainingCenter.entity.TrainingCenterBean;
import com.ddugky.trainingCenter.entity.TrainingCenterCCTVComplianceEntity;
import com.ddugky.trainingCenter.entity.TrainingCenterCCTVComplianceRepository;
import com.ddugky.trainingCenter.entity.TrainingCenterCommonEquipment;
import com.ddugky.trainingCenter.entity.TrainingCenterCommonEquipmentRepository;
import com.ddugky.trainingCenter.entity.TrainingCenterDescriptionOtherAreas;
import com.ddugky.trainingCenter.entity.TrainingCenterDescriptionOtherAreasRepository;
import com.ddugky.trainingCenter.entity.TrainingCenterElectricWiringDetails;
import com.ddugky.trainingCenter.entity.TrainingCenterElectricWiringDetailsRepository;
import com.ddugky.trainingCenter.entity.TrainingCenterGeneralDetails;
import com.ddugky.trainingCenter.entity.TrainingCenterGeneralDetailsRepository;
import com.ddugky.trainingCenter.entity.TrainingCenterInfraRepository;
import com.ddugky.trainingCenter.entity.TrainingCenterQteamVerification;
import com.ddugky.trainingCenter.entity.TrainingCenterQteamVerificationRepository;
import com.ddugky.trainingCenter.entity.TrainingCenterRepository;
import com.ddugky.trainingCenter.entity.TrainingCenterSRLMVerification;
import com.ddugky.trainingCenter.entity.TrainingCenterSRLMVerificationRepository;
import com.ddugky.trainingCenter.entity.TrainingCenterSignagesAndInfoBoards;
import com.ddugky.trainingCenter.entity.TrainingCenterSignagesAndInfoBoardsRepository;
import com.ddugky.trainingCenter.entity.TrainingCenterToiletsWashBasin;
import com.ddugky.trainingCenter.entity.TrainingCenterToiletsWashBasinRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class TrainingCenterServiceImpl implements TrainingCenterService {
	@Autowired
	TrainingCenterRepository repo;

	@Autowired
	TrainingCenterInfraRepository tcInfraRepo;

	@Autowired
	TrainingCenterElectricWiringDetailsRepository tcEcwRepo;

	@Autowired
	TrainingCenterGeneralDetailsRepository tcGendetailsRepo;

	@Autowired
	TrainingCenterSignagesAndInfoBoardsRepository tcSignInfoRepo;

	@Autowired
	TrainingCenterCommonEquipmentRepository tcCmnEqpRepo;

	@Autowired
	TrainingCenterBasicInformationRepository tcBscInfoRepo;

	@Autowired
	TcAvailabilitySupportInfrasructureRespository tcSuppInfraRepo;

	@Autowired
	TrainingCenterDescriptionOtherAreasRepository tcDescOtherAreasRepo;

	@Autowired
	TrainingCenterToiletsWashBasinRepository tcToiletsWashbasinsRepo;

	@Autowired
	TrainingCenterAcademicAreaDetailsRepository tcAcademindetailsRepo;

	@Autowired
	TrainingCenterQteamVerificationRepository qteamVerifRepo;

	@Autowired
	TrainingCenterSRLMVerificationRepository srlmRepo;

	@Autowired
	LoginRepository logrepo;

	@Autowired
	private RestTemplate restTemplate;

	@Autowired
	TrainingCenterCCTVComplianceRepository tccctvcompliancerepo;

	@Value("${LIVE_SERVER_PATH}")
	private String LIVE_SERVER_PATH;

	public Response<Map<String, Object>> getTrainingCenter(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String appVersion = req.getAppVersion();
		String loginId = req.getLoginId();
		List<Object[]> trainingCenterList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				trainingCenterList = repo.getTrainingCenters(logvo.getOrgId(), loginId);
				if (trainingCenterList != null && trainingCenterList.size() != 0) {
					wrappedList = trainingCenterList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();

						String tcinfoRemark = (p[6] != null) ? (String) p[6] : "";
						String tcinfraRemark = (p[7] != null) ? (String) p[7] : "";
						String tcAcademicRemark = (p[8] != null) ? (String) p[8] : "";
						String tcToiletRemark = (p[9] != null) ? (String) p[9] : "";
						String tcDescOtherAreaRemark = (p[10] != null) ? (String) p[10] : "";
						String tcLearningMaterialRemark = (p[11] != null) ? (String) p[11] : "";
						String tcGdRemark = (p[12] != null) ? (String) p[12] : "";
						String tcEcWiringRemark = (p[13] != null) ? (String) p[13] : "";
						String tcSignageInfoRemark = (p[14] != null) ? (String) p[14] : "";
						String tcIpEnableRemark = (p[15] != null) ? (String) p[15] : "";
						String tcCommonEquipmentRemark = (p[16] != null) ? (String) p[16] : "";
						String tcSupportInfraRemark = (p[17] != null) ? (String) p[17] : "";
						String tcStandardFormRemark = (p[18] != null) ? (String) p[18] : "";
						String remarks = tcinfoRemark + "\n " + tcinfraRemark + "\n " + tcAcademicRemark + "\n "
								+ tcToiletRemark + "\n " + tcDescOtherAreaRemark + "\n " + tcLearningMaterialRemark
								+ "\n " + tcGdRemark + "\n " + tcEcWiringRemark + "\n " + tcSignageInfoRemark + "\n "
								+ tcIpEnableRemark + "\n " + tcCommonEquipmentRemark + "\n " + tcSupportInfraRemark
								+ "\n " + tcStandardFormRemark;
						System.out.println("Remarks : " + remarks);

						map.put("senctionOrder", p[0]);
						map.put("trainingCenterId", p[1]);
						map.put("trainingCenterName", p[2]);
						map.put("trainingCenterAddress", p[3]);
						map.put("districtName", p[4]);
						map.put("status", p[5]);
						map.put("remarks", remarks);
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

	public Response<Map<String, Object>> getTrainingCenterDtl(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		String tcId = req.getTcId();
		List<Object[]> getTrainingCenterDtl = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				getTrainingCenterDtl = repo.getTrainingCenterDtl(Integer.parseInt(tcId), req.getSanctionOrder());
				if (getTrainingCenterDtl != null && getTrainingCenterDtl.size() != 0) {
					wrappedList = getTrainingCenterDtl.stream().map(p -> {
						Map<String, Object> map = new HashMap<>();
						map.put("scheme", p[2]);
						map.put("projectId", p[3]);
						map.put("sanctionOrder", p[4]);
						map.put("stateCode", p[1]);
						map.put("districtCode", p[0]);
						map.put("typeOfTrainingCenter", p[5]);
						map.put("trainingCenterName", p[6]);
						map.put("trainingCenterNature", p[7]);
						map.put("typeOfArea", p[8]);
						map.put("trainingCenterAddressType", p[9]);
						map.put("buildingNo", p[10]);
						map.put("street1", p[11]);
						map.put("street2", p[12]);
						map.put("city", p[13]);
						map.put("pincode", p[14]);
						map.put("parliamentaryConstituency", p[15]);
						map.put("assemblyConstituency", p[16]);
						map.put("centreIncharge", p[17]);
						map.put("mobileNo", p[18]);
						map.put("email", p[19]);
						map.put("ownershipOfBuilding", p[20]);
						map.put("roofOfTheBuilding", p[21]);
						map.put("trainingCenterId", p[22]);
						map.put("stateName", p[23]);
						map.put("districtName", p[24]);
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

	public Response<Map<String, Object>> getDdugkyModuleForm(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		Map<String, List<Map<String, Object>>> moduleFormMap = new HashMap<>();
		List<Map<String, Object>> formDetails = new ArrayList<>();
		List<Object[]> formList = null;
		String loginId = req.getLoginId();
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		String userId = "DDUGKYUSER";
		try {
			if (appStatusFlag) {

				if (loginId.equals(userId)) {
					formList = logrepo.getFormStaticDetails();
					if (formList != null && !formList.isEmpty()) {

						// Create a map to group forms by module code
						for (Object[] p : formList) {
							String moduleCd = (String) p[2]; // moduleCd is in the 3rd position

							// Create a map for the form
							Map<String, Object> formMap = new HashMap<>();
							formMap.put("formCd", p[0]);
							formMap.put("formName", p[1]);
							formMap.put("formUrl", p[3]);

							// Group by moduleCd
							moduleFormMap.computeIfAbsent(moduleCd, k -> new ArrayList<>()).add(formMap);
						}

						// Convert the map to a list of maps for the response
						for (Map.Entry<String, List<Map<String, Object>>> entry : moduleFormMap.entrySet()) {
							Map<String, Object> moduleForms = new HashMap<>();
							moduleForms.put("moduleCd", entry.getKey());

							// Find the moduleName using the first entry's form details (as an example)
							String moduleName = (String) formList.stream().filter(p -> p[2].equals(entry.getKey()))
									.findFirst().map(p -> p[4]).orElse(null);

							moduleForms.put("moduleName", moduleName); // Add moduleName here
							moduleForms.put("forms", entry.getValue());
							formDetails.add(moduleForms);
						}

						// Set the complete response
						response.setWrappedList(formDetails);
						response.setResponseCode(HttpStatus.OK.value());
						response.setResponseDesc(HttpStatus.OK.name());
					} else {
						response.setResponseCode(MyConstants.dataCodeErr);
						response.setResponseDesc(MyConstants.dataNameErr);
					}
				}

				LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				formList = logrepo.getFormDetails(loginId, logvo.getLevelCd());

				if (formList != null && !formList.isEmpty()) {
					// Create a map to group forms by module code
					for (Object[] p : formList) {
						String moduleCd = (String) p[2]; // moduleCd is in the 3rd position

						// Create a map for the form
						Map<String, Object> formMap = new HashMap<>();
						formMap.put("formCd", p[0]);
						formMap.put("formName", p[1]);
						formMap.put("formUrl", p[3]);

						// Group by moduleCd
						moduleFormMap.computeIfAbsent(moduleCd, k -> new ArrayList<>()).add(formMap);
					}

					// Convert the map to a list of maps for the response
					for (Map.Entry<String, List<Map<String, Object>>> entry : moduleFormMap.entrySet()) {
						Map<String, Object> moduleForms = new HashMap<>();
						moduleForms.put("moduleCd", entry.getKey());

						// Find the moduleName using the first entry's form details (as an example)
						String moduleName = (String) formList.stream().filter(p -> p[2].equals(entry.getKey()))
								.findFirst().map(p -> p[4]).orElse(null);

						moduleForms.put("moduleName", moduleName); // Add moduleName here
						moduleForms.put("forms", entry.getValue());
						formDetails.add(moduleForms);
					}

					// Set the complete response
					response.setWrappedList(formDetails);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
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
		// TODO Auto-generated method stub
		return response;
	}

	@Transactional
	public Response<Map<String, Object>> insertCCTVCompliance(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String loginId = req.getLoginId();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		int trainingCenterId = Integer.parseInt(req.getTcId());
		String centralMonitorImage = req.getCentralMonitorFile();
		String CctvConformanceImage = req.getCctvConformanceFile();
		String storageImage = req.getCctvStorageFile();
		String dvrImage = req.getDvrStaticIpFile();
		try {
			if (appStatusFlag) {
				if (trainingCenterId != 0) {
					TrainingCenterCCTVComplianceEntity instance = tccctvcompliancerepo
							.getCCTVComplianceInstanceBYTcId(trainingCenterId, req.getSanctionOrder());

					if (instance != null) {

						instance.setCentralMonitor(req.getCentralMonitor());
						instance.setSanctionOrder(req.getSanctionOrder());

						if (centralMonitorImage != null) {
							instance.setCentralMonitorFIle("_central_monitor.jpg");
						}

						instance.setCctvConformance(req.getCctvConformance());

						if (CctvConformanceImage != null) {
							instance.setCctvConformanceFile("_cctv_conformance.jpg");
						}

						instance.setCctvStorage(req.getCctvStorage());

						if (storageImage != null) {
							instance.setCctvStorageFile("_cctv_storage.jpg");
						}

						instance.setDvrStaticIp(req.getDvrStaticIp());

						if (dvrImage != null) {
							instance.setDvrStaticIpFile("_dvr_static_ip.jpg");
						}

						instance.setIpEnabled(req.getIpEnabled());
						instance.setResolution(req.getResolution());
						instance.setVideoStream(req.getVideoStream());
						instance.setStorageFacility(req.getStorageFacility());
						instance.setRemoteAccessBrowser(req.getRemoteAccessBrowser());
						instance.setSimultaneousAccess(req.getSimultaneousAccess());
						instance.setSupportedProtocols(req.getSupportedProtocols());
						instance.setColorVideoAudio(req.getColorVideoAudio());
						instance.setImeiNo(req.getImeiNo());
						instance.setUpdatedBy(loginId);
						instance.setUpdatedOn(currentTimestamp);

						tccctvcompliancerepo.save(instance);

						/* ===========1st image=========== */

						if (centralMonitorImage != null) {
							byte[] centralmonitordecodeBytes = null;
							File centralmonitoruploadsDir = null;
							if (centralMonitorImage != null) {
								centralmonitordecodeBytes = Base64.getDecoder().decode(centralMonitorImage);
							}

							String centralmonitorfileType = MyConstants.detectFileType(centralmonitordecodeBytes);
							if (centralmonitorfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile centralmonitorfile = MyConstants
									.convertToMultipartFile(centralmonitordecodeBytes, centralmonitorfileType);
							if (centralmonitorfile != null) {
								centralmonitoruploadsDir = new File(MyConstants.UPLOAD_CENTRAL_MONITOR);
								if (!centralmonitoruploadsDir.exists()) {
									centralmonitoruploadsDir.mkdir();
								}
							}

							centralmonitorfile.transferTo(new File(centralmonitoruploadsDir + File.separator
									+ instance.getTcIpEnabledCameraId() + "_central_monitor.jpg"));
						}

						/* =============2nd image============== */

						if (CctvConformanceImage != null) {
							byte[] CctvConformancedecodeBytes = null;
							File CctvConformanceuploadsDir = null;
							if (CctvConformanceImage != null) {
								CctvConformancedecodeBytes = Base64.getDecoder().decode(CctvConformanceImage);
							}

							String CctvConformancefileType = MyConstants.detectFileType(CctvConformancedecodeBytes);
							if (CctvConformancefileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile CctvConformancefile = MyConstants
									.convertToMultipartFile(CctvConformancedecodeBytes, CctvConformancefileType);
							if (CctvConformancefile != null) {
								CctvConformanceuploadsDir = new File(MyConstants.UPLOAD_CCTV_CONFORMANCE);
								if (!CctvConformanceuploadsDir.exists()) {
									CctvConformanceuploadsDir.mkdir();
								}
							}

							CctvConformancefile.transferTo(new File(CctvConformanceuploadsDir + File.separator
									+ instance.getTcIpEnabledCameraId() + "_cctv_conformance.jpg"));
						}

						/* =============3rd image============== */

						if (storageImage != null) {
							byte[] storagedecodeBytes = null;
							File storageuploadsDir = null;
							if (storageImage != null) {
								storagedecodeBytes = Base64.getDecoder().decode(storageImage);
							}

							String storagefileType = MyConstants.detectFileType(storagedecodeBytes);
							if (storagefileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile storagefile = MyConstants.convertToMultipartFile(storagedecodeBytes,
									storagefileType);
							if (storagefile != null) {
								storageuploadsDir = new File(MyConstants.UPLOAD_CCTV_STORAGE);
								if (!storageuploadsDir.exists()) {
									storageuploadsDir.mkdir();
								}
							}

							storagefile.transferTo(new File(storageuploadsDir + File.separator
									+ instance.getTcIpEnabledCameraId() + "_cctv_storage.jpg"));
						}

						/* =============4th image============== */

						if (dvrImage != null) {
							byte[] dvrdecodeBytes = null;
							File dvruploadsDir = null;
							if (dvrImage != null) {
								dvrdecodeBytes = Base64.getDecoder().decode(dvrImage);
							}

							String dvrfileType = MyConstants.detectFileType(dvrdecodeBytes);
							if (dvrfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile dvrfile = MyConstants.convertToMultipartFile(dvrdecodeBytes, dvrfileType);
							if (dvrfile != null) {
								dvruploadsDir = new File(MyConstants.UPLOAD_DVR_STATICIP);
								if (!dvruploadsDir.exists()) {
									dvruploadsDir.mkdir();
								}
							}

							dvrfile.transferTo(new File(dvruploadsDir + File.separator
									+ instance.getTcIpEnabledCameraId() + "_dvr_static_ip.jpg"));
						}

					} else {

						TrainingCenterCCTVComplianceEntity obj = new TrainingCenterCCTVComplianceEntity();

						obj.setCentralMonitor(req.getCentralMonitor());
						obj.setTcId(Integer.parseInt(req.getTcId()));
						obj.setSanctionOrder(req.getSanctionOrder());

						if (centralMonitorImage != null) {
							obj.setCentralMonitorFIle("_central_monitor.jpg");
						}

						obj.setCctvConformance(req.getCctvConformance());

						if (CctvConformanceImage != null) {
							obj.setCctvConformanceFile("_cctv_conformance.jpg");
						}

						obj.setCctvStorage(req.getCctvStorage());

						if (storageImage != null) {
							obj.setCctvStorageFile("_cctv_storage.jpg");
						}

						obj.setDvrStaticIp(req.getDvrStaticIp());

						if (dvrImage != null) {
							obj.setDvrStaticIpFile("_dvr_static_ip.jpg");
						}

						obj.setIpEnabled(req.getIpEnabled());
						obj.setResolution(req.getResolution());
						obj.setVideoStream(req.getVideoStream());
						obj.setStorageFacility(req.getStorageFacility());
						obj.setRemoteAccessBrowser(req.getRemoteAccessBrowser());
						obj.setSimultaneousAccess(req.getSimultaneousAccess());
						obj.setSupportedProtocols(req.getSupportedProtocols());
						obj.setColorVideoAudio(req.getColorVideoAudio());
						obj.setImeiNo(req.getImeiNo());
						obj.setOrgId(logvo.getOrgId());
						obj.setHrId(Integer.parseInt(logvo.getHrId()));
						obj.setEntityCode(logvo.getEntityCode());
						obj.setCreatedBy(loginId);
						obj.setCreatedOn(currentTimestamp);
						obj.setSectionNo(1);

						TrainingCenterCCTVComplianceEntity objEntity = (TrainingCenterCCTVComplianceEntity) tccctvcompliancerepo
								.save(obj);

						/* ===========1st image=========== */
						if (centralMonitorImage != null) {
							byte[] centralmonitordecodeBytes = null;
							File centralmonitoruploadsDir = null;
							if (centralMonitorImage != null) {
								centralmonitordecodeBytes = Base64.getDecoder().decode(centralMonitorImage);
							}

							String centralmonitorfileType = MyConstants.detectFileType(centralmonitordecodeBytes);
							if (centralmonitorfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile centralmonitorfile = MyConstants
									.convertToMultipartFile(centralmonitordecodeBytes, centralmonitorfileType);
							if (centralmonitorfile != null) {
								centralmonitoruploadsDir = new File(MyConstants.UPLOAD_CENTRAL_MONITOR);
								if (!centralmonitoruploadsDir.exists()) {
									centralmonitoruploadsDir.mkdir();
								}
							}

							centralmonitorfile.transferTo(new File(centralmonitoruploadsDir + File.separator
									+ objEntity.getTcIpEnabledCameraId() + "_central_monitor.jpg"));
						}

						/* =============2nd image============== */
						if (CctvConformanceImage != null) {
							byte[] CctvConformancedecodeBytes = null;
							File CctvConformanceuploadsDir = null;
							if (CctvConformanceImage != null) {
								CctvConformancedecodeBytes = Base64.getDecoder().decode(CctvConformanceImage);
							}

							String CctvConformancefileType = MyConstants.detectFileType(CctvConformancedecodeBytes);
							if (CctvConformancefileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile CctvConformancefile = MyConstants
									.convertToMultipartFile(CctvConformancedecodeBytes, CctvConformancefileType);
							if (CctvConformancefile != null) {
								CctvConformanceuploadsDir = new File(MyConstants.UPLOAD_CCTV_CONFORMANCE);
								if (!CctvConformanceuploadsDir.exists()) {
									CctvConformanceuploadsDir.mkdir();
								}
							}

							CctvConformancefile.transferTo(new File(CctvConformanceuploadsDir + File.separator
									+ objEntity.getTcIpEnabledCameraId() + "_cctv_conformance.jpg"));
						}

						/* =============3rd image============== */
						if (storageImage != null) {
							byte[] storagedecodeBytes = null;
							File storageuploadsDir = null;
							if (storageImage != null) {
								storagedecodeBytes = Base64.getDecoder().decode(storageImage);
							}

							String storagefileType = MyConstants.detectFileType(storagedecodeBytes);
							if (storagefileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile storagefile = MyConstants.convertToMultipartFile(storagedecodeBytes,
									storagefileType);
							if (storagefile != null) {
								storageuploadsDir = new File(MyConstants.UPLOAD_CCTV_STORAGE);
								if (!storageuploadsDir.exists()) {
									storageuploadsDir.mkdir();
								}
							}

							storagefile.transferTo(new File(storageuploadsDir + File.separator
									+ objEntity.getTcIpEnabledCameraId() + "_cctv_storage.jpg"));
						}

						/* =============4th image============== */
						if (dvrImage != null) {
							byte[] dvrdecodeBytes = null;
							File dvruploadsDir = null;
							if (dvrImage != null) {
								dvrdecodeBytes = Base64.getDecoder().decode(dvrImage);
							}

							String dvrfileType = MyConstants.detectFileType(dvrdecodeBytes);
							if (dvrfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile dvrfile = MyConstants.convertToMultipartFile(dvrdecodeBytes, dvrfileType);
							if (dvrfile != null) {
								dvruploadsDir = new File(MyConstants.UPLOAD_DVR_STATICIP);
								if (!dvruploadsDir.exists()) {
									dvruploadsDir.mkdir();
								}
							}

							dvrfile.transferTo(new File(dvruploadsDir + File.separator
									+ objEntity.getTcIpEnabledCameraId() + "_dvr_static_ip.jpg"));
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

	@Transactional
	public Response<Map<String, Object>> insertTcElectricWiringStandard(TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String loginId = req.getLoginId();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		int trainingCenterId = Integer.parseInt(req.getTcId());
		String wireSecurityImage = req.getWireSecurityImage();
		String switchBoardImage = req.getSwitchBoardImage();
		try {
			if (appStatusFlag) {

				if (trainingCenterId != 0) {
					TrainingCenterElectricWiringDetails instance = tcEcwRepo
							.getElectricWiringInstanceByTcId(trainingCenterId, req.getSanctionOrder());

					if (instance == null) {
						TrainingCenterElectricWiringDetails obj = new TrainingCenterElectricWiringDetails();
						obj.setTcId(trainingCenterId);
						obj.setSanctionOrder(req.getSanctionOrder());
						obj.setImeiNo(req.getImeiNo());
						obj.setOrgId(logvo.getOrgId());
						obj.setHrId(Integer.parseInt(logvo.getHrId()));
						obj.setEntityCode(logvo.getEntityCode());
						obj.setCreatedBy(loginId);
						obj.setCreatedOn(currentTimestamp);
						obj.setSectionNo(2);
						obj.setWireSecurity(req.getWireSecurity());

						if (wireSecurityImage != null) {
							obj.setWireSecurityImage("_wire_security.jpg");
						}

						obj.setSwitchBoard(req.getSwitchBoard());
						if (switchBoardImage != null) {
							obj.setSwitchBoardImage("_switch_board.jpg");
						}

						TrainingCenterElectricWiringDetails objEntity = (TrainingCenterElectricWiringDetails) tcEcwRepo
								.save(obj);

						/* ===========1st image=========== */

						if (wireSecurityImage != null) {
							byte[] wireSecuritydecodeBytes = null;
							File wireSecurityuploadsDir = null;
							if (wireSecurityImage != null) {
								wireSecuritydecodeBytes = Base64.getDecoder().decode(wireSecurityImage);
							}

							String wireSecurityfileType = MyConstants.detectFileType(wireSecuritydecodeBytes);
							if (wireSecurityfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile wireSecurityfile = MyConstants.convertToMultipartFile(wireSecuritydecodeBytes,
									wireSecurityfileType);
							if (wireSecurityfile != null) {
								wireSecurityuploadsDir = new File(MyConstants.UPLOAD_WIRE_SECURITY);
								if (!wireSecurityuploadsDir.exists()) {
									wireSecurityuploadsDir.mkdir();
								}
							}

							wireSecurityfile.transferTo(new File(wireSecurityuploadsDir + File.separator
									+ objEntity.getTcElectricWireId() + "_wire_security.jpg"));
						}

						/* =============2nd image============== */

						if (switchBoardImage != null) {
							byte[] switchBoarddecodeBytes = null;
							File switchBoarduploadsDir = null;
							if (switchBoardImage != null) {
								switchBoarddecodeBytes = Base64.getDecoder().decode(switchBoardImage);
							}

							String switchBoardfileType = MyConstants.detectFileType(switchBoarddecodeBytes);
							if (switchBoardfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile switchBoardfile = MyConstants.convertToMultipartFile(switchBoarddecodeBytes,
									switchBoardfileType);
							if (switchBoardfile != null) {
								switchBoarduploadsDir = new File(MyConstants.UPLOAD_SWITCH_BOARD);
								if (!switchBoarduploadsDir.exists()) {
									switchBoarduploadsDir.mkdir();
								}
							}

							switchBoardfile.transferTo(new File(switchBoarduploadsDir + File.separator
									+ objEntity.getTcElectricWireId() + "_switch_board.jpg"));
						}

					} else {

						instance.setImeiNo(req.getImeiNo());
						instance.setUpdatedBy(loginId);
						instance.setUpdatedOn(currentTimestamp);
						instance.setWireSecurity(req.getWireSecurity());

						if (wireSecurityImage != null) {
							instance.setWireSecurityImage("_wire_security.jpg");
						}

						instance.setSwitchBoard(req.getSwitchBoard());
						if (switchBoardImage != null) {
							instance.setSwitchBoardImage("_switch_board.jpg");
						}

						/*
						 * instance.setWireSecurityImage("_wire_security.jpg");
						 * instance.setSwitchBoard(req.getSwitchBoard());
						 * instance.setSwitchBoardImage("_switch_board.jpg");
						 */

						tcEcwRepo.save(instance);

						/* ===========1st image=========== */
						// String wireSecurityImage = req.getWireSecurityImage();
						if (wireSecurityImage != null) {
							byte[] wireSecuritydecodeBytes = null;
							File wireSecurityuploadsDir = null;
							if (wireSecurityImage != null) {
								wireSecuritydecodeBytes = Base64.getDecoder().decode(wireSecurityImage);
							}

							String wireSecurityfileType = MyConstants.detectFileType(wireSecuritydecodeBytes);
							if (wireSecurityfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile wireSecurityfile = MyConstants.convertToMultipartFile(wireSecuritydecodeBytes,
									wireSecurityfileType);
							if (wireSecurityfile != null) {
								wireSecurityuploadsDir = new File(MyConstants.UPLOAD_WIRE_SECURITY);
								if (!wireSecurityuploadsDir.exists()) {
									wireSecurityuploadsDir.mkdir();
								}
							}

							wireSecurityfile.transferTo(new File(wireSecurityuploadsDir + File.separator
									+ instance.getTcElectricWireId() + "_wire_security.jpg"));
						}

						/* =============2nd image============== */
						// String switchBoardImage = req.getSwitchBoardImage();
						if (switchBoardImage != null) {
							byte[] switchBoarddecodeBytes = null;
							File switchBoarduploadsDir = null;
							if (switchBoardImage != null) {
								switchBoarddecodeBytes = Base64.getDecoder().decode(switchBoardImage);
							}

							String switchBoardfileType = MyConstants.detectFileType(switchBoarddecodeBytes);
							if (switchBoardfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile switchBoardfile = MyConstants.convertToMultipartFile(switchBoarddecodeBytes,
									switchBoardfileType);
							if (switchBoardfile != null) {
								switchBoarduploadsDir = new File(MyConstants.UPLOAD_SWITCH_BOARD);
								if (!switchBoarduploadsDir.exists()) {
									switchBoarduploadsDir.mkdir();
								}
							}

							switchBoardfile.transferTo(new File(switchBoarduploadsDir + File.separator
									+ instance.getTcElectricWireId() + "_switch_board.jpg"));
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

	@Transactional
	public Response<Map<String, Object>> insertTcGeneralDetails(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String loginId = req.getLoginId();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		int trainingCenterId = Integer.parseInt(req.getTcId());
		String signLeakagesImage = req.getSignLeakagesImage();
		String stairsProtectionImage = req.getStairsProtectionImage();

		try {
			if (appStatusFlag) {

				if (trainingCenterId != 0) {
					TrainingCenterGeneralDetails instance = tcGendetailsRepo.getTrainingCenterInstance(trainingCenterId,
							req.getSanctionOrder());

					if (instance == null) {
						TrainingCenterGeneralDetails obj = new TrainingCenterGeneralDetails();
						obj.setTcId(trainingCenterId);
						obj.setSanctionOrder(req.getSanctionOrder());
						obj.setImeiNo(req.getImeiNo());
						obj.setOrgId(logvo.getOrgId());
						obj.setHrId(Integer.parseInt(logvo.getHrId()));
						obj.setEntityCode(logvo.getEntityCode());
						obj.setCreatedBy(loginId);
						obj.setCreatedOn(currentTimestamp);
						obj.setSectionNo(3);
						obj.setSignLeakages(req.getSignLeakages());

						if (signLeakagesImage != null) {
							obj.setSignLeakagesImage("_sign_leakages.jpg");
						}
						obj.setStairsProtection(req.getStairsProtection());

						if (stairsProtectionImage != null) {
							obj.setStairsProtectionImage("_stair_protection.jpg");
						}
						obj.setDduConformance(req.getDduConformance());
						obj.setCenterSafety(req.getCenterSafety());
						TrainingCenterGeneralDetails objEntity = (TrainingCenterGeneralDetails) tcGendetailsRepo
								.save(obj);

						/* ===========1st image=========== */

						if (signLeakagesImage != null) {
							byte[] signLeakagesdecodeBytes = null;
							File signLeakagesuploadsDir = null;
							if (signLeakagesImage != null) {
								signLeakagesdecodeBytes = Base64.getDecoder().decode(signLeakagesImage);
							}

							String signLeakagesfileType = MyConstants.detectFileType(signLeakagesdecodeBytes);
							if (signLeakagesfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile signLeakagesfile = MyConstants.convertToMultipartFile(signLeakagesdecodeBytes,
									signLeakagesfileType);
							if (signLeakagesfile != null) {
								signLeakagesuploadsDir = new File(MyConstants.UPLOAD_SIGN_LEAKAGES);
								if (!signLeakagesuploadsDir.exists()) {
									signLeakagesuploadsDir.mkdir();
								}
							}

							signLeakagesfile.transferTo(new File(signLeakagesuploadsDir + File.separator
									+ objEntity.getTcGeneralId() + "_sign_leakages.jpg"));
						}

						/* =============2nd image============== */

						if (stairsProtectionImage != null) {
							byte[] stairsProtectiondecodeBytes = null;
							File stairsProtectionuploadsDir = null;
							if (stairsProtectionImage != null) {
								stairsProtectiondecodeBytes = Base64.getDecoder().decode(stairsProtectionImage);
							}

							String stairsProtectionfileType = MyConstants.detectFileType(stairsProtectiondecodeBytes);
							if (stairsProtectionfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile stairsProtectionfile = MyConstants
									.convertToMultipartFile(stairsProtectiondecodeBytes, stairsProtectionfileType);
							if (stairsProtectionfile != null) {
								stairsProtectionuploadsDir = new File(MyConstants.UPLOAD_STAIRS_PROTECTION);
								if (!stairsProtectionuploadsDir.exists()) {
									stairsProtectionuploadsDir.mkdir();
								}
							}

							stairsProtectionfile.transferTo(new File(stairsProtectionuploadsDir + File.separator
									+ objEntity.getTcGeneralId() + "_stair_protection.jpg"));
						}
					} else {

						instance.setImeiNo(req.getImeiNo());
						instance.setUpdatedBy(loginId);
						instance.setUpdatedOn(currentTimestamp);
						instance.setSignLeakages(req.getSignLeakages());

						if (signLeakagesImage != null) {
							instance.setSignLeakagesImage("_sign_leakages.jpg");
						}
						instance.setStairsProtection(req.getStairsProtection());

						if (stairsProtectionImage != null) {
							instance.setStairsProtectionImage("_stair_protection.jpg");
						}

						instance.setDduConformance(req.getDduConformance());
						instance.setCenterSafety(req.getCenterSafety());
						tcGendetailsRepo.save(instance);

						/* ===========1st image=========== */
						if (signLeakagesImage != null) {
							byte[] signLeakagesdecodeBytes = null;
							File signLeakagesuploadsDir = null;
							if (signLeakagesImage != null) {
								signLeakagesdecodeBytes = Base64.getDecoder().decode(signLeakagesImage);
							}

							String signLeakagesfileType = MyConstants.detectFileType(signLeakagesdecodeBytes);
							if (signLeakagesfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile signLeakagesfile = MyConstants.convertToMultipartFile(signLeakagesdecodeBytes,
									signLeakagesfileType);
							if (signLeakagesfile != null) {
								signLeakagesuploadsDir = new File(MyConstants.UPLOAD_SIGN_LEAKAGES);
								if (!signLeakagesuploadsDir.exists()) {
									signLeakagesuploadsDir.mkdir();
								}
							}

							signLeakagesfile.transferTo(new File(signLeakagesuploadsDir + File.separator
									+ instance.getTcGeneralId() + "_sign_leakages.jpg"));
						}

						/* =============2nd image============== */
						if (stairsProtectionImage != null) {
							byte[] stairsProtectiondecodeBytes = null;
							File stairsProtectionuploadsDir = null;
							if (stairsProtectionImage != null) {
								stairsProtectiondecodeBytes = Base64.getDecoder().decode(stairsProtectionImage);
							}

							String stairsProtectionfileType = MyConstants.detectFileType(stairsProtectiondecodeBytes);
							if (stairsProtectionfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile stairsProtectionfile = MyConstants
									.convertToMultipartFile(stairsProtectiondecodeBytes, stairsProtectionfileType);
							if (stairsProtectionfile != null) {
								stairsProtectionuploadsDir = new File(MyConstants.UPLOAD_STAIRS_PROTECTION);
								if (!stairsProtectionuploadsDir.exists()) {
									stairsProtectionuploadsDir.mkdir();
								}
							}

							stairsProtectionfile.transferTo(new File(stairsProtectionuploadsDir + File.separator
									+ instance.getTcGeneralId() + "_stair_protection.jpg"));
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

	@Transactional
	public Response<Map<String, Object>> saveTrainingCenterSignagesInfoBoard(TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String loginId = req.getLoginId();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		int trainingCenterId = Integer.parseInt(req.getTcId());
		String TcNameBoardImage = req.getTcNameBoardImage();
		String ActivityAchievmentBoardImage = req.getActivityAchievmentBoardImage();
		String StudentEntitlementResponsibilityBoardImage = req.getStudentEntitlementResponsibilityBoardImage();
		String ContactDetailImpPeopleImage = req.getContactDetailImpPeopleImage();
		String BasicInfoBoardImage = req.getBasicInfoBoardImage();
		String CodeConductBoardImage = req.getCodeConductBoardImage();
		String StudentAttendanceEntitlementBoardImage = req.getStudentAttendanceEntitlementBoardImage();

		try {
			if (appStatusFlag) {

				if (trainingCenterId != 0) {
					TrainingCenterSignagesAndInfoBoards instance = tcSignInfoRepo
							.getSignagesAndInfoInstance(trainingCenterId, req.getSanctionOrder());

					if (instance == null) {
						TrainingCenterSignagesAndInfoBoards obj = new TrainingCenterSignagesAndInfoBoards();
						obj.setTcId(trainingCenterId);
						obj.setSanctionOrder(req.getSanctionOrder());
						obj.setImeiNo(req.getImeiNo());
						obj.setOrgId(logvo.getOrgId());
						obj.setHrId(Integer.parseInt(logvo.getHrId()));
						obj.setEntityCode(logvo.getEntityCode());
						obj.setCreatedBy(loginId);
						obj.setCreatedOn(currentTimestamp);
						obj.setSectionNo(4);
						obj.setTcNameBoard(req.getTcNameBoard());

						if (TcNameBoardImage != null) {
							obj.setTcNameBoardImage("_training_center_name_board.jpg");
						}
						obj.setActivityAchievmentBoard(req.getActivityAchievmentBoard());

						if (ActivityAchievmentBoardImage != null) {
							obj.setActivityAchievmentBoardImage("_activity_achievment_board.jpg");
						}
						obj.setStudentEntitlementResponsibilityBoard(req.getStudentEntitlementResponsibilityBoard());

						if (StudentEntitlementResponsibilityBoardImage != null) {
							obj.setStudentEntitlementResponsibilityBoardImage(
									"_student_entitlement_responsibility_board.jpg");
						}
						obj.setContactDetailImpPeople(req.getContactDetailImpPeople());

						if (ContactDetailImpPeopleImage != null) {
							obj.setContactDetailImpPeopleImage("_contact_detail_imp_people.jpg");
						}

						obj.setBasicInfoBoard(req.getBasicInfoBoard());

						if (BasicInfoBoardImage != null) {
							obj.setBasicInfoBoardImage("_basic_info_board.jpg");
						}

						obj.setCodeConductBoard(req.getCodeConductBoard());

						if (CodeConductBoardImage != null) {
							obj.setCodeConductBoardImage("_code_conduct_board.jpg");
						}

						obj.setStudentAttendanceEntitlementBoard(req.getStudentAttendanceEntitlementBoard());

						if (StudentAttendanceEntitlementBoardImage != null) {
							obj.setStudentAttendanceEntitlementBoardImage("_student_attendance_entitlement_board.jpg");
						}

						TrainingCenterSignagesAndInfoBoards objEntity = (TrainingCenterSignagesAndInfoBoards) tcSignInfoRepo
								.save(obj);

						/* ===========1st image=========== */

						if (TcNameBoardImage != null) {
							byte[] TcNameBoarddecodeBytes = null;
							File TcNameBoarduploadsDir = null;
							if (TcNameBoardImage != null) {
								TcNameBoarddecodeBytes = Base64.getDecoder().decode(TcNameBoardImage);
							}

							String TcNameBoardfileType = MyConstants.detectFileType(TcNameBoarddecodeBytes);
							if (TcNameBoardfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile TcNameBoardfile = MyConstants.convertToMultipartFile(TcNameBoarddecodeBytes,
									TcNameBoardfileType);
							if (TcNameBoardfile != null) {
								TcNameBoarduploadsDir = new File(MyConstants.UPLOAD_TC_NAME);
								if (!TcNameBoarduploadsDir.exists()) {
									TcNameBoarduploadsDir.mkdir();
								}
							}

							TcNameBoardfile.transferTo(new File(TcNameBoarduploadsDir + File.separator
									+ objEntity.getTcSignInfoId() + "_training_center_name_board.jpg"));
						}

						/* =============2nd image============== */

						if (ActivityAchievmentBoardImage != null) {
							byte[] ActivityAchievmentBoarddecodeBytes = null;
							File ActivityAchievmentBoarduploadsDir = null;
							if (ActivityAchievmentBoardImage != null) {
								ActivityAchievmentBoarddecodeBytes = Base64.getDecoder()
										.decode(ActivityAchievmentBoardImage);
							}

							String ActivityAchievmentBoardfileType = MyConstants
									.detectFileType(ActivityAchievmentBoarddecodeBytes);
							if (ActivityAchievmentBoardfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile ActivityAchievmentBoardfile = MyConstants.convertToMultipartFile(
									ActivityAchievmentBoarddecodeBytes, ActivityAchievmentBoardfileType);
							if (ActivityAchievmentBoardfile != null) {
								ActivityAchievmentBoarduploadsDir = new File(MyConstants.UPLOAD_ACTIVITY_ACHIVEMENT);
								if (!ActivityAchievmentBoarduploadsDir.exists()) {
									ActivityAchievmentBoarduploadsDir.mkdir();
								}
							}

							ActivityAchievmentBoardfile.transferTo(new File(ActivityAchievmentBoarduploadsDir
									+ File.separator + objEntity.getTcSignInfoId() + "_activity_achievment_board.jpg"));
						}

						/* ===========3rd image=========== */

						if (StudentEntitlementResponsibilityBoardImage != null) {
							byte[] StudentEntitlementResponsibilityBoarddecodeBytes = null;
							File StudentEntitlementResponsibilityBoarduploadsDir = null;
							if (StudentEntitlementResponsibilityBoardImage != null) {
								StudentEntitlementResponsibilityBoarddecodeBytes = Base64.getDecoder()
										.decode(StudentEntitlementResponsibilityBoardImage);
							}

							String StudentEntitlementResponsibilityBoardfileType = MyConstants
									.detectFileType(StudentEntitlementResponsibilityBoarddecodeBytes);
							if (StudentEntitlementResponsibilityBoardfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile StudentEntitlementResponsibilityBoardfile = MyConstants
									.convertToMultipartFile(StudentEntitlementResponsibilityBoarddecodeBytes,
											StudentEntitlementResponsibilityBoardfileType);
							if (StudentEntitlementResponsibilityBoardfile != null) {
								StudentEntitlementResponsibilityBoarduploadsDir = new File(
										MyConstants.UPLOAD_STUDENT_ENTITLEMENT);
								if (!StudentEntitlementResponsibilityBoarduploadsDir.exists()) {
									StudentEntitlementResponsibilityBoarduploadsDir.mkdir();
								}
							}

							StudentEntitlementResponsibilityBoardfile
									.transferTo(new File(StudentEntitlementResponsibilityBoarduploadsDir
											+ File.separator + objEntity.getTcSignInfoId()
											+ "_student_entitlement_responsibility_board.jpg"));
						}

						/* =============4th image============== */

						if (ContactDetailImpPeopleImage != null) {
							byte[] ContactDetailImpPeopledecodeBytes = null;
							File ContactDetailImpPeopleuploadsDir = null;
							if (ContactDetailImpPeopleImage != null) {
								ContactDetailImpPeopledecodeBytes = Base64.getDecoder()
										.decode(ContactDetailImpPeopleImage);
							}

							String ContactDetailImpPeoplefileType = MyConstants
									.detectFileType(ContactDetailImpPeopledecodeBytes);
							if (ContactDetailImpPeoplefileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile ContactDetailImpPeoplefile = MyConstants.convertToMultipartFile(
									ContactDetailImpPeopledecodeBytes, ContactDetailImpPeoplefileType);
							if (ContactDetailImpPeoplefile != null) {
								ContactDetailImpPeopleuploadsDir = new File(MyConstants.UPLOAD_IMP_CONTACT_DETAIL);
								if (!ContactDetailImpPeopleuploadsDir.exists()) {
									ContactDetailImpPeopleuploadsDir.mkdir();
								}
							}

							ContactDetailImpPeoplefile.transferTo(new File(ContactDetailImpPeopleuploadsDir
									+ File.separator + objEntity.getTcSignInfoId() + "_contact_detail_imp_people.jpg"));
						}

						/* ===========5th image=========== */

						if (BasicInfoBoardImage != null) {
							byte[] BasicInfoBoarddecodeBytes = null;
							File BasicInfoBoarduploadsDir = null;
							if (BasicInfoBoardImage != null) {
								BasicInfoBoarddecodeBytes = Base64.getDecoder().decode(BasicInfoBoardImage);
							}

							String BasicInfoBoardfileType = MyConstants.detectFileType(BasicInfoBoarddecodeBytes);
							if (BasicInfoBoardfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile BasicInfoBoardfile = MyConstants
									.convertToMultipartFile(BasicInfoBoarddecodeBytes, BasicInfoBoardfileType);
							if (BasicInfoBoardfile != null) {
								BasicInfoBoarduploadsDir = new File(MyConstants.UPLOAD_BASIC_INFO);
								if (!BasicInfoBoarduploadsDir.exists()) {
									BasicInfoBoarduploadsDir.mkdir();
								}
							}

							BasicInfoBoardfile.transferTo(new File(BasicInfoBoarduploadsDir + File.separator
									+ objEntity.getTcSignInfoId() + "_basic_info_board.jpg"));
						}

						/* =============6th image============== */

						if (CodeConductBoardImage != null) {
							byte[] CodeConductBoarddecodeBytes = null;
							File CodeConductBoarduploadsDir = null;
							if (CodeConductBoardImage != null) {
								CodeConductBoarddecodeBytes = Base64.getDecoder().decode(CodeConductBoardImage);
							}

							String CodeConductBoardfileType = MyConstants.detectFileType(CodeConductBoarddecodeBytes);
							if (CodeConductBoardfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile CodeConductBoardfile = MyConstants
									.convertToMultipartFile(CodeConductBoarddecodeBytes, CodeConductBoardfileType);
							if (CodeConductBoardfile != null) {
								CodeConductBoarduploadsDir = new File(MyConstants.UPLOAD_CODE_CONDUCT);
								if (!CodeConductBoarduploadsDir.exists()) {
									CodeConductBoarduploadsDir.mkdir();
								}
							}

							CodeConductBoardfile.transferTo(new File(CodeConductBoarduploadsDir + File.separator
									+ objEntity.getTcSignInfoId() + "_code_conduct_board.jpg"));
						}

						/* ===========7th image=========== */

						if (StudentAttendanceEntitlementBoardImage != null) {
							byte[] StudentAttendanceEntitlementBoarddecodeBytes = null;
							File StudentAttendanceEntitlementBoarduploadsDir = null;
							if (StudentAttendanceEntitlementBoardImage != null) {
								StudentAttendanceEntitlementBoarddecodeBytes = Base64.getDecoder()
										.decode(StudentAttendanceEntitlementBoardImage);
							}

							String StudentAttendanceEntitlementBoardfileType = MyConstants
									.detectFileType(StudentAttendanceEntitlementBoarddecodeBytes);
							if (StudentAttendanceEntitlementBoardfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile StudentAttendanceEntitlementBoardfile = MyConstants.convertToMultipartFile(
									StudentAttendanceEntitlementBoarddecodeBytes,
									StudentAttendanceEntitlementBoardfileType);
							if (StudentAttendanceEntitlementBoardfile != null) {
								StudentAttendanceEntitlementBoarduploadsDir = new File(
										MyConstants.UPLOAD_STUDENT_ATTENDANCE_ENTITLEMENT);
								if (!StudentAttendanceEntitlementBoarduploadsDir.exists()) {
									StudentAttendanceEntitlementBoarduploadsDir.mkdir();
								}
							}

							StudentAttendanceEntitlementBoardfile
									.transferTo(new File(StudentAttendanceEntitlementBoarduploadsDir + File.separator
											+ objEntity.getTcSignInfoId()
											+ "_student_attendance_entitlement_board.jpg"));
						}
					} else {

						instance.setImeiNo(req.getImeiNo());
						instance.setUpdatedBy(loginId);
						instance.setUpdatedOn(currentTimestamp);
						instance.setTcNameBoard(req.getTcNameBoard());

						if (TcNameBoardImage != null) {
							instance.setTcNameBoardImage("_training_center_name_board.jpg");
						}
						instance.setActivityAchievmentBoard(req.getActivityAchievmentBoard());

						if (ActivityAchievmentBoardImage != null) {
							instance.setActivityAchievmentBoardImage("_activity_achievment_board.jpg");
						}
						instance.setStudentEntitlementResponsibilityBoard(
								req.getStudentEntitlementResponsibilityBoard());

						if (StudentEntitlementResponsibilityBoardImage != null) {
							instance.setStudentEntitlementResponsibilityBoardImage(
									"_student_entitlement_responsibility_board.jpg");
						}
						instance.setContactDetailImpPeople(req.getContactDetailImpPeople());

						if (ContactDetailImpPeopleImage != null) {
							instance.setContactDetailImpPeopleImage("_contact_detail_imp_people.jpg");
						}

						instance.setBasicInfoBoard(req.getBasicInfoBoard());

						if (BasicInfoBoardImage != null) {
							instance.setBasicInfoBoardImage("_basic_info_board.jpg");
						}

						instance.setCodeConductBoard(req.getCodeConductBoard());

						if (CodeConductBoardImage != null) {
							instance.setCodeConductBoardImage("_code_conduct_board.jpg");
						}

						instance.setStudentAttendanceEntitlementBoard(req.getStudentAttendanceEntitlementBoard());

						if (StudentAttendanceEntitlementBoardImage != null) {
							instance.setStudentAttendanceEntitlementBoardImage(
									"_student_attendance_entitlement_board.jpg");
						}
						tcSignInfoRepo.save(instance);

						/* ===========1st image=========== */
						if (TcNameBoardImage != null) {
							byte[] TcNameBoarddecodeBytes = null;
							File TcNameBoarduploadsDir = null;
							if (TcNameBoardImage != null) {
								TcNameBoarddecodeBytes = Base64.getDecoder().decode(TcNameBoardImage);
							}

							String TcNameBoardfileType = MyConstants.detectFileType(TcNameBoarddecodeBytes);
							if (TcNameBoardfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile TcNameBoardfile = MyConstants.convertToMultipartFile(TcNameBoarddecodeBytes,
									TcNameBoardfileType);
							if (TcNameBoardfile != null) {
								TcNameBoarduploadsDir = new File(MyConstants.UPLOAD_TC_NAME);
								if (!TcNameBoarduploadsDir.exists()) {
									TcNameBoarduploadsDir.mkdir();
								}
							}

							TcNameBoardfile.transferTo(new File(TcNameBoarduploadsDir + File.separator
									+ instance.getTcSignInfoId() + "_training_center_name_board.jpg"));
						}

						/* =============2nd image============== */
						if (ActivityAchievmentBoardImage != null) {
							byte[] ActivityAchievmentBoarddecodeBytes = null;
							File ActivityAchievmentBoarduploadsDir = null;
							if (ActivityAchievmentBoardImage != null) {
								ActivityAchievmentBoarddecodeBytes = Base64.getDecoder()
										.decode(ActivityAchievmentBoardImage);
							}

							String ActivityAchievmentBoardfileType = MyConstants
									.detectFileType(ActivityAchievmentBoarddecodeBytes);
							if (ActivityAchievmentBoardfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile ActivityAchievmentBoardfile = MyConstants.convertToMultipartFile(
									ActivityAchievmentBoarddecodeBytes, ActivityAchievmentBoardfileType);
							if (ActivityAchievmentBoardfile != null) {
								ActivityAchievmentBoarduploadsDir = new File(MyConstants.UPLOAD_ACTIVITY_ACHIVEMENT);
								if (!ActivityAchievmentBoarduploadsDir.exists()) {
									ActivityAchievmentBoarduploadsDir.mkdir();
								}
							}

							ActivityAchievmentBoardfile.transferTo(new File(ActivityAchievmentBoarduploadsDir
									+ File.separator + instance.getTcSignInfoId() + "_activity_achievment_board.jpg"));
						}

						/* ===========3rd image=========== */

						if (StudentEntitlementResponsibilityBoardImage != null) {
							byte[] StudentEntitlementResponsibilityBoarddecodeBytes = null;
							File StudentEntitlementResponsibilityBoarduploadsDir = null;
							if (StudentEntitlementResponsibilityBoardImage != null) {
								StudentEntitlementResponsibilityBoarddecodeBytes = Base64.getDecoder()
										.decode(StudentEntitlementResponsibilityBoardImage);
							}

							String StudentEntitlementResponsibilityBoardfileType = MyConstants
									.detectFileType(StudentEntitlementResponsibilityBoarddecodeBytes);
							if (StudentEntitlementResponsibilityBoardfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile StudentEntitlementResponsibilityBoardfile = MyConstants
									.convertToMultipartFile(StudentEntitlementResponsibilityBoarddecodeBytes,
											StudentEntitlementResponsibilityBoardfileType);
							if (StudentEntitlementResponsibilityBoardfile != null) {
								StudentEntitlementResponsibilityBoarduploadsDir = new File(
										MyConstants.UPLOAD_STUDENT_ENTITLEMENT);
								if (!StudentEntitlementResponsibilityBoarduploadsDir.exists()) {
									StudentEntitlementResponsibilityBoarduploadsDir.mkdir();
								}
							}

							StudentEntitlementResponsibilityBoardfile
									.transferTo(new File(StudentEntitlementResponsibilityBoarduploadsDir
											+ File.separator + instance.getTcSignInfoId()
											+ "_student_entitlement_responsibility_board.jpg"));
						}

						/* =============4th image============== */
						if (ContactDetailImpPeopleImage != null) {
							byte[] ContactDetailImpPeopledecodeBytes = null;
							File ContactDetailImpPeopleuploadsDir = null;
							if (ContactDetailImpPeopleImage != null) {
								ContactDetailImpPeopledecodeBytes = Base64.getDecoder()
										.decode(ContactDetailImpPeopleImage);
							}

							String ContactDetailImpPeoplefileType = MyConstants
									.detectFileType(ContactDetailImpPeopledecodeBytes);
							if (ContactDetailImpPeoplefileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile ContactDetailImpPeoplefile = MyConstants.convertToMultipartFile(
									ContactDetailImpPeopledecodeBytes, ContactDetailImpPeoplefileType);
							if (ContactDetailImpPeoplefile != null) {
								ContactDetailImpPeopleuploadsDir = new File(MyConstants.UPLOAD_IMP_CONTACT_DETAIL);
								if (!ContactDetailImpPeopleuploadsDir.exists()) {
									ContactDetailImpPeopleuploadsDir.mkdir();
								}
							}

							ContactDetailImpPeoplefile.transferTo(new File(ContactDetailImpPeopleuploadsDir
									+ File.separator + instance.getTcSignInfoId() + "_contact_detail_imp_people.jpg"));
						}

						/* ===========5th image=========== */
						if (BasicInfoBoardImage != null) {
							byte[] BasicInfoBoarddecodeBytes = null;
							File BasicInfoBoarduploadsDir = null;
							if (BasicInfoBoardImage != null) {
								BasicInfoBoarddecodeBytes = Base64.getDecoder().decode(BasicInfoBoardImage);
							}

							String BasicInfoBoardfileType = MyConstants.detectFileType(BasicInfoBoarddecodeBytes);
							if (BasicInfoBoardfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile BasicInfoBoardfile = MyConstants
									.convertToMultipartFile(BasicInfoBoarddecodeBytes, BasicInfoBoardfileType);
							if (BasicInfoBoardfile != null) {
								BasicInfoBoarduploadsDir = new File(MyConstants.UPLOAD_BASIC_INFO);
								if (!BasicInfoBoarduploadsDir.exists()) {
									BasicInfoBoarduploadsDir.mkdir();
								}
							}

							BasicInfoBoardfile.transferTo(new File(BasicInfoBoarduploadsDir + File.separator
									+ instance.getTcSignInfoId() + "_basic_info_board.jpg"));
						}

						/* =============6th image============== */
						if (CodeConductBoardImage != null) {
							byte[] CodeConductBoarddecodeBytes = null;
							File CodeConductBoarduploadsDir = null;
							if (CodeConductBoardImage != null) {
								CodeConductBoarddecodeBytes = Base64.getDecoder().decode(CodeConductBoardImage);
							}

							String CodeConductBoardfileType = MyConstants.detectFileType(CodeConductBoarddecodeBytes);
							if (CodeConductBoardfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile CodeConductBoardfile = MyConstants
									.convertToMultipartFile(CodeConductBoarddecodeBytes, CodeConductBoardfileType);
							if (CodeConductBoardfile != null) {
								CodeConductBoarduploadsDir = new File(MyConstants.UPLOAD_CODE_CONDUCT);
								if (!CodeConductBoarduploadsDir.exists()) {
									CodeConductBoarduploadsDir.mkdir();
								}
							}

							CodeConductBoardfile.transferTo(new File(CodeConductBoarduploadsDir + File.separator
									+ instance.getTcSignInfoId() + "_code_conduct_board.jpg"));
						}

						/* ===========7th image=========== */
						if (StudentAttendanceEntitlementBoardImage != null) {
							byte[] StudentAttendanceEntitlementBoarddecodeBytes = null;
							File StudentAttendanceEntitlementBoarduploadsDir = null;
							if (StudentAttendanceEntitlementBoardImage != null) {
								StudentAttendanceEntitlementBoarddecodeBytes = Base64.getDecoder()
										.decode(StudentAttendanceEntitlementBoardImage);
							}

							String StudentAttendanceEntitlementBoardfileType = MyConstants
									.detectFileType(StudentAttendanceEntitlementBoarddecodeBytes);
							if (StudentAttendanceEntitlementBoardfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile StudentAttendanceEntitlementBoardfile = MyConstants.convertToMultipartFile(
									StudentAttendanceEntitlementBoarddecodeBytes,
									StudentAttendanceEntitlementBoardfileType);
							if (StudentAttendanceEntitlementBoardfile != null) {
								StudentAttendanceEntitlementBoarduploadsDir = new File(
										MyConstants.UPLOAD_STUDENT_ATTENDANCE_ENTITLEMENT);
								if (!StudentAttendanceEntitlementBoarduploadsDir.exists()) {
									StudentAttendanceEntitlementBoarduploadsDir.mkdir();
								}
							}

							StudentAttendanceEntitlementBoardfile
									.transferTo(new File(StudentAttendanceEntitlementBoarduploadsDir + File.separator
											+ instance.getTcSignInfoId()
											+ "_student_attendance_entitlement_board.jpg"));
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

	@Transactional
	public Response<Map<String, Object>> insertTcCommonEquipment(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String loginId = req.getLoginId();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		int trainingCenterId = Integer.parseInt(req.getTcId());

		String EcPowerBackupImage = req.getEcPowerBackupImage();
		String BiometricDeviceInstallImage = req.getBiometricDeviceInstallImage();
		String CctvMonitorInstallImage = req.getCctvMonitorInstallImage();
		String DocumentStorageSecuringImage = req.getDocumentStorageSecuringImage();
		String PrinterScannerImage = req.getPrinterScannerlImage();
		String DigitalCameraImage = req.getDigitalCameraImage();
		String GrievanceRegisterImage = req.getGrievanceRegisterImage();
		String MinimumEquipmentImage = req.getMinimumEquipmentImage();
		String DirectionBoardsImage = req.getDirectionBoardsImage();
		try {
			if (appStatusFlag) {

				if (trainingCenterId != 0) {
					TrainingCenterCommonEquipment instance = tcCmnEqpRepo.getCommonEquipmentInstance(trainingCenterId,
							req.getSanctionOrder());

					if (instance == null) {
						TrainingCenterCommonEquipment obj = new TrainingCenterCommonEquipment();
						obj.setTcId(trainingCenterId);
						obj.setSanctionOrder(req.getSanctionOrder());
						obj.setImeiNo(req.getImeiNo());
						obj.setOrgId(logvo.getOrgId());
						obj.setHrId(Integer.parseInt(logvo.getHrId()));
						obj.setEntityCode(logvo.getEntityCode());
						obj.setCreatedBy(loginId);
						obj.setCreatedOn(currentTimestamp);
						obj.setSectionNo(5);
						obj.setEcPowerBackup(req.getEcPowerBackup());

						if (EcPowerBackupImage != null) {
							obj.setEcPowerBackupImage("_ec_power_backup.jpg");
						}

						obj.setBiometricDeviceInstall(req.getBiometricDeviceInstall());

						if (BiometricDeviceInstallImage != null) {
							obj.setBiometricDeviceInstallImage("_biometric_device_install.jpg");
						}

						obj.setCctvMonitorInstall(req.getCctvMonitorInstall());

						if (CctvMonitorInstallImage != null) {
							obj.setCctvMonitorInstallImage("_cctv_monitor_install.jpg");
						}

						obj.setDocumentStorageSecuring(req.getDocumentStorageSecuring());

						if (DocumentStorageSecuringImage != null) {
							obj.setDocumentStorageSecuringImage("_document_storage_securing.jpg");
						}

						obj.setPrinterScanner(Integer.parseInt(req.getPrinterScanner()));

						if (PrinterScannerImage != null) {
							obj.setPrinterScannerlImage("_printer_scanner.jpg");
						}

						obj.setDigitalCamera(Integer.parseInt(req.getDigitalCamera()));

						if (DigitalCameraImage != null) {
							obj.setDigitalCameraImage("_digital_camera.jpg");
						}

						obj.setGrievanceRegister(req.getGrievanceRegister());

						if (GrievanceRegisterImage != null) {
							obj.setGrievanceRegisterImage("_grievance_register.jpg");
						}

						obj.setMinimumEquipment(req.getMinimumEquipment());

						if (MinimumEquipmentImage != null) {
							obj.setMinimumEquipmentImage("_minimum_equipment.jpg");
						}

						obj.setDirectionBoards(req.getDirectionBoards());

						if (DirectionBoardsImage != null) {
							obj.setDirectionBoardsImage("_direction_boards.jpg");
						}

						TrainingCenterCommonEquipment objEntity = (TrainingCenterCommonEquipment) tcCmnEqpRepo
								.save(obj);

						/* ===========1st image=========== */

						if (EcPowerBackupImage != null) {
							byte[] EcPowerBackupdecodeBytes = null;
							File EcPowerBackupuploadsDir = null;
							if (EcPowerBackupImage != null) {
								EcPowerBackupdecodeBytes = Base64.getDecoder().decode(EcPowerBackupImage);
							}

							String EcPowerBackupfileType = MyConstants.detectFileType(EcPowerBackupdecodeBytes);
							if (EcPowerBackupfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile EcPowerBackupfile = MyConstants
									.convertToMultipartFile(EcPowerBackupdecodeBytes, EcPowerBackupfileType);
							if (EcPowerBackupfile != null) {
								EcPowerBackupuploadsDir = new File(MyConstants.UPLOAD_POWER_BACKUP);
								if (!EcPowerBackupuploadsDir.exists()) {
									EcPowerBackupuploadsDir.mkdir();
								}
							}

							EcPowerBackupfile.transferTo(new File(EcPowerBackupuploadsDir + File.separator
									+ objEntity.getTcCommonEquipmentId() + "_ec_power_backup.jpg"));
						}

						/* =============2nd image============== */

						if (BiometricDeviceInstallImage != null) {
							byte[] BiometricDeviceInstalldecodeBytes = null;
							File BiometricDeviceInstalluploadsDir = null;
							if (BiometricDeviceInstallImage != null) {
								BiometricDeviceInstalldecodeBytes = Base64.getDecoder()
										.decode(BiometricDeviceInstallImage);
							}

							String BiometricDeviceInstallfileType = MyConstants
									.detectFileType(BiometricDeviceInstalldecodeBytes);
							if (BiometricDeviceInstallfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile BiometricDeviceInstallfile = MyConstants.convertToMultipartFile(
									BiometricDeviceInstalldecodeBytes, BiometricDeviceInstallfileType);
							if (BiometricDeviceInstallfile != null) {
								BiometricDeviceInstalluploadsDir = new File(MyConstants.UPLOAD_BIOMATRIC_DEVICE);
								if (!BiometricDeviceInstalluploadsDir.exists()) {
									BiometricDeviceInstalluploadsDir.mkdir();
								}
							}

							BiometricDeviceInstallfile
									.transferTo(new File(BiometricDeviceInstalluploadsDir + File.separator
											+ objEntity.getTcCommonEquipmentId() + "_biometric_device_install.jpg"));
						}

						/* ===========3rd image=========== */

						if (CctvMonitorInstallImage != null) {
							byte[] CctvMonitorInstalldecodeBytes = null;
							File CctvMonitorInstalluploadsDir = null;
							if (CctvMonitorInstallImage != null) {
								CctvMonitorInstalldecodeBytes = Base64.getDecoder().decode(CctvMonitorInstallImage);
							}

							String CctvMonitorInstallfileType = MyConstants
									.detectFileType(CctvMonitorInstalldecodeBytes);
							if (CctvMonitorInstallfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile CctvMonitorInstallfile = MyConstants
									.convertToMultipartFile(CctvMonitorInstalldecodeBytes, CctvMonitorInstallfileType);
							if (CctvMonitorInstallfile != null) {
								CctvMonitorInstalluploadsDir = new File(MyConstants.UPLOAD_CCTV_MONITOR);
								if (!CctvMonitorInstalluploadsDir.exists()) {
									CctvMonitorInstalluploadsDir.mkdir();
								}
							}

							CctvMonitorInstallfile.transferTo(new File(CctvMonitorInstalluploadsDir + File.separator
									+ objEntity.getTcCommonEquipmentId() + "_cctv_monitor_install.jpg"));
						}

						/* =============4th image============== */

						if (DocumentStorageSecuringImage != null) {
							byte[] DocumentStorageSecuringdecodeBytes = null;
							File DocumentStorageSecuringuploadsDir = null;
							if (DocumentStorageSecuringImage != null) {
								DocumentStorageSecuringdecodeBytes = Base64.getDecoder()
										.decode(DocumentStorageSecuringImage);
							}

							String DocumentStorageSecuringfileType = MyConstants
									.detectFileType(DocumentStorageSecuringdecodeBytes);
							if (DocumentStorageSecuringfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile DocumentStorageSecuringfile = MyConstants.convertToMultipartFile(
									DocumentStorageSecuringdecodeBytes, DocumentStorageSecuringfileType);
							if (DocumentStorageSecuringfile != null) {
								DocumentStorageSecuringuploadsDir = new File(MyConstants.UPLOAD_DOCUMENT_STORAGE);
								if (!DocumentStorageSecuringuploadsDir.exists()) {
									DocumentStorageSecuringuploadsDir.mkdir();
								}
							}

							DocumentStorageSecuringfile
									.transferTo(new File(DocumentStorageSecuringuploadsDir + File.separator
											+ objEntity.getTcCommonEquipmentId() + "_document_storage_securing.jpg"));
						}

						/* ===========5th image=========== */

						if (PrinterScannerImage != null) {
							byte[] PrinterScannerdecodeBytes = null;
							File PrinterScanneruploadsDir = null;
							if (PrinterScannerImage != null) {
								PrinterScannerdecodeBytes = Base64.getDecoder().decode(PrinterScannerImage);
							}

							String PrinterScannerfileType = MyConstants.detectFileType(PrinterScannerdecodeBytes);
							if (PrinterScannerfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile PrinterScannerfile = MyConstants
									.convertToMultipartFile(PrinterScannerdecodeBytes, PrinterScannerfileType);
							if (PrinterScannerfile != null) {
								PrinterScanneruploadsDir = new File(MyConstants.UPLOAD_PRINTER_SCANNER);
								if (!PrinterScanneruploadsDir.exists()) {
									PrinterScanneruploadsDir.mkdir();
								}
							}

							PrinterScannerfile.transferTo(new File(PrinterScanneruploadsDir + File.separator
									+ objEntity.getTcCommonEquipmentId() + "_printer_scanner.jpg"));
						}

						/* =============6th image============== */

						if (DigitalCameraImage != null) {
							byte[] DigitalCameradecodeBytes = null;
							File DigitalCamerauploadsDir = null;
							if (DigitalCameraImage != null) {
								DigitalCameradecodeBytes = Base64.getDecoder().decode(DigitalCameraImage);
							}

							String DigitalCamerafileType = MyConstants.detectFileType(DigitalCameradecodeBytes);
							if (DigitalCamerafileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile DigitalCamerafile = MyConstants
									.convertToMultipartFile(DigitalCameradecodeBytes, DigitalCamerafileType);
							if (DigitalCamerafile != null) {
								DigitalCamerauploadsDir = new File(MyConstants.UPLOAD_DIGITAL_CAMERA);
								if (!DigitalCamerauploadsDir.exists()) {
									DigitalCamerauploadsDir.mkdir();
								}
							}

							DigitalCamerafile.transferTo(new File(DigitalCamerauploadsDir + File.separator
									+ objEntity.getTcCommonEquipmentId() + "_digital_camera.jpg"));
						}

						/* ===========7th image=========== */

						if (GrievanceRegisterImage != null) {
							byte[] GrievanceRegisterdecodeBytes = null;
							File GrievanceRegisteruploadsDir = null;
							if (GrievanceRegisterImage != null) {
								GrievanceRegisterdecodeBytes = Base64.getDecoder().decode(GrievanceRegisterImage);
							}

							String GrievanceRegisterfileType = MyConstants.detectFileType(GrievanceRegisterdecodeBytes);
							if (GrievanceRegisterfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile GrievanceRegisterfile = MyConstants
									.convertToMultipartFile(GrievanceRegisterdecodeBytes, GrievanceRegisterfileType);
							if (GrievanceRegisterfile != null) {
								GrievanceRegisteruploadsDir = new File(MyConstants.UPLOAD_GRIEVANCE_REGISTER);
								if (!GrievanceRegisteruploadsDir.exists()) {
									GrievanceRegisteruploadsDir.mkdir();
								}
							}

							GrievanceRegisterfile.transferTo(new File(GrievanceRegisteruploadsDir + File.separator
									+ objEntity.getTcCommonEquipmentId() + "_grievance_register.jpg"));
						}

						/* =============8th image============== */

						if (MinimumEquipmentImage != null) {
							byte[] MinimumEquipmentdecodeBytes = null;
							File MinimumEquipmentuploadsDir = null;
							if (MinimumEquipmentImage != null) {
								MinimumEquipmentdecodeBytes = Base64.getDecoder().decode(MinimumEquipmentImage);
							}

							String MinimumEquipmentfileType = MyConstants.detectFileType(MinimumEquipmentdecodeBytes);
							if (MinimumEquipmentfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile MinimumEquipmentfile = MyConstants
									.convertToMultipartFile(MinimumEquipmentdecodeBytes, MinimumEquipmentfileType);
							if (MinimumEquipmentfile != null) {
								MinimumEquipmentuploadsDir = new File(MyConstants.UPLOAD_MINIMUM_EQUIPMENT);
								if (!MinimumEquipmentuploadsDir.exists()) {
									MinimumEquipmentuploadsDir.mkdir();
								}
							}

							MinimumEquipmentfile.transferTo(new File(MinimumEquipmentuploadsDir + File.separator
									+ objEntity.getTcCommonEquipmentId() + "_minimum_equipment.jpg"));
						}

						/* ===========9th image=========== */

						if (DirectionBoardsImage != null) {
							byte[] DirectionBoardsdecodeBytes = null;
							File DirectionBoardsuploadsDir = null;
							if (DirectionBoardsImage != null) {
								DirectionBoardsdecodeBytes = Base64.getDecoder().decode(DirectionBoardsImage);
							}

							String DirectionBoardsfileType = MyConstants.detectFileType(DirectionBoardsdecodeBytes);
							if (DirectionBoardsfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile DirectionBoardsfile = MyConstants
									.convertToMultipartFile(DirectionBoardsdecodeBytes, DirectionBoardsfileType);
							if (DirectionBoardsfile != null) {
								DirectionBoardsuploadsDir = new File(MyConstants.UPLOAD_DIRECTION_BOARD);
								if (!DirectionBoardsuploadsDir.exists()) {
									DirectionBoardsuploadsDir.mkdir();
								}
							}

							DirectionBoardsfile.transferTo(new File(DirectionBoardsuploadsDir + File.separator
									+ objEntity.getTcCommonEquipmentId() + "_direction_boards.jpg"));
						}

					} else {

						instance.setImeiNo(req.getImeiNo());
						instance.setUpdatedBy(loginId);
						instance.setUpdatedOn(currentTimestamp);
						instance.setEcPowerBackup(req.getEcPowerBackup());

						if (EcPowerBackupImage != null) {
							instance.setEcPowerBackupImage("_ec_power_backup.jpg");
						}

						instance.setBiometricDeviceInstall(req.getBiometricDeviceInstall());

						if (BiometricDeviceInstallImage != null) {
							instance.setBiometricDeviceInstallImage("_biometric_device_install.jpg");
						}

						instance.setCctvMonitorInstall(req.getCctvMonitorInstall());

						if (CctvMonitorInstallImage != null) {
							instance.setCctvMonitorInstallImage("_cctv_monitor_install.jpg");
						}

						instance.setDocumentStorageSecuring(req.getDocumentStorageSecuring());

						if (DocumentStorageSecuringImage != null) {
							instance.setDocumentStorageSecuringImage("_document_storage_securing.jpg");
						}

						instance.setPrinterScanner(Integer.parseInt(req.getPrinterScanner()));

						if (PrinterScannerImage != null) {
							instance.setPrinterScannerlImage("_printer_scanner.jpg");
						}

						instance.setDigitalCamera(Integer.parseInt(req.getDigitalCamera()));

						if (DigitalCameraImage != null) {
							instance.setDigitalCameraImage("_digital_camera.jpg");
						}

						instance.setGrievanceRegister(req.getGrievanceRegister());

						if (GrievanceRegisterImage != null) {
							instance.setGrievanceRegisterImage("_grievance_register.jpg");
						}

						instance.setMinimumEquipment(req.getMinimumEquipment());

						if (MinimumEquipmentImage != null) {
							instance.setMinimumEquipmentImage("_minimum_equipment.jpg");
						}

						instance.setDirectionBoards(req.getDirectionBoards());

						if (DirectionBoardsImage != null) {
							instance.setDirectionBoardsImage("_direction_boards.jpg");
						}

						tcCmnEqpRepo.save(instance);

						/* ===========1st image=========== */
						if (EcPowerBackupImage != null) {
							byte[] EcPowerBackupdecodeBytes = null;
							File EcPowerBackupuploadsDir = null;
							if (EcPowerBackupImage != null) {
								EcPowerBackupdecodeBytes = Base64.getDecoder().decode(EcPowerBackupImage);
							}

							String EcPowerBackupfileType = MyConstants.detectFileType(EcPowerBackupdecodeBytes);
							if (EcPowerBackupfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile EcPowerBackupfile = MyConstants
									.convertToMultipartFile(EcPowerBackupdecodeBytes, EcPowerBackupfileType);
							if (EcPowerBackupfile != null) {
								EcPowerBackupuploadsDir = new File(MyConstants.UPLOAD_POWER_BACKUP);
								if (!EcPowerBackupuploadsDir.exists()) {
									EcPowerBackupuploadsDir.mkdir();
								}
							}

							EcPowerBackupfile.transferTo(new File(EcPowerBackupuploadsDir + File.separator
									+ instance.getTcCommonEquipmentId() + "_ec_power_backup.jpg"));
						}

						/* =============2nd image============== */
						if (BiometricDeviceInstallImage != null) {
							byte[] BiometricDeviceInstalldecodeBytes = null;
							File BiometricDeviceInstalluploadsDir = null;
							if (BiometricDeviceInstallImage != null) {
								BiometricDeviceInstalldecodeBytes = Base64.getDecoder()
										.decode(BiometricDeviceInstallImage);
							}

							String BiometricDeviceInstallfileType = MyConstants
									.detectFileType(BiometricDeviceInstalldecodeBytes);
							if (BiometricDeviceInstallfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile BiometricDeviceInstallfile = MyConstants.convertToMultipartFile(
									BiometricDeviceInstalldecodeBytes, BiometricDeviceInstallfileType);
							if (BiometricDeviceInstallfile != null) {
								BiometricDeviceInstalluploadsDir = new File(MyConstants.UPLOAD_BIOMATRIC_DEVICE);
								if (!BiometricDeviceInstalluploadsDir.exists()) {
									BiometricDeviceInstalluploadsDir.mkdir();
								}
							}

							BiometricDeviceInstallfile
									.transferTo(new File(BiometricDeviceInstalluploadsDir + File.separator
											+ instance.getTcCommonEquipmentId() + "_biometric_device_install.jpg"));
						}

						/* ===========3rd image=========== */
						if (CctvMonitorInstallImage != null) {
							byte[] CctvMonitorInstalldecodeBytes = null;
							File CctvMonitorInstalluploadsDir = null;
							if (CctvMonitorInstallImage != null) {
								CctvMonitorInstalldecodeBytes = Base64.getDecoder().decode(CctvMonitorInstallImage);
							}

							String CctvMonitorInstallfileType = MyConstants
									.detectFileType(CctvMonitorInstalldecodeBytes);
							if (CctvMonitorInstallfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile CctvMonitorInstallfile = MyConstants
									.convertToMultipartFile(CctvMonitorInstalldecodeBytes, CctvMonitorInstallfileType);
							if (CctvMonitorInstallfile != null) {
								CctvMonitorInstalluploadsDir = new File(MyConstants.UPLOAD_CCTV_MONITOR);
								if (!CctvMonitorInstalluploadsDir.exists()) {
									CctvMonitorInstalluploadsDir.mkdir();
								}
							}

							CctvMonitorInstallfile.transferTo(new File(CctvMonitorInstalluploadsDir + File.separator
									+ instance.getTcCommonEquipmentId() + "_cctv_monitor_install.jpg"));
						}

						/* =============4th image============== */
						if (DocumentStorageSecuringImage != null) {
							byte[] DocumentStorageSecuringdecodeBytes = null;
							File DocumentStorageSecuringuploadsDir = null;
							if (DocumentStorageSecuringImage != null) {
								DocumentStorageSecuringdecodeBytes = Base64.getDecoder()
										.decode(DocumentStorageSecuringImage);
							}

							String DocumentStorageSecuringfileType = MyConstants
									.detectFileType(DocumentStorageSecuringdecodeBytes);
							if (DocumentStorageSecuringfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile DocumentStorageSecuringfile = MyConstants.convertToMultipartFile(
									DocumentStorageSecuringdecodeBytes, DocumentStorageSecuringfileType);
							if (DocumentStorageSecuringfile != null) {
								DocumentStorageSecuringuploadsDir = new File(MyConstants.UPLOAD_DOCUMENT_STORAGE);
								if (!DocumentStorageSecuringuploadsDir.exists()) {
									DocumentStorageSecuringuploadsDir.mkdir();
								}
							}

							DocumentStorageSecuringfile
									.transferTo(new File(DocumentStorageSecuringuploadsDir + File.separator
											+ instance.getTcCommonEquipmentId() + "_document_storage_securing.jpg"));
						}

						/* ===========5th image=========== */
						if (PrinterScannerImage != null) {
							byte[] PrinterScannerdecodeBytes = null;
							File PrinterScanneruploadsDir = null;
							if (PrinterScannerImage != null) {
								PrinterScannerdecodeBytes = Base64.getDecoder().decode(PrinterScannerImage);
							}

							String PrinterScannerfileType = MyConstants.detectFileType(PrinterScannerdecodeBytes);
							if (PrinterScannerfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile PrinterScannerfile = MyConstants
									.convertToMultipartFile(PrinterScannerdecodeBytes, PrinterScannerfileType);
							if (PrinterScannerfile != null) {
								PrinterScanneruploadsDir = new File(MyConstants.UPLOAD_PRINTER_SCANNER);
								if (!PrinterScanneruploadsDir.exists()) {
									PrinterScanneruploadsDir.mkdir();
								}
							}

							PrinterScannerfile.transferTo(new File(PrinterScanneruploadsDir + File.separator
									+ instance.getTcCommonEquipmentId() + "_printer_scanner.jpg"));
						}

						/* =============6th image============== */
						if (DigitalCameraImage != null) {
							byte[] DigitalCameradecodeBytes = null;
							File DigitalCamerauploadsDir = null;
							if (DigitalCameraImage != null) {
								DigitalCameradecodeBytes = Base64.getDecoder().decode(DigitalCameraImage);
							}

							String DigitalCamerafileType = MyConstants.detectFileType(DigitalCameradecodeBytes);
							if (DigitalCamerafileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile DigitalCamerafile = MyConstants
									.convertToMultipartFile(DigitalCameradecodeBytes, DigitalCamerafileType);
							if (DigitalCamerafile != null) {
								DigitalCamerauploadsDir = new File(MyConstants.UPLOAD_DIGITAL_CAMERA);
								if (!DigitalCamerauploadsDir.exists()) {
									DigitalCamerauploadsDir.mkdir();
								}
							}

							DigitalCamerafile.transferTo(new File(DigitalCamerauploadsDir + File.separator
									+ instance.getTcCommonEquipmentId() + "_digital_camera.jpg"));
						}

						/* ===========7th image=========== */
						if (GrievanceRegisterImage != null) {
							byte[] GrievanceRegisterdecodeBytes = null;
							File GrievanceRegisteruploadsDir = null;
							if (GrievanceRegisterImage != null) {
								GrievanceRegisterdecodeBytes = Base64.getDecoder().decode(GrievanceRegisterImage);
							}

							String GrievanceRegisterfileType = MyConstants.detectFileType(GrievanceRegisterdecodeBytes);
							if (GrievanceRegisterfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile GrievanceRegisterfile = MyConstants
									.convertToMultipartFile(GrievanceRegisterdecodeBytes, GrievanceRegisterfileType);
							if (GrievanceRegisterfile != null) {
								GrievanceRegisteruploadsDir = new File(MyConstants.UPLOAD_GRIEVANCE_REGISTER);
								if (!GrievanceRegisteruploadsDir.exists()) {
									GrievanceRegisteruploadsDir.mkdir();
								}
							}

							GrievanceRegisterfile.transferTo(new File(GrievanceRegisteruploadsDir + File.separator
									+ instance.getTcCommonEquipmentId() + "_grievance_register.jpg"));
						}

						/* =============8th image============== */
						if (MinimumEquipmentImage != null) {
							byte[] MinimumEquipmentdecodeBytes = null;
							File MinimumEquipmentuploadsDir = null;
							if (MinimumEquipmentImage != null) {
								MinimumEquipmentdecodeBytes = Base64.getDecoder().decode(MinimumEquipmentImage);
							}

							String MinimumEquipmentfileType = MyConstants.detectFileType(MinimumEquipmentdecodeBytes);
							if (MinimumEquipmentfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile MinimumEquipmentfile = MyConstants
									.convertToMultipartFile(MinimumEquipmentdecodeBytes, MinimumEquipmentfileType);
							if (MinimumEquipmentfile != null) {
								MinimumEquipmentuploadsDir = new File(MyConstants.UPLOAD_MINIMUM_EQUIPMENT);
								if (!MinimumEquipmentuploadsDir.exists()) {
									MinimumEquipmentuploadsDir.mkdir();
								}
							}

							MinimumEquipmentfile.transferTo(new File(MinimumEquipmentuploadsDir + File.separator
									+ instance.getTcCommonEquipmentId() + "_minimum_equipment.jpg"));
						}

						/* ===========9th image=========== */
						if (DirectionBoardsImage != null) {
							byte[] DirectionBoardsdecodeBytes = null;
							File DirectionBoardsuploadsDir = null;
							if (DirectionBoardsImage != null) {
								DirectionBoardsdecodeBytes = Base64.getDecoder().decode(DirectionBoardsImage);
							}

							String DirectionBoardsfileType = MyConstants.detectFileType(DirectionBoardsdecodeBytes);
							if (DirectionBoardsfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile DirectionBoardsfile = MyConstants
									.convertToMultipartFile(DirectionBoardsdecodeBytes, DirectionBoardsfileType);
							if (DirectionBoardsfile != null) {
								DirectionBoardsuploadsDir = new File(MyConstants.UPLOAD_DIRECTION_BOARD);
								if (!DirectionBoardsuploadsDir.exists()) {
									DirectionBoardsuploadsDir.mkdir();
								}
							}

							DirectionBoardsfile.transferTo(new File(DirectionBoardsuploadsDir + File.separator
									+ instance.getTcCommonEquipmentId() + "_direction_boards.jpg"));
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

	@Transactional
	public Response<Map<String, Object>> insertTcBasicInfo(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String loginId = req.getLoginId();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		int trainingCenterId = Integer.parseInt(req.getTcId());
		try {
			if (appStatusFlag) {

				if (trainingCenterId != 0) {
					TrainingCenterBasicInformation instance = tcBscInfoRepo
							.getBasicInformationInstance(trainingCenterId, req.getSanctionOrder());
					if (instance == null) {
						TrainingCenterBasicInformation obj = new TrainingCenterBasicInformation();

						obj.setTcId(trainingCenterId);
						obj.setSanctionOrder(req.getSanctionOrder());
						obj.setImeiNo(req.getImeiNo());
						obj.setOrgId(logvo.getOrgId());
						obj.setHrId(Integer.parseInt(logvo.getHrId()));
						obj.setEntityCode(logvo.getEntityCode());
						obj.setCreatedBy(loginId);
						obj.setCreatedOn(currentTimestamp);
						obj.setSectionNo(6);
						obj.setDistanceBus(req.getDistanceBus());
						obj.setDistanceAuto(req.getDistanceAuto());
						obj.setDistanceRailway(req.getDistanceRailway());
						obj.setLatitude(req.getLatitude());
						obj.setLongitude(req.getLongitude());
						obj.setGeoAddress(req.getGeoAddress());

						tcBscInfoRepo.save(obj);

					} else {

						instance.setImeiNo(req.getImeiNo());
						instance.setUpdatedBy(loginId);
						instance.setUpdatedOn(currentTimestamp);
						instance.setDistanceBus(req.getDistanceBus());
						instance.setDistanceAuto(req.getDistanceAuto());
						instance.setDistanceRailway(req.getDistanceRailway());
						instance.setLatitude(req.getLatitude());
						instance.setLongitude(req.getLongitude());
						instance.setGeoAddress(req.getGeoAddress());

						tcBscInfoRepo.save(instance);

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

	@Transactional
	public Response<Map<String, Object>> insertTcAvailabilitySupportInfra(TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String loginId = req.getLoginId();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		int trainingCenterId = Integer.parseInt(req.getTcId());

		String DrinkingWaterImage = req.getDrinkingWaterImage();
		String FireFightingEquipmentImage = req.getFireFightingEquipmentImage();
		String FirstAidKitImage = req.getFirstAidKitImage();
		try {
			if (appStatusFlag) {

				if (trainingCenterId != 0) {
					TcAvailabilitySupportInfrasructure instance = tcSuppInfraRepo
							.getAvailabilitySupportInfrasructureInstance(trainingCenterId);

					if (instance == null) {
						TcAvailabilitySupportInfrasructure obj = new TcAvailabilitySupportInfrasructure();

						obj.setTcId(trainingCenterId);
						obj.setSanctionOrder(req.getSanctionOrder());
						obj.setImeiNo(req.getImeiNo());
						obj.setOrgId(logvo.getOrgId());
						obj.setHrId(Integer.parseInt(logvo.getHrId()));
						obj.setEntityCode(logvo.getEntityCode());
						obj.setCreatedBy(loginId);
						obj.setCreatedOn(currentTimestamp);
						obj.setSectionNo(7);
						obj.setDrinkingWater(req.getDrinkingWater());

						if (DrinkingWaterImage != null) {
							obj.setDrinkingWaterImage("_drinking_water.jpg");
						}

						obj.setFireFightingEquipment(req.getFireFightingEquipment());

						if (FireFightingEquipmentImage != null) {
							obj.setFireFightingEquipmentImage("_fire_fighting_equipment.jpg");
						}

						obj.setFirstAidKit(req.getFirstAidKit());

						if (FirstAidKitImage != null) {
							obj.setFirstAidKitImage("_first_aid_kit.jpg");
						}

						TcAvailabilitySupportInfrasructure objEntity = (TcAvailabilitySupportInfrasructure) tcSuppInfraRepo
								.save(obj);

						/* ===========1st image=========== */

						if (DrinkingWaterImage != null) {
							byte[] DrinkingWaterdecodeBytes = null;
							File DrinkingWateruploadsDir = null;
							if (DrinkingWaterImage != null) {
								DrinkingWaterdecodeBytes = Base64.getDecoder().decode(DrinkingWaterImage);
							}

							String DrinkingWaterfileType = MyConstants.detectFileType(DrinkingWaterdecodeBytes);
							if (DrinkingWaterfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile DrinkingWaterfile = MyConstants
									.convertToMultipartFile(DrinkingWaterdecodeBytes, DrinkingWaterfileType);
							if (DrinkingWaterfile != null) {
								DrinkingWateruploadsDir = new File(MyConstants.UPLOAD_DRINKING_WATER);
								if (!DrinkingWateruploadsDir.exists()) {
									DrinkingWateruploadsDir.mkdir();
								}
							}

							DrinkingWaterfile.transferTo(new File(DrinkingWateruploadsDir + File.separator
									+ objEntity.getTcSupportInfraId() + "_drinking_water.jpg"));
						}

						/* =============2nd image============== */

						if (FireFightingEquipmentImage != null) {
							byte[] FireFightingEquipmentdecodeBytes = null;
							File FireFightingEquipmentuploadsDir = null;
							if (FireFightingEquipmentImage != null) {
								FireFightingEquipmentdecodeBytes = Base64.getDecoder()
										.decode(FireFightingEquipmentImage);
							}

							String FireFightingEquipmentfileType = MyConstants
									.detectFileType(FireFightingEquipmentdecodeBytes);
							if (FireFightingEquipmentfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile FireFightingEquipmentfile = MyConstants.convertToMultipartFile(
									FireFightingEquipmentdecodeBytes, FireFightingEquipmentfileType);
							if (FireFightingEquipmentfile != null) {
								FireFightingEquipmentuploadsDir = new File(MyConstants.UPLOAD_FIRE_FIGHTING_EQUIPMENT);
								if (!FireFightingEquipmentuploadsDir.exists()) {
									FireFightingEquipmentuploadsDir.mkdir();
								}
							}

							FireFightingEquipmentfile
									.transferTo(new File(FireFightingEquipmentuploadsDir + File.separator
											+ objEntity.getTcSupportInfraId() + "_fire_fighting_equipment.jpg"));
						}

						/* ===========3rd image=========== */

						if (FirstAidKitImage != null) {
							byte[] FirstAidKitdecodeBytes = null;
							File FirstAidKituploadsDir = null;
							if (FirstAidKitImage != null) {
								FirstAidKitdecodeBytes = Base64.getDecoder().decode(FirstAidKitImage);
							}

							String FirstAidKitfileType = MyConstants.detectFileType(FirstAidKitdecodeBytes);
							if (FirstAidKitfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile FirstAidKitfile = MyConstants.convertToMultipartFile(FirstAidKitdecodeBytes,
									FirstAidKitfileType);
							if (FirstAidKitfile != null) {
								FirstAidKituploadsDir = new File(MyConstants.UPLOAD_FIRST_AID_KIT);
								if (!FirstAidKituploadsDir.exists()) {
									FirstAidKituploadsDir.mkdir();
								}
							}

							FirstAidKitfile.transferTo(new File(FirstAidKituploadsDir + File.separator
									+ objEntity.getTcSupportInfraId() + "_first_aid_kit.jpg"));
						}

					} else {

						instance.setImeiNo(req.getImeiNo());
						instance.setUpdatedBy(loginId);
						instance.setUpdatedOn(currentTimestamp);
						instance.setDrinkingWater(req.getDrinkingWater());

						if (DrinkingWaterImage != null) {
							instance.setDrinkingWaterImage("_drinking_water.jpg");
						}

						instance.setFireFightingEquipment(req.getFireFightingEquipment());

						if (FireFightingEquipmentImage != null) {
							instance.setFireFightingEquipmentImage("_fire_fighting_equipment.jpg");
						}

						instance.setFirstAidKit(req.getFirstAidKit());

						if (FirstAidKitImage != null) {
							instance.setFirstAidKitImage("_first_aid_kit.jpg");
						}
						tcSuppInfraRepo.save(instance);

						/* ===========1st image=========== */
						if (DrinkingWaterImage != null) {
							byte[] DrinkingWaterdecodeBytes = null;
							File DrinkingWateruploadsDir = null;
							if (DrinkingWaterImage != null) {
								DrinkingWaterdecodeBytes = Base64.getDecoder().decode(DrinkingWaterImage);
							}

							String DrinkingWaterfileType = MyConstants.detectFileType(DrinkingWaterdecodeBytes);
							if (DrinkingWaterfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile DrinkingWaterfile = MyConstants
									.convertToMultipartFile(DrinkingWaterdecodeBytes, DrinkingWaterfileType);
							if (DrinkingWaterfile != null) {
								DrinkingWateruploadsDir = new File(MyConstants.UPLOAD_DRINKING_WATER);
								if (!DrinkingWateruploadsDir.exists()) {
									DrinkingWateruploadsDir.mkdir();
								}
							}

							DrinkingWaterfile.transferTo(new File(DrinkingWateruploadsDir + File.separator
									+ instance.getTcSupportInfraId() + "_drinking_water.jpg"));
						}

						/* =============2nd image============== */
						if (FireFightingEquipmentImage != null) {
							byte[] FireFightingEquipmentdecodeBytes = null;
							File FireFightingEquipmentuploadsDir = null;
							if (FireFightingEquipmentImage != null) {
								FireFightingEquipmentdecodeBytes = Base64.getDecoder()
										.decode(FireFightingEquipmentImage);
							}

							String FireFightingEquipmentfileType = MyConstants
									.detectFileType(FireFightingEquipmentdecodeBytes);
							if (FireFightingEquipmentfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile FireFightingEquipmentfile = MyConstants.convertToMultipartFile(
									FireFightingEquipmentdecodeBytes, FireFightingEquipmentfileType);
							if (FireFightingEquipmentfile != null) {
								FireFightingEquipmentuploadsDir = new File(MyConstants.UPLOAD_FIRE_FIGHTING_EQUIPMENT);
								if (!FireFightingEquipmentuploadsDir.exists()) {
									FireFightingEquipmentuploadsDir.mkdir();
								}
							}

							FireFightingEquipmentfile
									.transferTo(new File(FireFightingEquipmentuploadsDir + File.separator
											+ instance.getTcSupportInfraId() + "_fire_fighting_equipment.jpg"));
						}

						/* ===========3rd image=========== */
						if (FirstAidKitImage != null) {
							byte[] FirstAidKitdecodeBytes = null;
							File FirstAidKituploadsDir = null;
							if (FirstAidKitImage != null) {
								FirstAidKitdecodeBytes = Base64.getDecoder().decode(FirstAidKitImage);
							}

							String FirstAidKitfileType = MyConstants.detectFileType(FirstAidKitdecodeBytes);
							if (FirstAidKitfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile FirstAidKitfile = MyConstants.convertToMultipartFile(FirstAidKitdecodeBytes,
									FirstAidKitfileType);
							if (FirstAidKitfile != null) {
								FirstAidKituploadsDir = new File(MyConstants.UPLOAD_FIRST_AID_KIT);
								if (!FirstAidKituploadsDir.exists()) {
									FirstAidKituploadsDir.mkdir();
								}
							}

							FirstAidKitfile.transferTo(new File(FirstAidKituploadsDir + File.separator
									+ instance.getTcSupportInfraId() + "_first_aid_kit.jpg"));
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

	@Transactional
	public Response<Map<String, Object>> insertTcDescriptionOtherAreas(TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String loginId = req.getLoginId();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		int trainingCenterId = Integer.parseInt(req.getTcId());
		String DescProofImage = req.getProofImage();
		String CirculationAreaImage = req.getCirculationAreaImage();
		String OpenSpaceImage = req.getOpenSpaceImage();
		String ParkingSpaceImage = req.getParkingSpaceImage();
		try {
			if (appStatusFlag) {

				if (trainingCenterId != 0) {
					TrainingCenterDescriptionOtherAreas instance = tcDescOtherAreasRepo
							.getDescriptionOtherAreasInstance(trainingCenterId);
					if (instance == null) {

						TrainingCenterDescriptionOtherAreas obj = new TrainingCenterDescriptionOtherAreas();

						obj.setTcId(trainingCenterId);
						obj.setSanctionOrder(req.getSanctionOrder());
						obj.setImeiNo(req.getImeiNo());
						obj.setOrgId(logvo.getOrgId());
						obj.setHrId(Integer.parseInt(logvo.getHrId()));
						obj.setEntityCode(logvo.getEntityCode());
						obj.setCreatedBy(loginId);
						obj.setCreatedOn(currentTimestamp);
						obj.setSectionNo(8);
						obj.setCorridorNo(req.getCorridorNo());
						obj.setLength(Double.parseDouble(req.getLength()));
						obj.setWidth(Double.parseDouble(req.getWidth()));
						obj.setAreas(Double.parseDouble(req.getAreas()));
						obj.setLights(Integer.parseInt(req.getLights()));
						obj.setFans(Integer.parseInt(req.getFans()));

						if (DescProofImage != null) {
							obj.setProofImage("_desc_proof.jpg");
						}

						obj.setCirculationArea(Double.parseDouble(req.getCirculationArea()));
						if (CirculationAreaImage != null) {
							obj.setCirculationAreaImage("_circulation_area.jpg");
						}

						obj.setOpenSpace(req.getOpenSpace());
						if (OpenSpaceImage != null) {
							obj.setOpenSpaceImage("_open_space.jpg");
						}

						obj.setParkingSpace(Integer.parseInt(req.getParkingSpace()));
						if (ParkingSpaceImage != null) {
							obj.setParkingSpaceImage("_parking_space.jpg");
						}

						TrainingCenterDescriptionOtherAreas objEntity = (TrainingCenterDescriptionOtherAreas) tcDescOtherAreasRepo
								.save(obj);

						/* ===========1st image=========== */

						if (DescProofImage != null) {
							byte[] DescProofdecodeBytes = null;
							File DescProofuploadsDir = null;
							if (DescProofImage != null) {
								DescProofdecodeBytes = Base64.getDecoder().decode(DescProofImage);
							}

							String DescProoffileType = MyConstants.detectFileType(DescProofdecodeBytes);
							if (DescProoffileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile DescProoffile = MyConstants.convertToMultipartFile(DescProofdecodeBytes,
									DescProoffileType);
							if (DescProoffile != null) {
								DescProofuploadsDir = new File(MyConstants.UPLOAD_DESC_PROOF);
								if (!DescProofuploadsDir.exists()) {
									DescProofuploadsDir.mkdir();
								}
							}

							DescProoffile.transferTo(new File(DescProofuploadsDir + File.separator
									+ objEntity.getTcDescOtherAreasId() + "_desc_proof.jpg"));
						}

						/* =============2nd image============== */

						if (CirculationAreaImage != null) {
							byte[] CirculationAreadecodeBytes = null;
							File CirculationAreauploadsDir = null;
							if (CirculationAreaImage != null) {
								CirculationAreadecodeBytes = Base64.getDecoder().decode(CirculationAreaImage);
							}

							String CirculationAreafileType = MyConstants.detectFileType(CirculationAreadecodeBytes);
							if (CirculationAreafileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile CirculationAreafile = MyConstants
									.convertToMultipartFile(CirculationAreadecodeBytes, CirculationAreafileType);
							if (CirculationAreafile != null) {
								CirculationAreauploadsDir = new File(MyConstants.UPLOAD_CIRCULATION_AREA);
								if (!CirculationAreauploadsDir.exists()) {
									CirculationAreauploadsDir.mkdir();
								}
							}

							CirculationAreafile.transferTo(new File(CirculationAreauploadsDir + File.separator
									+ objEntity.getTcDescOtherAreasId() + "_circulation_area.jpg"));
						}

						/* ===========3rd image=========== */

						if (OpenSpaceImage != null) {
							byte[] OpenSpacedecodeBytes = null;
							File OpenSpaceuploadsDir = null;
							if (OpenSpaceImage != null) {
								OpenSpacedecodeBytes = Base64.getDecoder().decode(OpenSpaceImage);
							}

							String OpenSpacefileType = MyConstants.detectFileType(OpenSpacedecodeBytes);
							if (OpenSpacefileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile OpenSpacefile = MyConstants.convertToMultipartFile(OpenSpacedecodeBytes,
									OpenSpacefileType);
							if (OpenSpacefile != null) {
								OpenSpaceuploadsDir = new File(MyConstants.UPLOAD_OPEN_SPACE);
								if (!OpenSpaceuploadsDir.exists()) {
									OpenSpaceuploadsDir.mkdir();
								}
							}

							OpenSpacefile.transferTo(new File(OpenSpaceuploadsDir + File.separator
									+ objEntity.getTcDescOtherAreasId() + "_open_space.jpg"));
						}

						/* =============4th image============== */

						if (ParkingSpaceImage != null) {
							byte[] ParkingSpacedecodeBytes = null;
							File ParkingSpaceuploadsDir = null;
							if (ParkingSpaceImage != null) {
								ParkingSpacedecodeBytes = Base64.getDecoder().decode(ParkingSpaceImage);
							}

							String ParkingSpacefileType = MyConstants.detectFileType(ParkingSpacedecodeBytes);
							if (ParkingSpacefileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile ParkingSpacefile = MyConstants.convertToMultipartFile(ParkingSpacedecodeBytes,
									ParkingSpacefileType);
							if (ParkingSpacefile != null) {
								ParkingSpaceuploadsDir = new File(MyConstants.UPLOAD_PARKING_SPACE);
								if (!ParkingSpaceuploadsDir.exists()) {
									ParkingSpaceuploadsDir.mkdir();
								}
							}

							ParkingSpacefile.transferTo(new File(ParkingSpaceuploadsDir + File.separator
									+ objEntity.getTcDescOtherAreasId() + "_parking_space.jpg"));
						}

					} else {

						instance.setImeiNo(req.getImeiNo());
						instance.setUpdatedBy(loginId);
						instance.setUpdatedOn(currentTimestamp);
						instance.setCorridorNo(req.getCorridorNo());
						instance.setLength(Double.parseDouble(req.getLength()));
						instance.setWidth(Double.parseDouble(req.getWidth()));
						instance.setAreas(Double.parseDouble(req.getAreas()));
						instance.setLights(Integer.parseInt(req.getLights()));
						instance.setFans(Integer.parseInt(req.getFans()));
						if (DescProofImage != null) {
							instance.setProofImage("_desc_proof.jpg");
						}

						instance.setCirculationArea(Double.parseDouble(req.getCirculationArea()));
						if (CirculationAreaImage != null) {
							instance.setCirculationAreaImage("_circulation_area.jpg");
						}

						instance.setOpenSpace(req.getOpenSpace());
						if (OpenSpaceImage != null) {
							instance.setOpenSpaceImage("_open_space.jpg");
						}

						instance.setParkingSpace(Integer.parseInt(req.getParkingSpace()));
						if (ParkingSpaceImage != null) {
							instance.setParkingSpaceImage("_parking_space.jpg");
						}
						tcDescOtherAreasRepo.save(instance);

						/* ===========1st image=========== */
						if (DescProofImage != null) {
							byte[] DescProofdecodeBytes = null;
							File DescProofuploadsDir = null;
							if (DescProofImage != null) {
								DescProofdecodeBytes = Base64.getDecoder().decode(DescProofImage);
							}

							String DescProoffileType = MyConstants.detectFileType(DescProofdecodeBytes);
							if (DescProoffileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile DescProoffile = MyConstants.convertToMultipartFile(DescProofdecodeBytes,
									DescProoffileType);
							if (DescProoffile != null) {
								DescProofuploadsDir = new File(MyConstants.UPLOAD_DESC_PROOF);
								if (!DescProofuploadsDir.exists()) {
									DescProofuploadsDir.mkdir();
								}
							}

							DescProoffile.transferTo(new File(DescProofuploadsDir + File.separator
									+ instance.getTcDescOtherAreasId() + "_desc_proof.jpg"));
						}

						/* =============2nd image============== */
						if (CirculationAreaImage != null) {
							byte[] CirculationAreadecodeBytes = null;
							File CirculationAreauploadsDir = null;
							if (CirculationAreaImage != null) {
								CirculationAreadecodeBytes = Base64.getDecoder().decode(CirculationAreaImage);
							}

							String CirculationAreafileType = MyConstants.detectFileType(CirculationAreadecodeBytes);
							if (CirculationAreafileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile CirculationAreafile = MyConstants
									.convertToMultipartFile(CirculationAreadecodeBytes, CirculationAreafileType);
							if (CirculationAreafile != null) {
								CirculationAreauploadsDir = new File(MyConstants.UPLOAD_CIRCULATION_AREA);
								if (!CirculationAreauploadsDir.exists()) {
									CirculationAreauploadsDir.mkdir();
								}
							}

							CirculationAreafile.transferTo(new File(CirculationAreauploadsDir + File.separator
									+ instance.getTcDescOtherAreasId() + "_circulation_area.jpg"));
						}

						/* ===========3rd image=========== */
						if (OpenSpaceImage != null) {
							byte[] OpenSpacedecodeBytes = null;
							File OpenSpaceuploadsDir = null;
							if (OpenSpaceImage != null) {
								OpenSpacedecodeBytes = Base64.getDecoder().decode(OpenSpaceImage);
							}

							String OpenSpacefileType = MyConstants.detectFileType(OpenSpacedecodeBytes);
							if (OpenSpacefileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile OpenSpacefile = MyConstants.convertToMultipartFile(OpenSpacedecodeBytes,
									OpenSpacefileType);
							if (OpenSpacefile != null) {
								OpenSpaceuploadsDir = new File(MyConstants.UPLOAD_OPEN_SPACE);
								if (!OpenSpaceuploadsDir.exists()) {
									OpenSpaceuploadsDir.mkdir();
								}
							}

							OpenSpacefile.transferTo(new File(OpenSpaceuploadsDir + File.separator
									+ instance.getTcDescOtherAreasId() + "_open_space.jpg"));
						}

						/* =============4th image============== */
						if (ParkingSpaceImage != null) {
							byte[] ParkingSpacedecodeBytes = null;
							File ParkingSpaceuploadsDir = null;
							if (ParkingSpaceImage != null) {
								ParkingSpacedecodeBytes = Base64.getDecoder().decode(ParkingSpaceImage);
							}

							String ParkingSpacefileType = MyConstants.detectFileType(ParkingSpacedecodeBytes);
							if (ParkingSpacefileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile ParkingSpacefile = MyConstants.convertToMultipartFile(ParkingSpacedecodeBytes,
									ParkingSpacefileType);
							if (ParkingSpacefile != null) {
								ParkingSpaceuploadsDir = new File(MyConstants.UPLOAD_PARKING_SPACE);
								if (!ParkingSpaceuploadsDir.exists()) {
									ParkingSpaceuploadsDir.mkdir();
								}
							}

							ParkingSpacefile.transferTo(new File(ParkingSpaceuploadsDir + File.separator
									+ instance.getTcDescOtherAreasId() + "_parking_space.jpg"));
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

	@Transactional
	public Response<Map<String, Object>> insertTcToiletsWashBasinsDetails(TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String loginId = req.getLoginId();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		int trainingCenterId = Integer.parseInt(req.getTcId());

		String MaleToiletImage = req.getMaleToiletProof();
		String MaleToiletSignageImage = req.getMaleToiletSignageProof();
		String FemaleToiletImage = req.getFemaleToiletProof();
		String FemaleToiletSignageImage = req.getFemaleToiletSignageProof();
		String MaleUrinalsImage = req.getMaleUrinalsImage();
		String MaleWashBasinImage = req.getMaleWashBasinImage();
		String FemaleWashBasinImage = req.getFemaleWashBasinImage();
		String OverheadTanksImage = req.getOverheadTanksImage();
		String FlooringTypeImage = req.getFlooringTypeImage();
		try {
			if (appStatusFlag) {

				if (trainingCenterId != 0) {
					TrainingCenterToiletsWashBasin instance = tcToiletsWashbasinsRepo
							.getToiletsWashBasinInstance(trainingCenterId);

					if (instance == null) {
						TrainingCenterToiletsWashBasin obj = new TrainingCenterToiletsWashBasin();

						obj.setTcId(trainingCenterId);
						obj.setSanctionOrder(req.getSanctionOrder());
						obj.setImeiNo(req.getImeiNo());
						obj.setOrgId(logvo.getOrgId());
						obj.setHrId(Integer.parseInt(logvo.getHrId()));
						obj.setEntityCode(logvo.getEntityCode());
						obj.setCreatedBy(loginId);
						obj.setCreatedOn(currentTimestamp);
						obj.setSectionNo(9);
						obj.setMaleToilet(Integer.parseInt(req.getMaleToilet()));

						if (MaleToiletImage != null) {
							obj.setMaleToiletProof("_male_toilet.jpg");
						}

						if (MaleToiletSignageImage != null) {
							obj.setMaleToiletSignageProof("_male_toilet_signage.jpg");
						}

						obj.setFemaleToilet(Integer.parseInt(req.getFemaleToilet()));

						if (FemaleToiletImage != null) {
							obj.setFemaleToiletProof("_female_toilet.jpg");
						}

						if (FemaleToiletSignageImage != null) {
							obj.setFemaleToiletSignageProof("_female_toilet_signage.jpg");
						}

						obj.setMaleUrinals(Integer.parseInt(req.getMaleUrinals()));
						if (MaleUrinalsImage != null) {
							obj.setMaleUrinalsImage("_male_urinal.jpg");
						}

						obj.setMaleWashBasin(Integer.parseInt(req.getMaleWashBasin()));

						if (MaleWashBasinImage != null) {
							obj.setMaleWashBasinImage("_male_washbasin.jpg");
						}

						obj.setFemaleWashBasin(Integer.parseInt(req.getFemaleWashBasin()));

						if (FemaleWashBasinImage != null) {
							obj.setFemaleWashBasinImage("_female_washbasin.jpg");
						}

						obj.setOverheadTanks(req.getOverheadTanks());

						if (OverheadTanksImage != null) {
							obj.setOverheadTanksImage("_overhead_tank.jpg");
						}

						obj.setFlooringType(req.getFlooringType());

						if (FlooringTypeImage != null) {
							obj.setFlooringTypeImage("_flooring_type.jpg");
						}

						TrainingCenterToiletsWashBasin objEntity = (TrainingCenterToiletsWashBasin) tcToiletsWashbasinsRepo
								.save(obj);

						int femaleCapacity = tcAcademindetailsRepo.getFemaleCandidateCapacity(
								objEntity.getTcToiletWashBasinId(), objEntity.getTcId(), objEntity.getSanctionOrder());
						int maleCapacity = tcAcademindetailsRepo.getMaleCandidateCapacity(
								objEntity.getTcToiletWashBasinId(), objEntity.getTcId(), objEntity.getSanctionOrder());
						objEntity.setFemaleCapacity(femaleCapacity);
						objEntity.setMaleCapacity(maleCapacity);
						tcToiletsWashbasinsRepo.save(objEntity);

						/* ===========1st image=========== */

						if (MaleToiletImage != null) {
							byte[] MaleToiletdecodeBytes = null;
							File MaleToiletuploadsDir = null;
							if (MaleToiletImage != null) {
								MaleToiletdecodeBytes = Base64.getDecoder().decode(MaleToiletImage);
							}

							String MaleToiletfileType = MyConstants.detectFileType(MaleToiletdecodeBytes);
							if (MaleToiletfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile MaleToiletfile = MyConstants.convertToMultipartFile(MaleToiletdecodeBytes,
									MaleToiletfileType);
							if (MaleToiletfile != null) {
								MaleToiletuploadsDir = new File(MyConstants.UPLOAD_MALE_TOILET);
								if (!MaleToiletuploadsDir.exists()) {
									MaleToiletuploadsDir.mkdir();
								}
							}

							MaleToiletfile.transferTo(new File(MaleToiletuploadsDir + File.separator
									+ objEntity.getTcToiletWashBasinId() + "_male_toilet.jpg"));
						}

						/* =============2nd image============== */

						if (MaleToiletSignageImage != null) {
							byte[] MaleToiletSignagedecodeBytes = null;
							File MaleToiletSignageuploadsDir = null;
							if (MaleToiletSignageImage != null) {
								MaleToiletSignagedecodeBytes = Base64.getDecoder().decode(MaleToiletSignageImage);
							}

							String MaleToiletSignagefileType = MyConstants.detectFileType(MaleToiletSignagedecodeBytes);
							if (MaleToiletSignagefileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile MaleToiletSignagefile = MyConstants
									.convertToMultipartFile(MaleToiletSignagedecodeBytes, MaleToiletSignagefileType);
							if (MaleToiletSignagefile != null) {
								MaleToiletSignageuploadsDir = new File(MyConstants.UPLOAD_MALE_TOILET_SIGNAGE);
								if (!MaleToiletSignageuploadsDir.exists()) {
									MaleToiletSignageuploadsDir.mkdir();
								}
							}

							MaleToiletSignagefile.transferTo(new File(MaleToiletSignageuploadsDir + File.separator
									+ objEntity.getTcToiletWashBasinId() + "_male_toilet_signage.jpg"));
						}

						/* ===========3rd image=========== */

						if (FemaleToiletImage != null) {
							byte[] FemaleToiletdecodeBytes = null;
							File FemaleToiletuploadsDir = null;
							if (FemaleToiletImage != null) {
								FemaleToiletdecodeBytes = Base64.getDecoder().decode(FemaleToiletImage);
							}

							String FemaleToiletfileType = MyConstants.detectFileType(FemaleToiletdecodeBytes);
							if (FemaleToiletfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile FemaleToiletfile = MyConstants.convertToMultipartFile(FemaleToiletdecodeBytes,
									FemaleToiletfileType);
							if (FemaleToiletfile != null) {
								FemaleToiletuploadsDir = new File(MyConstants.UPLOAD_FEMALE_TOILET);
								if (!FemaleToiletuploadsDir.exists()) {
									FemaleToiletuploadsDir.mkdir();
								}
							}

							FemaleToiletfile.transferTo(new File(FemaleToiletuploadsDir + File.separator
									+ objEntity.getTcToiletWashBasinId() + "_female_toilet.jpg"));
						}

						/* =============4th image============== */

						if (FemaleToiletSignageImage != null) {
							byte[] FemaleToiletSignagedecodeBytes = null;
							File FemaleToiletSignageuploadsDir = null;
							if (FemaleToiletSignageImage != null) {
								FemaleToiletSignagedecodeBytes = Base64.getDecoder().decode(FemaleToiletSignageImage);
							}

							String FemaleToiletSignagefileType = MyConstants
									.detectFileType(FemaleToiletSignagedecodeBytes);
							if (FemaleToiletSignagefileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile FemaleToiletSignagefile = MyConstants.convertToMultipartFile(
									FemaleToiletSignagedecodeBytes, FemaleToiletSignagefileType);
							if (FemaleToiletSignagefile != null) {
								FemaleToiletSignageuploadsDir = new File(MyConstants.UPLOAD_FEMALE_TOILET_SIGNAGE);
								if (!FemaleToiletSignageuploadsDir.exists()) {
									FemaleToiletSignageuploadsDir.mkdir();
								}
							}

							FemaleToiletSignagefile.transferTo(new File(FemaleToiletSignageuploadsDir + File.separator
									+ objEntity.getTcToiletWashBasinId() + "_female_toilet_signage.jpg"));
						}

						/* =============5th image============== */

						if (MaleUrinalsImage != null) {
							byte[] MaleUrinalsdecodeBytes = null;
							File MaleUrinalsuploadsDir = null;
							if (MaleUrinalsImage != null) {
								MaleUrinalsdecodeBytes = Base64.getDecoder().decode(MaleUrinalsImage);
							}

							String MaleUrinalsfileType = MyConstants.detectFileType(MaleUrinalsdecodeBytes);
							if (MaleUrinalsfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile MaleUrinalsfile = MyConstants.convertToMultipartFile(MaleUrinalsdecodeBytes,
									MaleUrinalsfileType);
							if (MaleUrinalsfile != null) {
								MaleUrinalsuploadsDir = new File(MyConstants.UPLOAD_MALE_URINAL);
								if (!MaleUrinalsuploadsDir.exists()) {
									MaleUrinalsuploadsDir.mkdir();
								}
							}

							MaleUrinalsfile.transferTo(new File(MaleUrinalsuploadsDir + File.separator
									+ objEntity.getTcToiletWashBasinId() + "_male_urinal.jpg"));
						}

						/* =============6th image============== */

						if (MaleWashBasinImage != null) {
							byte[] MaleWashBasindecodeBytes = null;
							File MaleWashBasinuploadsDir = null;
							if (MaleWashBasinImage != null) {
								MaleWashBasindecodeBytes = Base64.getDecoder().decode(MaleWashBasinImage);
							}

							String MaleWashBasinfileType = MyConstants.detectFileType(MaleWashBasindecodeBytes);
							if (MaleWashBasinfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile MaleWashBasinfile = MyConstants
									.convertToMultipartFile(MaleWashBasindecodeBytes, MaleWashBasinfileType);
							if (MaleWashBasinfile != null) {
								MaleWashBasinuploadsDir = new File(MyConstants.UPLOAD_MALE_WASHBASIN);
								if (!MaleWashBasinuploadsDir.exists()) {
									MaleWashBasinuploadsDir.mkdir();
								}
							}

							MaleWashBasinfile.transferTo(new File(MaleWashBasinuploadsDir + File.separator
									+ objEntity.getTcToiletWashBasinId() + "_male_washbasin.jpg"));
						}

						/* =============7th image============== */

						if (FemaleWashBasinImage != null) {
							byte[] FemaleWashBasindecodeBytes = null;
							File FemaleWashBasinuploadsDir = null;
							if (FemaleWashBasinImage != null) {
								FemaleWashBasindecodeBytes = Base64.getDecoder().decode(FemaleWashBasinImage);
							}

							String FemaleWashBasinfileType = MyConstants.detectFileType(FemaleWashBasindecodeBytes);
							if (FemaleWashBasinfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile FemaleWashBasinfile = MyConstants
									.convertToMultipartFile(FemaleWashBasindecodeBytes, FemaleWashBasinfileType);
							if (FemaleWashBasinfile != null) {
								FemaleWashBasinuploadsDir = new File(MyConstants.UPLOAD_FEMALE_WASHBASIN);
								if (!FemaleWashBasinuploadsDir.exists()) {
									FemaleWashBasinuploadsDir.mkdir();
								}
							}

							FemaleWashBasinfile.transferTo(new File(FemaleWashBasinuploadsDir + File.separator
									+ objEntity.getTcToiletWashBasinId() + "_female_washbasin.jpg"));
						}

						/* =============8th image============== */

						if (OverheadTanksImage != null) {
							byte[] OverheadTanksdecodeBytes = null;
							File OverheadTanksuploadsDir = null;
							if (OverheadTanksImage != null) {
								OverheadTanksdecodeBytes = Base64.getDecoder().decode(OverheadTanksImage);
							}

							String OverheadTanksfileType = MyConstants.detectFileType(OverheadTanksdecodeBytes);
							if (OverheadTanksfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile OverheadTanksfile = MyConstants
									.convertToMultipartFile(OverheadTanksdecodeBytes, OverheadTanksfileType);
							if (OverheadTanksfile != null) {
								OverheadTanksuploadsDir = new File(MyConstants.UPLOAD_OVERHEAD_TANK);
								if (!OverheadTanksuploadsDir.exists()) {
									OverheadTanksuploadsDir.mkdir();
								}
							}

							OverheadTanksfile.transferTo(new File(OverheadTanksuploadsDir + File.separator
									+ objEntity.getTcToiletWashBasinId() + "_overhead_tank.jpg"));
						}

						/* =============9th image============== */

						if (FlooringTypeImage != null) {
							byte[] FlooringTypedecodeBytes = null;
							File FlooringTypeuploadsDir = null;
							if (FlooringTypeImage != null) {
								FlooringTypedecodeBytes = Base64.getDecoder().decode(FlooringTypeImage);
							}

							String FlooringTypefileType = MyConstants.detectFileType(FlooringTypedecodeBytes);
							if (FlooringTypefileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile FlooringTypefile = MyConstants.convertToMultipartFile(FlooringTypedecodeBytes,
									FlooringTypefileType);
							if (FlooringTypefile != null) {
								FlooringTypeuploadsDir = new File(MyConstants.UPLOAD_FLOORING_TYPE);
								if (!FlooringTypeuploadsDir.exists()) {
									FlooringTypeuploadsDir.mkdir();
								}
							}

							FlooringTypefile.transferTo(new File(FlooringTypeuploadsDir + File.separator
									+ objEntity.getTcToiletWashBasinId() + "_flooring_type.jpg"));
						}

					} else {

						instance.setImeiNo(req.getImeiNo());
						instance.setUpdatedBy(loginId);
						instance.setUpdatedOn(currentTimestamp);
						instance.setMaleToilet(Integer.parseInt(req.getMaleToilet()));

						if (MaleToiletImage != null) {
							instance.setMaleToiletProof("_male_toilet.jpg");
						}

						if (MaleToiletSignageImage != null) {
							instance.setMaleToiletSignageProof("_male_toilet_signage.jpg");
						}

						instance.setFemaleToilet(Integer.parseInt(req.getFemaleToilet()));

						if (FemaleToiletImage != null) {
							instance.setFemaleToiletProof("_female_toilet.jpg");
						}

						if (FemaleToiletSignageImage != null) {
							instance.setFemaleToiletSignageProof("_female_toilet_signage.jpg");
						}

						instance.setMaleUrinals(Integer.parseInt(req.getMaleUrinals()));
						if (MaleUrinalsImage != null) {
							instance.setMaleUrinalsImage("_male_urinal.jpg");
						}

						instance.setMaleWashBasin(Integer.parseInt(req.getMaleWashBasin()));

						if (MaleWashBasinImage != null) {
							instance.setMaleWashBasinImage("_male_washbasin.jpg");
						}

						instance.setFemaleWashBasin(Integer.parseInt(req.getFemaleWashBasin()));

						if (FemaleWashBasinImage != null) {
							instance.setFemaleWashBasinImage("_female_washbasin.jpg");
						}

						instance.setOverheadTanks(req.getOverheadTanks());

						if (OverheadTanksImage != null) {
							instance.setOverheadTanksImage("_overhead_tank.jpg");
						}

						instance.setFlooringType(req.getFlooringType());

						if (FlooringTypeImage != null) {
							instance.setFlooringTypeImage("_flooring_type.jpg");
						}
						TrainingCenterToiletsWashBasin objEntity = (TrainingCenterToiletsWashBasin) tcToiletsWashbasinsRepo
								.save(instance);

						int femaleCapacity = tcAcademindetailsRepo.getFemaleCandidateCapacity(
								objEntity.getTcToiletWashBasinId(), objEntity.getTcId(), objEntity.getSanctionOrder());
						int maleCapacity = tcAcademindetailsRepo.getMaleCandidateCapacity(
								objEntity.getTcToiletWashBasinId(), objEntity.getTcId(), objEntity.getSanctionOrder());
						objEntity.setFemaleCapacity(femaleCapacity);
						objEntity.setMaleCapacity(maleCapacity);
						tcToiletsWashbasinsRepo.save(objEntity);

						/* ===========1st image=========== */

						if (MaleToiletImage != null) {
							byte[] MaleToiletdecodeBytes = null;
							File MaleToiletuploadsDir = null;
							if (MaleToiletImage != null) {
								MaleToiletdecodeBytes = Base64.getDecoder().decode(MaleToiletImage);
							}

							String MaleToiletfileType = MyConstants.detectFileType(MaleToiletdecodeBytes);
							if (MaleToiletfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile MaleToiletfile = MyConstants.convertToMultipartFile(MaleToiletdecodeBytes,
									MaleToiletfileType);
							if (MaleToiletfile != null) {
								MaleToiletuploadsDir = new File(MyConstants.UPLOAD_MALE_TOILET);
								if (!MaleToiletuploadsDir.exists()) {
									MaleToiletuploadsDir.mkdir();
								}
							}

							MaleToiletfile.transferTo(new File(MaleToiletuploadsDir + File.separator
									+ instance.getTcToiletWashBasinId() + "_male_toilet.jpg"));
						}

						/* =============2nd image============== */

						if (MaleToiletSignageImage != null) {
							byte[] MaleToiletSignagedecodeBytes = null;
							File MaleToiletSignageuploadsDir = null;
							if (MaleToiletSignageImage != null) {
								MaleToiletSignagedecodeBytes = Base64.getDecoder().decode(MaleToiletSignageImage);
							}

							String MaleToiletSignagefileType = MyConstants.detectFileType(MaleToiletSignagedecodeBytes);
							if (MaleToiletSignagefileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile MaleToiletSignagefile = MyConstants
									.convertToMultipartFile(MaleToiletSignagedecodeBytes, MaleToiletSignagefileType);
							if (MaleToiletSignagefile != null) {
								MaleToiletSignageuploadsDir = new File(MyConstants.UPLOAD_MALE_TOILET_SIGNAGE);
								if (!MaleToiletSignageuploadsDir.exists()) {
									MaleToiletSignageuploadsDir.mkdir();
								}
							}

							MaleToiletSignagefile.transferTo(new File(MaleToiletSignageuploadsDir + File.separator
									+ instance.getTcToiletWashBasinId() + "_male_toilet_signage.jpg"));
						}

						/* ===========3rd image=========== */

						if (FemaleToiletImage != null) {
							byte[] FemaleToiletdecodeBytes = null;
							File FemaleToiletuploadsDir = null;
							if (FemaleToiletImage != null) {
								FemaleToiletdecodeBytes = Base64.getDecoder().decode(FemaleToiletImage);
							}

							String FemaleToiletfileType = MyConstants.detectFileType(FemaleToiletdecodeBytes);
							if (FemaleToiletfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile FemaleToiletfile = MyConstants.convertToMultipartFile(FemaleToiletdecodeBytes,
									FemaleToiletfileType);
							if (FemaleToiletfile != null) {
								FemaleToiletuploadsDir = new File(MyConstants.UPLOAD_FEMALE_TOILET);
								if (!FemaleToiletuploadsDir.exists()) {
									FemaleToiletuploadsDir.mkdir();
								}
							}

							FemaleToiletfile.transferTo(new File(FemaleToiletuploadsDir + File.separator
									+ instance.getTcToiletWashBasinId() + "_female_toilet.jpg"));
						}

						/* =============4th image============== */

						if (FemaleToiletSignageImage != null) {
							byte[] FemaleToiletSignagedecodeBytes = null;
							File FemaleToiletSignageuploadsDir = null;
							if (FemaleToiletSignageImage != null) {
								FemaleToiletSignagedecodeBytes = Base64.getDecoder().decode(FemaleToiletSignageImage);
							}

							String FemaleToiletSignagefileType = MyConstants
									.detectFileType(FemaleToiletSignagedecodeBytes);
							if (FemaleToiletSignagefileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile FemaleToiletSignagefile = MyConstants.convertToMultipartFile(
									FemaleToiletSignagedecodeBytes, FemaleToiletSignagefileType);
							if (FemaleToiletSignagefile != null) {
								FemaleToiletSignageuploadsDir = new File(MyConstants.UPLOAD_FEMALE_TOILET_SIGNAGE);
								if (!FemaleToiletSignageuploadsDir.exists()) {
									FemaleToiletSignageuploadsDir.mkdir();
								}
							}

							FemaleToiletSignagefile.transferTo(new File(FemaleToiletSignageuploadsDir + File.separator
									+ instance.getTcToiletWashBasinId() + "_female_toilet_signage.jpg"));
						}

						/* =============5th image============== */

						if (MaleUrinalsImage != null) {
							byte[] MaleUrinalsdecodeBytes = null;
							File MaleUrinalsuploadsDir = null;
							if (MaleUrinalsImage != null) {
								MaleUrinalsdecodeBytes = Base64.getDecoder().decode(MaleUrinalsImage);
							}

							String MaleUrinalsfileType = MyConstants.detectFileType(MaleUrinalsdecodeBytes);
							if (MaleUrinalsfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile MaleUrinalsfile = MyConstants.convertToMultipartFile(MaleUrinalsdecodeBytes,
									MaleUrinalsfileType);
							if (MaleUrinalsfile != null) {
								MaleUrinalsuploadsDir = new File(MyConstants.UPLOAD_MALE_URINAL);
								if (!MaleUrinalsuploadsDir.exists()) {
									MaleUrinalsuploadsDir.mkdir();
								}
							}

							MaleUrinalsfile.transferTo(new File(MaleUrinalsuploadsDir + File.separator
									+ instance.getTcToiletWashBasinId() + "_male_urinal.jpg"));
						}

						/* =============6th image============== */

						if (MaleWashBasinImage != null) {
							byte[] MaleWashBasindecodeBytes = null;
							File MaleWashBasinuploadsDir = null;
							if (MaleWashBasinImage != null) {
								MaleWashBasindecodeBytes = Base64.getDecoder().decode(MaleWashBasinImage);
							}

							String MaleWashBasinfileType = MyConstants.detectFileType(MaleWashBasindecodeBytes);
							if (MaleWashBasinfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile MaleWashBasinfile = MyConstants
									.convertToMultipartFile(MaleWashBasindecodeBytes, MaleWashBasinfileType);
							if (MaleWashBasinfile != null) {
								MaleWashBasinuploadsDir = new File(MyConstants.UPLOAD_MALE_WASHBASIN);
								if (!MaleWashBasinuploadsDir.exists()) {
									MaleWashBasinuploadsDir.mkdir();
								}
							}

							MaleWashBasinfile.transferTo(new File(MaleWashBasinuploadsDir + File.separator
									+ instance.getTcToiletWashBasinId() + "_male_washbasin.jpg"));
						}

						/* =============7th image============== */

						if (FemaleWashBasinImage != null) {
							byte[] FemaleWashBasindecodeBytes = null;
							File FemaleWashBasinuploadsDir = null;
							if (FemaleWashBasinImage != null) {
								FemaleWashBasindecodeBytes = Base64.getDecoder().decode(FemaleWashBasinImage);
							}

							String FemaleWashBasinfileType = MyConstants.detectFileType(FemaleWashBasindecodeBytes);
							if (FemaleWashBasinfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile FemaleWashBasinfile = MyConstants
									.convertToMultipartFile(FemaleWashBasindecodeBytes, FemaleWashBasinfileType);
							if (FemaleWashBasinfile != null) {
								FemaleWashBasinuploadsDir = new File(MyConstants.UPLOAD_FEMALE_WASHBASIN);
								if (!FemaleWashBasinuploadsDir.exists()) {
									FemaleWashBasinuploadsDir.mkdir();
								}
							}

							FemaleWashBasinfile.transferTo(new File(FemaleWashBasinuploadsDir + File.separator
									+ instance.getTcToiletWashBasinId() + "_female_washbasin.jpg"));
						}

						/* =============8th image============== */

						if (OverheadTanksImage != null) {
							byte[] OverheadTanksdecodeBytes = null;
							File OverheadTanksuploadsDir = null;
							if (OverheadTanksImage != null) {
								OverheadTanksdecodeBytes = Base64.getDecoder().decode(OverheadTanksImage);
							}

							String OverheadTanksfileType = MyConstants.detectFileType(OverheadTanksdecodeBytes);
							if (OverheadTanksfileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile OverheadTanksfile = MyConstants
									.convertToMultipartFile(OverheadTanksdecodeBytes, OverheadTanksfileType);
							if (OverheadTanksfile != null) {
								OverheadTanksuploadsDir = new File(MyConstants.UPLOAD_OVERHEAD_TANK);
								if (!OverheadTanksuploadsDir.exists()) {
									OverheadTanksuploadsDir.mkdir();
								}
							}

							OverheadTanksfile.transferTo(new File(OverheadTanksuploadsDir + File.separator
									+ instance.getTcToiletWashBasinId() + "_overhead_tank.jpg"));
						}

						/* =============9th image============== */

						if (FlooringTypeImage != null) {
							byte[] FlooringTypedecodeBytes = null;
							File FlooringTypeuploadsDir = null;
							if (FlooringTypeImage != null) {
								FlooringTypedecodeBytes = Base64.getDecoder().decode(FlooringTypeImage);
							}

							String FlooringTypefileType = MyConstants.detectFileType(FlooringTypedecodeBytes);
							if (FlooringTypefileType.equals("4044")) {
								response.setResponseCode(MyConstants.fileFormatCodeErr);
								response.setResponseDesc(MyConstants.fileFormatNameErr);
								return response;
							}
							MultipartFile FlooringTypefile = MyConstants.convertToMultipartFile(FlooringTypedecodeBytes,
									FlooringTypefileType);
							if (FlooringTypefile != null) {
								FlooringTypeuploadsDir = new File(MyConstants.UPLOAD_FLOORING_TYPE);
								if (!FlooringTypeuploadsDir.exists()) {
									FlooringTypeuploadsDir.mkdir();
								}
							}

							FlooringTypefile.transferTo(new File(FlooringTypeuploadsDir + File.separator
									+ instance.getTcToiletWashBasinId() + "_flooring_type.jpg"));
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

	public Response<Map<String, Object>> getTrainingCenterTrainerAndOtherStaffs(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> trainersAndOtherStaffsList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				trainersAndOtherStaffsList = repo.getTrainingCenterTrainerAndOtherStaffs(
						Integer.parseInt(req.getTcId()), req.getSanctionOrder());
				if (trainersAndOtherStaffsList != null && trainersAndOtherStaffsList.size() != 0) {
					wrappedList = trainersAndOtherStaffsList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("profileType", p[0]);
						map.put("trainerName", p[1]);
						map.put("trainerDesignation", p[2]);
						map.put("engagementType", p[3]);
						map.put("domainNondomain", p[4]);
						map.put("assignedCourse", p[5]);
						map.put("totCertificate", p[6]);
						map.put("totCertificateNo", p[7]);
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

	public Response<Map<String, Object>> getTrainerCenterInfoList(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		// String loginId = req.getLoginId();
		List<Object[]> trainingCenterInfoList = null;
		String tcId = req.getTcId();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				trainingCenterInfoList = repo.getTrainerCenterInfoDetails(Integer.parseInt(tcId),
						req.getSanctionOrder());
				if (trainingCenterInfoList != null && trainingCenterInfoList.size() != 0) {
					wrappedList = trainingCenterInfoList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("centerName", p[0]);
						map.put("schemeName", p[1]);
						map.put("projectState", p[2]);
						map.put("addressType", p[3]);
						map.put("latitude", p[4]);
						map.put("longitude", p[5]);
						map.put("distanceFromBusStand", p[6]);
						map.put("distanceFromAutoStand", p[7]);
						map.put("distanceFromRailway", p[8]);
						map.put("sanctionOrderNo", p[9]);
						map.put("tcType", p[10]);
						map.put("tcNature", p[11]);
						map.put("specialArea", p[12]);
						map.put("tcAddress", p[13]);
						map.put("tcEmailID", p[14]);
						map.put("tcMobileNo", p[15]);
						map.put("tcLandline", p[16]);
						map.put("parliamentaryConstituency", p[17]);
						map.put("assemblyConstituency", p[18]);
						map.put("centerIncharge", p[19]);
						map.put("inchargeMobileNo", p[20]);
						map.put("inchargeMailId", p[21]);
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

	public Response<Map<String, Object>> getTrainerCenterInfraList(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		// String loginId = req.getLoginId();
		List<Object[]> trainingCenterInfoList = null;
		String tcId = req.getTcId();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				trainingCenterInfoList = repo.getTrainerCenterInfraList(Integer.parseInt(tcId), req.getSanctionOrder());
				if (trainingCenterInfoList != null && trainingCenterInfoList.size() != 0) {
					wrappedList = trainingCenterInfoList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						String selfDeclaration = (String) p[4];
						String roofCeilingPhoto = (String) p[5];
						String buildingPlan = (String) p[6];
						String buildingWallImage = (String) p[7];

						String selfDeclarationPath = LIVE_SERVER_PATH + "TRAINING CENTER/selfDeclaration/"
								+ selfDeclaration;
						String selfDeclarationPdf = MyConstants.getImageAsBase64(selfDeclarationPath);

						String roofCeilingPhotoPath = LIVE_SERVER_PATH + "TRAINING CENTER/photosBuilding/"
								+ roofCeilingPhoto;
						String roofCeilingPhotoPdf = MyConstants.getImageAsBase64(roofCeilingPhotoPath);

						String buildingPlanPath = LIVE_SERVER_PATH + "TRAINING CENTER/buildingPlan/" + buildingPlan;
						String buildingPlanPdf = MyConstants.getImageAsBase64(buildingPlanPath);

						String buildingWallImagePath = LIVE_SERVER_PATH + "TRAINING CENTER/photosWalls/"
								+ buildingWallImage;
						String buildingWallImagePdf = MyConstants.getImageAsBase64(buildingWallImagePath);

						// String pdfBase64 =
						// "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MS9UeXBlL1BhZ2VzL0tpZHNbMTcgMCBSXT4+DWVuZG9iag01IDAgb2JqDTw8L1N1YnR5cGUvWE1ML0xlbmd0aCA0MDMwL1R5cGUvTWV0YWRhdGE+PnN0cmVhbQ0KPD94cGFja2V0IGJlZ2luPSLvu78iIGlkPSJXNU0wTXBDZWhpSHpyZVN6TlRjemtjOWQiPz4KPHg6eG1wbWV0YSB4bWxuczp4PSJhZG9iZTpuczptZXRhLyIgeDp4bXB0az0iQWRvYmUgWE1QIENvcmUgNC4wLWMzMTYgNDQuMjUzOTIxLCBTdW4gT2N0IDAxIDIwMDYgMTc6MTQ6MzkiPgogICA8cmRmOlJERiB4bWxuczpyZGY9Imh0dHA6Ly93d3cudzMub3JnLzE5OTkvMDIvMjItcmRmLXN5bnRheC1ucyMiPgogICAgICA8cmRmOkRlc2NyaXB0aW9uIHJkZjphYm91dD0iIgogICAgICAgICAgICB4bWxuczpwZGY9Imh0dHA6Ly9ucy5hZG9iZS5jb20vcGRmLzEuMy8iPgogICAgICAgICA8cGRmOlByb2R1Y2VyPkFjcm9iYXQgRGlzdGlsbGVyIDguMS4wIChXaW5kb3dzKTwvcGRmOlByb2R1Y2VyPgogICAgICA8L3JkZjpEZXNjcmlwdGlvbj4KICAgICAgPHJkZjpEZXNjcmlwdGlvbiByZGY6YWJvdXQ9IiIKICAgICAgICAgICAgeG1sbnM6cGRmeD0iaHR0cDovL25zLmFkb2JlLmNvbS9wZGZ4LzEuMy8iPgogICAgICAgICA8cGRmeDpDb21wYW55PlNETCBJbnRlcm5hdGlvbmFsPC9wZGZ4OkNvbXBhbnk+CiAgICAgICAgIDxwZGZ4OlNvdXJjZU1vZGlmaWVkPkQ6MjAwOTA4MjUxMzM0NDM8L3BkZng6U291cmNlTW9kaWZpZWQ+CiAgICAgIDwvcmRmOkRlc2NyaXB0aW9uPgogICAgICA8cmRmOkRlc2NyaXB0aW9uIHJkZjphYm91dD0iIgogICAgICAgICAgICB4bWxuczp4YXA9Imh0dHA6Ly9ucy5hZG9iZS5jb20veGFwLzEuMC8iPgogICAgICAgICA8eGFwOkNyZWF0ZURhdGU+MjAwOS0wOC0yNVQxNDozNToxOCswMTowMDwveGFwOkNyZWF0ZURhdGU+CiAgICAgICAgIDx4YXA6Q3JlYXRvclRvb2w+QWNyb2JhdCBQREZNYWtlciA4LjEgZm9yIFdvcmQ8L3hhcDpDcmVhdG9yVG9vbD4KICAgICAgICAgPHhhcDpNb2RpZnlEYXRlPjIwMDktMDgtMjVUMTQ6MzU6MjErMDE6MDA8L3hhcDpNb2RpZnlEYXRlPgogICAgICAgICA8eGFwOk1ldGFkYXRhRGF0ZT4yMDA5LTA4LTI1VDE0OjM1OjIxKzAxOjAwPC94YXA6TWV0YWRhdGFEYXRlPgogICAgICA8L3JkZjpEZXNjcmlwdGlvbj4KICAgICAgPHJkZjpEZXNjcmlwdGlvbiByZGY6YWJvdXQ9IiIKICAgICAgICAgICAgeG1sbnM6eGFwTU09Imh0dHA6Ly9ucy5hZG9iZS5jb20veGFwLzEuMC9tbS8iPgogICAgICAgICA8eGFwTU06RG9jdW1lbnRJRD51dWlkOjc5MDgzN2QxLWRjODItNGU1OC1hODk2LTdlMWI2NTllYTdkNjwveGFwTU06RG9jdW1lbnRJRD4KICAgICAgICAgPHhhcE1NOkluc3RhbmNlSUQ+dXVpZDo4NzRkODQyYS03M2IzLTQ4YWQtYWY1ZS00Y2FhNDhiYThmOTA8L3hhcE1NOkluc3RhbmNlSUQ+CiAgICAgICAgIDx4YXBNTTpzdWJqZWN0PgogICAgICAgICAgICA8cmRmOlNlcT4KICAgICAgICAgICAgICAgPHJkZjpsaT4xPC9yZGY6bGk+CiAgICAgICAgICAgIDwvcmRmOlNlcT4KICAgICAgICAgPC94YXBNTTpzdWJqZWN0PgogICAgICA8L3JkZjpEZXNjcmlwdGlvbj4KICAgICAgPHJkZjpEZXNjcmlwdGlvbiByZGY6YWJvdXQ9IiIKICAgICAgICAgICAgeG1sbnM6ZGM9Imh0dHA6Ly9wdXJsLm9yZy9kYy9lbGVtZW50cy8xLjEvIj4KICAgICAgICAgPGRjOmZvcm1hdD5hcHBsaWNhdGlvbi9wZGY8L2RjOmZvcm1hdD4KICAgICAgICAgPGRjOmNyZWF0b3I+CiAgICAgICAgICAgIDxyZGY6U2VxPgogICAgICAgICAgICAgICA8cmRmOmxpPk5ld1VzZXI8L3JkZjpsaT4KICAgICAgICAgICAgPC9yZGY6U2VxPgogICAgICAgICA8L2RjOmNyZWF0b3I+CiAgICAgICAgIDxkYzp0aXRsZT4KICAgICAgICAgICAgPHJkZjpBbHQ+CiAgICAgICAgICAgICAgIDxyZGY6bGkgeG1sOmxhbmc9IngtZGVmYXVsdCI+RHVtbXkgUERGIGRvd25sb2FkPC9yZGY6bGk+CiAgICAgICAgICAgIDwvcmRmOkFsdD4KICAgICAgICAgPC9kYzp0aXRsZT4KICAgICAgPC9yZGY6RGVzY3JpcHRpb24+CiAgIDwvcmRmOlJERj4KPC94OnhtcG1ldGE+CiAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAKICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAogICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgCiAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAKICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAogICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgCiAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAKICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAogICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgCiAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAKICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAogICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgCiAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAKICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAogICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgCiAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAKICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAogICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgCiAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAKICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgICAgIAogICAgICAgICAgICAgICAgICAgICAgICAgICAKPD94cGFja2V0IGVuZD0idyI/Pg0KZW5kc3RyZWFtDWVuZG9iag02IDAgb2JqDTw8L0NyZWF0aW9uRGF0ZShEOjIwMDkwODI1MTQzNTE4KzAxJzAwJykvQXV0aG9yKE5ld1VzZXIpL0NyZWF0b3IoQWNyb2JhdCBQREZNYWtlciA4LjEgZm9yIFdvcmQpL1Byb2R1Y2VyKEFjcm9iYXQgRGlzdGlsbGVyIDguMS4wIFwoV2luZG93c1wpKS9Nb2REYXRlKEQ6MjAwOTA4MjUxNDM1MjErMDEnMDAnKS9Db21wYW55KFNETCBJbnRlcm5hdGlvbmFsKS9Tb3VyY2VNb2RpZmllZChEOjIwMDkwODI1MTMzNDQzKS9UaXRsZShEdW1teSBQREYgZG93bmxvYWQpPj4NZW5kb2JqDXhyZWYNCjAgMTUNCjAwMDAwMDAwMDAgNjU1MzUgZg0KMDAwMDAwMjE2MSAwMDAwMCBuDQowMDAwMDAyNjI1IDAwMDAwIG4NCjAwMDAwMDI2NTkgMDAwMDAgbg0KMDAwMDAwMjY4MyAwMDAwMCBuDQowMDAwMDAyNzM1IDAwMDAwIG4NCjAwMDAwMDY4NDIgMDAwMDAgbg0KMDAwMDAwMDAwMCA2NTUzNSBmDQowMDAwMDAwMDAwIDY1NTM1IGYNCjAwMDAwMDAwMDAgNjU1MzUgZg0KMDAwMDAwMDAwMCA2NTUzNSBmDQowMDAwMDAwMDAwIDY1NTM1IGYNCjAwMDAwMDAwMDAgNjU1MzUgZg0KMDAwMDAwMDAwMCA2NTUzNSBmDQowMDAwMDAwMDAwIDY1NTM1IGYNCnRyYWlsZXINCjw8L1NpemUgMTU+Pg0Kc3RhcnR4cmVmDQoxMTYNCiUlRU9GDQo=";

						map.put("buildingOwner", p[0]);
						map.put("buildingArea", p[1]);
						map.put("buildingRoof", p[2]);
						map.put("painting", p[3]);
						map.put("selfDeclaration", selfDeclarationPdf);
						map.put("roofCeilingPhoto", roofCeilingPhotoPdf);
						map.put("buildingPlan", buildingPlanPdf);
						map.put("buildingWallImage", buildingWallImagePdf);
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

	public Response<Map<String, Object>> getTrainingCenterVerification(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String appVersion = req.getAppVersion();
		String loginId = req.getLoginId();
		List<Object[]> trainingCenterList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				trainingCenterList = repo.getTrainingCentersQTeamVerification(logvo.getOrgId(), loginId);
				if (trainingCenterList != null && trainingCenterList.size() != 0) {
					wrappedList = trainingCenterList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("senctionOrder", p[0]);
						map.put("trainingCenterId", p[1]);
						map.put("trainingCenterName", p[2]);
						map.put("trainingCenterAddress", p[3]);
						map.put("districtName", p[4]);
						map.put("tcCapacity", p[6]);
						map.put("tcMaleCapacity", p[7]);
						map.put("tcFemaleCapacity", p[8]);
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

	public Response<Map<String, Object>> getTrainingCenterVerificationSRLM(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String appVersion = req.getAppVersion();
		String loginId = req.getLoginId();
		List<Object[]> trainingCenterList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				trainingCenterList = repo.getTrainingCentersQTeamVerificationSRLM(loginId, logvo.getOrgId());
				if (trainingCenterList != null && trainingCenterList.size() != 0) {
					wrappedList = trainingCenterList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("senctionOrder", p[0]);
						map.put("trainingCenterId", p[1]);
						map.put("trainingCenterName", p[2]);
						map.put("trainingCenterAddress", p[3]);
						map.put("districtName", p[4]);
						map.put("tcCapacity", p[6]);
						map.put("tcMaleCapacity", p[7]);
						map.put("tcFemaleCapacity", p[8]);
						map.put("letitude", p[9]);
						map.put("longitude", p[10]);
						map.put("radius", p[11]);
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

	@Transactional
	public Response<Map<String, Object>> insertTcAcademicAreaDetailsTheoryClassRoom(TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String loginId = req.getLoginId();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		int count = 1;
		int trainingCenterId = Integer.parseInt(req.getTcId());

		String RoofTypeImage = req.getRoofTypeAttachment();
		String FalseCeilingImage = req.getFalseCeilingAttachment();
		String CeilingHeightImage = req.getCeilingHeightAttachment();
		String VentilationAreaImage = req.getVentilationAreaAttachment();
		String SoundLevelImage = req.getSoundLevelAttachment();
		String CenterSoungProofedImage = req.getCenterSoungProofedAttachment();
		String RoomInfoBoardImage = req.getRoomInfoBoardAttachment();
		String InternalSignageImage = req.getInternalSignageAttachment();
		String AudioCameraImage = req.getAudioCameraAttachment();
		String DigitalProjectorImage = req.getDigitalProjectorAttachment();
		String CandidatesChairImage = req.getCandidatesChairAttachment();
		String TrainersChairImage = req.getTrainersChairAttachment();
		String TrainersTableImage = req.getTrainersTableAttachment();
		String WritingBoardImage = req.getWritingBoardAttachment();
		String LightsImage = req.getLightsAttachment();
		String FansImage = req.getFansAttachment();
		String ElectricalPowerBackupImage = req.getElectricalPowerBackupAttachment();
		String TheoryClassRoomPhotographImage = req.getRoomPhotographAttachment();
		String AirConditioningRoomImage = req.getAirConditioningRoomAttachment();
		String LanEnabledComputersImage = req.getLanEnabledComputersAttachment();
		String InternetConnectionImage = req.getInternetConnectionAttachment();
		String TypingTuterComputersImage = req.getTypingTuterComputersAttachment();
		String TabletsImage = req.getTabletsAttachment();
		String OfficeTableImage = req.getOfficeTableAttachment();
		String OfficeChairImage = req.getOfficeChairAttachment();
		String OfficeComputerTableImage = req.getOfficeComputerTableAttachment();
		String DomainRelatedEquipmentImage = req.getDomainRelatedEquipmentAttachment();
		String StorageSecuringDocumentImage = req.getStorageSecuringDocumentAttachment();
		String PrinterScannerImage = req.getPrinterScannerAttachment();
		String DigitalCameraImage = req.getDigitalCameraAttachment();
		try {
			if (appStatusFlag) {

				if (trainingCenterId != 0) {

					TrainingCenterAcademicAreaDetails obj = new TrainingCenterAcademicAreaDetails();

					obj.setTcId(trainingCenterId);
					obj.setSanctionOrder(req.getSanctionOrder());
					obj.setImeiNo(req.getImeiNo());
					obj.setOrgId(logvo.getOrgId());
					obj.setHrId(Integer.parseInt(logvo.getHrId()));
					obj.setEntityCode(logvo.getEntityCode());
					obj.setSectionNo(10);
					List<Integer> roomNumberList = tcAcademindetailsRepo.getRoomNumbers(trainingCenterId,
							req.getSanctionOrder());

					if (roomNumberList != null && !roomNumberList.isEmpty()) {
						List<Integer> sorted = new ArrayList<>(roomNumberList);
						Collections.sort(sorted);

						int start = sorted.get(0);
						int end = sorted.get(sorted.size() - 1);

						Set<Integer> existing = new HashSet<>(sorted);

						boolean assigned = false;
						for (int expected = start; expected <= end; expected++) {
							if (!existing.contains(expected)) {
								obj.setRoomNo(expected);
								assigned = true;
								break;
							}
						}

						if (!assigned) {
							obj.setRoomNo(end + 1);
						}
					} else {
						obj.setRoomNo(count);
					}

					obj.setRoomType(req.getRoomType().trim());

					if (req.getRoomLength() != null) {
						obj.setRoomLength(Double.parseDouble(req.getRoomLength()));
					}

					if (req.getRoomWidth() != null) {
						obj.setRoomWidth(Double.parseDouble(req.getRoomWidth()));
					}

					if (req.getRoomArea() != null) {
						obj.setRoomArea(Double.parseDouble(req.getRoomArea()));
					}

					if (req.getLanEnabledComputers() != null) {
						obj.setLanEnabledComputers(Integer.parseInt(req.getLanEnabledComputers()));
					}

					if (LanEnabledComputersImage != null) {
						obj.setLanEnabledComputersAttachment("_lan_enable.jpg");
					}

					obj.setInternetConnection(req.getInternetConnection());

					if (InternetConnectionImage != null) {
						obj.setInternetConnectionAttachment("_internet_connection.jpg");
					}

					obj.setTypingTuterComputers(req.getTypingTuterComputers());

					if (TypingTuterComputersImage != null) {
						obj.setTypingTuterComputersAttachment("_typing_tuter_computer.jpg");
					}

					if (req.getTablets() != null) {
						obj.setTablets(Integer.parseInt(req.getTablets()));
					}

					if (TabletsImage != null) {
						obj.setTabletsAttachment("_tablets.jpg");
					}

					if (req.getOfficeTable() != null) {
						obj.setOfficeTable(Integer.parseInt(req.getOfficeTable()));
					}

					if (OfficeTableImage != null) {
						obj.setOfficeTableAttachment("_office_tables.jpg");
					}

					if (req.getOfficeChair() != null) {
						obj.setOfficeChair(Integer.parseInt(req.getOfficeChair()));
					}

					if (OfficeChairImage != null) {
						obj.setOfficeChairAttachment("_office_chair.jpg");
					}

					obj.setOfficeComputerTable(req.getOfficeComputerTable());

					if (OfficeComputerTableImage != null) {
						obj.setOfficeComputerTableAttachment("_office_computer_table.jpg");
					}

					if (req.getDomainRelatedEquipment() != null) {
						obj.setDomainRelatedEquipment(Integer.parseInt(req.getDomainRelatedEquipment()));
					}

					if (DomainRelatedEquipmentImage != null) {
						obj.setDomainRelatedEquipmentAttachment("_domain_related_equipment.jpg");
					}

					if (req.getPrinterScannerAcademic() != null) {
						obj.setPrinterScannerAcademic(Integer.parseInt(req.getPrinterScannerAcademic()));
					}

					if (PrinterScannerImage != null) {
						obj.setPrinterScannerlAttachment("_printer_scanner_academic.jpg");
					}

					if (req.getDigitalCameraAcademic() != null) {
						obj.setDigitalCameraAcademic(Integer.parseInt(req.getDigitalCameraAcademic()));
					}

					if (DigitalCameraImage != null) {
						obj.setDigitalCameraAttachment("_digital_camera_academic.jpg");
					}

					obj.setRoofType(req.getRoofType());

					if (RoofTypeImage != null) {
						obj.setRoofTypeAttachment("_roof_type.jpg");
					}

					obj.setFalseCeiling(req.getFalseCeiling());

					if (FalseCeilingImage != null) {
						obj.setFalseCeilingAttachment("_false_ceiling.jpg");
					}

					if (req.getCeilingHeight() != null) {
						obj.setCeilingHeight(Double.parseDouble(req.getCeilingHeight()));
					}

					if (CeilingHeightImage != null) {
						obj.setCeilingHeightAttachment("_ceiling_height.jpg");
					}

					if (req.getVentilationArea() != null) {
						obj.setVentilationArea(Double.parseDouble(req.getVentilationArea()));
					}

					if (VentilationAreaImage != null) {
						obj.setVentilationAreaAttachment("_ventilation_area.jpg");
					}

					obj.setSoundLevelSpecifications(req.getSoundLevelSpecifications());

					if (req.getSoundLevel() != null) {
						obj.setSoundLevel(Double.parseDouble(req.getSoundLevel()));
					}

					if (SoundLevelImage != null) {
						obj.setSoundLevelAttachment("_sound_level.jpg");
					}

					obj.setCenterSoungProofed(req.getCenterSoungProofed());

					if (CenterSoungProofedImage != null) {
						obj.setCenterSoungProofedAttachment("_center_sound_proofed.jpg");
					}

					obj.setRoomInfoBoard(req.getRoomInfoBoard());

					if (RoomInfoBoardImage != null) {
						obj.setRoomInfoBoardAttachment("_room_info_board.jpg");
					}

					obj.setInternalSignage(req.getInternalSignage());

					if (InternalSignageImage != null) {
						obj.setInternalSignageAttachment("_internal_signage.jpg");
					}

					obj.setAudioCamera(req.getAudioCamera());

					if (AudioCameraImage != null) {
						obj.setAudioCameraAttachment("_audio_camera.jpg");
					}

					obj.setDigitalProjector(req.getDigitalProjector());

					if (DigitalProjectorImage != null) {
						obj.setDigitalProjectorAttachment("_digital_projector.jpg");
					}

					if (req.getCandidatesChair() != null) {
						obj.setCandidatesChair(Integer.parseInt(req.getCandidatesChair()));
					}

					if (CandidatesChairImage != null) {
						obj.setCandidatesChairAttachment("_candidate_chair.jpg");
					}

					obj.setTrainersChair(req.getTrainersChair());

					if (TrainersChairImage != null) {
						obj.setTrainersChairAttachment("_trainer_chair.jpg");
					}

					obj.setTrainersTable(req.getTrainersTable());

					if (TrainersTableImage != null) {
						obj.setTrainersTableAttachment("_trainer_table.jpg");
					}

					obj.setWritingBoard(req.getWritingBoard());

					if (WritingBoardImage != null) {
						obj.setWritingBoardAttachment("_writing_board.jpg");
					}

					if (req.getLightsAcademic() != null) {
						obj.setLights(Integer.parseInt(req.getLightsAcademic()));
					}

					if (LightsImage != null) {
						obj.setLightsAttachment("_tc_light.jpg");
					}

					if (req.getFansAcademic() != null) {
						obj.setFans(Integer.parseInt(req.getFansAcademic()));
					}

					if (FansImage != null) {
						obj.setFansAttachment("_tc_fans.jpg");
					}

					obj.setElectricalPowerBackup(req.getElectricalPowerBackup());

					if (ElectricalPowerBackupImage != null) {
						obj.setElectricalPowerBackupAttachment("_electric_power_backup.jpg");
					}

					obj.setRoomPhotograph(req.getRoomPhotograph());

					if (TheoryClassRoomPhotographImage != null) {
						obj.setRoomPhotographAttachment(
								"_" + req.getRoomType().trim().replaceAll(" ", "_") + "_room_photographs.jpg");
					}

					obj.setAirConditioningRoom(req.getAirConditioningRoom());

					if (AirConditioningRoomImage != null) {
						obj.setAirConditioningRoomAttachment("_aircondition_room.jpg");
					}

					obj.setStorageSecuringDocument(req.getStorageSecuringDocument());
					if (StorageSecuringDocumentImage != null) {
						obj.setStorageSecuringDocumentAttachment("_storage_securing_document.jpg");
					}

					obj.setCreatedBy(loginId);
					obj.setCreatedOn(currentTimestamp);
					obj.setUpdatedBy(loginId);
					obj.setUpdatedOn(currentTimestamp);
					TrainingCenterAcademicAreaDetails objEntity = (TrainingCenterAcademicAreaDetails) tcAcademindetailsRepo
							.save(obj);

					if (objEntity != null) {

						if (req.getRoomType().trim().equals("IT cum Domain Lab")) {
							int maxPermissibleCandidate = tcAcademindetailsRepo
									.getMaxPermissibleCandidateItCumDomainLab(objEntity.getSanctionOrder(),
											objEntity.getRoomNo(), objEntity.getRoomType(), objEntity.getTcId());

							objEntity.setMaxPermissiblecandidates(maxPermissibleCandidate);

						} else if (req.getRoomType().trim().equals("Theory Cum IT Lab")) {
							int maxPermissibleCandidate = tcAcademindetailsRepo
									.getMaxPermissibleCandidateTheoryCumITLab(objEntity.getSanctionOrder(),
											objEntity.getRoomNo(), objEntity.getRoomType(), objEntity.getTcId());
							objEntity.setMaxPermissiblecandidates(maxPermissibleCandidate);

						} else if (req.getRoomType().trim().equals("Theory Cum Domain Lab")) {
							int maxPermissibleCandidate = tcAcademindetailsRepo
									.getMaxPermissibleCandidateTheoryCumDomainLab(objEntity.getSanctionOrder(),
											objEntity.getRoomNo(), objEntity.getRoomType(), objEntity.getTcId());
							objEntity.setMaxPermissiblecandidates(maxPermissibleCandidate);

						} else if (req.getRoomType().trim().equals("Domain Lab")) {
							int maxPermissibleCandidate = tcAcademindetailsRepo.getMaxPermissibleCandidateDomainLab(
									objEntity.getSanctionOrder(), objEntity.getRoomNo(), objEntity.getRoomType(),
									objEntity.getTcId());
							objEntity.setMaxPermissiblecandidates(maxPermissibleCandidate);

						} else if (req.getRoomType().trim().equals("IT Lab")) {
							int maxPermissibleCandidate = tcAcademindetailsRepo.getMaxPermissibleCandidateITLab(
									objEntity.getSanctionOrder(), objEntity.getRoomNo(), objEntity.getRoomType(),
									objEntity.getTcId());
							objEntity.setMaxPermissiblecandidates(maxPermissibleCandidate);

						} else if (req.getRoomType().trim().equals("Theory Class Room")) {
							int maxPermissibleCandidate = tcAcademindetailsRepo
									.getMaxPermissibleCandidateTheoryClassRoom(objEntity.getSanctionOrder(),
											objEntity.getRoomNo(), objEntity.getRoomType(), objEntity.getTcId());
							objEntity.setMaxPermissiblecandidates(maxPermissibleCandidate);

						}

						tcAcademindetailsRepo.save(objEntity);

					}

					/* ===========1st image=========== */

					if (RoofTypeImage != null) {
						byte[] RoofTypedecodeBytes = null;
						File RoofTypeuploadsDir = null;
						if (RoofTypeImage != null) {
							RoofTypedecodeBytes = Base64.getDecoder().decode(RoofTypeImage);
						}

						String RoofTypefileType = MyConstants.detectFileType(RoofTypedecodeBytes);
						if (RoofTypefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile RoofTypefile = MyConstants.convertToMultipartFile(RoofTypedecodeBytes,
								RoofTypefileType);
						if (RoofTypefile != null) {
							RoofTypeuploadsDir = new File(MyConstants.UPLOAD_ROOF_TYPE);
							if (!RoofTypeuploadsDir.exists()) {
								RoofTypeuploadsDir.mkdir();
							}
						}

						RoofTypefile.transferTo(new File(RoofTypeuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_roof_type.jpg"));
					}

					/* =============2nd image============== */

					if (FalseCeilingImage != null) {
						byte[] FalseCeilingdecodeBytes = null;
						File FalseCeilinguploadsDir = null;
						if (FalseCeilingImage != null) {
							FalseCeilingdecodeBytes = Base64.getDecoder().decode(FalseCeilingImage);
						}

						String FalseCeilingfileType = MyConstants.detectFileType(FalseCeilingdecodeBytes);
						if (FalseCeilingfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile FalseCeilingfile = MyConstants.convertToMultipartFile(FalseCeilingdecodeBytes,
								FalseCeilingfileType);
						if (FalseCeilingfile != null) {
							FalseCeilinguploadsDir = new File(MyConstants.UPLOAD_FALSE_CEILING);
							if (!FalseCeilinguploadsDir.exists()) {
								FalseCeilinguploadsDir.mkdir();
							}
						}

						FalseCeilingfile.transferTo(new File(FalseCeilinguploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_false_ceiling.jpg"));
					}

					/* ===========3rd image=========== */

					if (CeilingHeightImage != null) {
						byte[] CeilingHeightdecodeBytes = null;
						File CeilingHeightuploadsDir = null;
						if (CeilingHeightImage != null) {
							CeilingHeightdecodeBytes = Base64.getDecoder().decode(CeilingHeightImage);
						}

						String CeilingHeightfileType = MyConstants.detectFileType(CeilingHeightdecodeBytes);
						if (CeilingHeightfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile CeilingHeightfile = MyConstants.convertToMultipartFile(CeilingHeightdecodeBytes,
								CeilingHeightfileType);
						if (CeilingHeightfile != null) {
							CeilingHeightuploadsDir = new File(MyConstants.UPLOAD_CEILING_HEIGHT);
							if (!CeilingHeightuploadsDir.exists()) {
								CeilingHeightuploadsDir.mkdir();
							}
						}

						CeilingHeightfile.transferTo(new File(CeilingHeightuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_ceiling_height.jpg"));
					}

					/* =============4th image============== */

					if (VentilationAreaImage != null) {
						byte[] VentilationAreadecodeBytes = null;
						File VentilationAreauploadsDir = null;
						if (VentilationAreaImage != null) {
							VentilationAreadecodeBytes = Base64.getDecoder().decode(VentilationAreaImage);
						}

						String VentilationAreafileType = MyConstants.detectFileType(VentilationAreadecodeBytes);
						if (VentilationAreafileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile VentilationAreafile = MyConstants
								.convertToMultipartFile(VentilationAreadecodeBytes, VentilationAreafileType);
						if (VentilationAreafile != null) {
							VentilationAreauploadsDir = new File(MyConstants.UPLOAD_VENTILATION_AREA);
							if (!VentilationAreauploadsDir.exists()) {
								VentilationAreauploadsDir.mkdir();
							}
						}

						VentilationAreafile.transferTo(new File(VentilationAreauploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_ventilation_area.jpg"));
					}

					/* =============5th image============== */

					if (SoundLevelImage != null) {
						byte[] SoundLeveldecodeBytes = null;
						File SoundLeveluploadsDir = null;
						if (SoundLevelImage != null) {
							SoundLeveldecodeBytes = Base64.getDecoder().decode(SoundLevelImage);
						}

						String SoundLevelfileType = MyConstants.detectFileType(SoundLeveldecodeBytes);
						if (SoundLevelfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile SoundLevelfile = MyConstants.convertToMultipartFile(SoundLeveldecodeBytes,
								SoundLevelfileType);
						if (SoundLevelfile != null) {
							SoundLeveluploadsDir = new File(MyConstants.UPLOAD_SOUND_LEVEL);
							if (!SoundLeveluploadsDir.exists()) {
								SoundLeveluploadsDir.mkdir();
							}
						}

						SoundLevelfile.transferTo(new File(SoundLeveluploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_sound_level.jpg"));
					}

					/* =============6th image============== */

					if (CenterSoungProofedImage != null) {
						byte[] CenterSoungProofeddecodeBytes = null;
						File CenterSoungProofeduploadsDir = null;
						if (CenterSoungProofedImage != null) {
							CenterSoungProofeddecodeBytes = Base64.getDecoder().decode(CenterSoungProofedImage);
						}

						String CenterSoungProofedfileType = MyConstants.detectFileType(CenterSoungProofeddecodeBytes);
						if (CenterSoungProofedfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile CenterSoungProofedfile = MyConstants
								.convertToMultipartFile(CenterSoungProofeddecodeBytes, CenterSoungProofedfileType);
						if (CenterSoungProofedfile != null) {
							CenterSoungProofeduploadsDir = new File(MyConstants.UPLOAD_SOUND_PROOF);
							if (!CenterSoungProofeduploadsDir.exists()) {
								CenterSoungProofeduploadsDir.mkdir();
							}
						}

						CenterSoungProofedfile.transferTo(new File(CenterSoungProofeduploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_center_sound_proofed.jpg"));
					}

					/* =============7th image============== */

					if (RoomInfoBoardImage != null) {
						byte[] RoomInfoBoarddecodeBytes = null;
						File RoomInfoBoarduploadsDir = null;
						if (RoomInfoBoardImage != null) {
							RoomInfoBoarddecodeBytes = Base64.getDecoder().decode(RoomInfoBoardImage);
						}

						String RoomInfoBoardfileType = MyConstants.detectFileType(RoomInfoBoarddecodeBytes);
						if (RoomInfoBoardfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile RoomInfoBoardfile = MyConstants.convertToMultipartFile(RoomInfoBoarddecodeBytes,
								RoomInfoBoardfileType);
						if (RoomInfoBoardfile != null) {
							RoomInfoBoarduploadsDir = new File(MyConstants.UPLOAD_ROOM_INFOBOARD);
							if (!RoomInfoBoarduploadsDir.exists()) {
								RoomInfoBoarduploadsDir.mkdir();
							}
						}

						RoomInfoBoardfile.transferTo(new File(RoomInfoBoarduploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_room_info_board.jpg"));
					}

					/* =============8th image============== */

					if (InternalSignageImage != null) {
						byte[] InternalSignagedecodeBytes = null;
						File InternalSignageuploadsDir = null;
						if (InternalSignageImage != null) {
							InternalSignagedecodeBytes = Base64.getDecoder().decode(InternalSignageImage);
						}

						String InternalSignagefileType = MyConstants.detectFileType(InternalSignagedecodeBytes);
						if (InternalSignagefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile InternalSignagefile = MyConstants
								.convertToMultipartFile(InternalSignagedecodeBytes, InternalSignagefileType);
						if (InternalSignagefile != null) {
							InternalSignageuploadsDir = new File(MyConstants.UPLOAD_INTERNAL_SIGNAGE);
							if (!InternalSignageuploadsDir.exists()) {
								InternalSignageuploadsDir.mkdir();
							}
						}

						InternalSignagefile.transferTo(new File(InternalSignageuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_internal_signage.jpg"));
					}

					/* =============9th image============== */

					if (AudioCameraImage != null) {
						byte[] AudioCameradecodeBytes = null;
						File AudioCamerauploadsDir = null;
						if (AudioCameraImage != null) {
							AudioCameradecodeBytes = Base64.getDecoder().decode(AudioCameraImage);
						}

						String AudioCamerafileType = MyConstants.detectFileType(AudioCameradecodeBytes);
						if (AudioCamerafileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile AudioCamerafile = MyConstants.convertToMultipartFile(AudioCameradecodeBytes,
								AudioCamerafileType);
						if (AudioCamerafile != null) {
							AudioCamerauploadsDir = new File(MyConstants.UPLOAD_AUDIO_CAMERA);
							if (!AudioCamerauploadsDir.exists()) {
								AudioCamerauploadsDir.mkdir();
							}
						}

						AudioCamerafile.transferTo(new File(AudioCamerauploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_audio_camera.jpg"));
					}

					/* ===========10th image=========== */

					if (DigitalProjectorImage != null) {
						byte[] DigitalProjectordecodeBytes = null;
						File DigitalProjectoruploadsDir = null;
						if (DigitalProjectorImage != null) {
							DigitalProjectordecodeBytes = Base64.getDecoder().decode(DigitalProjectorImage);
						}

						String DigitalProjectorfileType = MyConstants.detectFileType(DigitalProjectordecodeBytes);
						if (DigitalProjectorfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile DigitalProjectorfile = MyConstants
								.convertToMultipartFile(DigitalProjectordecodeBytes, DigitalProjectorfileType);
						if (DigitalProjectorfile != null) {
							DigitalProjectoruploadsDir = new File(MyConstants.UPLOAD_DIGITAL_PROJECTOR);
							if (!DigitalProjectoruploadsDir.exists()) {
								DigitalProjectoruploadsDir.mkdir();
							}
						}

						DigitalProjectorfile.transferTo(new File(DigitalProjectoruploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_digital_projector.jpg"));
					}

					/* ===========11th image=========== */

					if (CandidatesChairImage != null) {
						byte[] CandidatesChairdecodeBytes = null;
						File CandidatesChairuploadsDir = null;
						if (CandidatesChairImage != null) {
							CandidatesChairdecodeBytes = Base64.getDecoder().decode(CandidatesChairImage);
						}

						String CandidatesChairfileType = MyConstants.detectFileType(CandidatesChairdecodeBytes);
						if (CandidatesChairfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile CandidatesChairfile = MyConstants
								.convertToMultipartFile(CandidatesChairdecodeBytes, CandidatesChairfileType);
						if (CandidatesChairfile != null) {
							CandidatesChairuploadsDir = new File(MyConstants.UPLOAD_CANDIDATE_CHAIR);
							if (!CandidatesChairuploadsDir.exists()) {
								CandidatesChairuploadsDir.mkdir();
							}
						}

						CandidatesChairfile.transferTo(new File(CandidatesChairuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_candidate_chair.jpg"));
					}

					/* =============12th image============== */

					if (TrainersChairImage != null) {
						byte[] TrainersChairdecodeBytes = null;
						File TrainersChairuploadsDir = null;
						if (TrainersChairImage != null) {
							TrainersChairdecodeBytes = Base64.getDecoder().decode(TrainersChairImage);
						}

						String TrainersChairfileType = MyConstants.detectFileType(TrainersChairdecodeBytes);
						if (TrainersChairfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile TrainersChairfile = MyConstants.convertToMultipartFile(TrainersChairdecodeBytes,
								TrainersChairfileType);
						if (TrainersChairfile != null) {
							TrainersChairuploadsDir = new File(MyConstants.UPLOAD_TRAINER_CHAIR);
							if (!TrainersChairuploadsDir.exists()) {
								TrainersChairuploadsDir.mkdir();
							}
						}

						TrainersChairfile.transferTo(new File(TrainersChairuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_trainer_chair.jpg"));
					}

					/* ===========13th image=========== */

					if (TrainersTableImage != null) {
						byte[] TrainersTabledecodeBytes = null;
						File TrainersTableuploadsDir = null;
						if (TrainersTableImage != null) {
							TrainersTabledecodeBytes = Base64.getDecoder().decode(TrainersTableImage);
						}

						String TrainersTablefileType = MyConstants.detectFileType(TrainersTabledecodeBytes);
						if (TrainersTablefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile TrainersTablefile = MyConstants.convertToMultipartFile(TrainersTabledecodeBytes,
								TrainersTablefileType);
						if (TrainersTablefile != null) {
							TrainersTableuploadsDir = new File(MyConstants.UPLOAD_TRAINER_TABLE);
							if (!TrainersTableuploadsDir.exists()) {
								TrainersTableuploadsDir.mkdir();
							}
						}

						TrainersTablefile.transferTo(new File(TrainersTableuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_trainer_table.jpg"));
					}

					/* =============14th image============== */

					if (WritingBoardImage != null) {
						byte[] WritingBoarddecodeBytes = null;
						File WritingBoarduploadsDir = null;
						if (WritingBoardImage != null) {
							WritingBoarddecodeBytes = Base64.getDecoder().decode(WritingBoardImage);
						}

						String WritingBoardfileType = MyConstants.detectFileType(WritingBoarddecodeBytes);
						if (WritingBoardfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile WritingBoardfile = MyConstants.convertToMultipartFile(WritingBoarddecodeBytes,
								WritingBoardfileType);
						if (WritingBoardfile != null) {
							WritingBoarduploadsDir = new File(MyConstants.UPLOAD_WRITING_BOARD);
							if (!WritingBoarduploadsDir.exists()) {
								WritingBoarduploadsDir.mkdir();
							}
						}

						WritingBoardfile.transferTo(new File(WritingBoarduploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_writing_board.jpg"));
					}

					/* =============15th image============== */

					if (LightsImage != null) {
						byte[] LightsdecodeBytes = null;
						File LightsuploadsDir = null;
						if (LightsImage != null) {
							LightsdecodeBytes = Base64.getDecoder().decode(LightsImage);
						}

						String LightsfileType = MyConstants.detectFileType(LightsdecodeBytes);
						if (LightsfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile Lightsfile = MyConstants.convertToMultipartFile(LightsdecodeBytes,
								LightsfileType);
						if (Lightsfile != null) {
							LightsuploadsDir = new File(MyConstants.UPLOAD_ACADEMIC_LIGHT);
							if (!LightsuploadsDir.exists()) {
								LightsuploadsDir.mkdir();
							}
						}

						Lightsfile.transferTo(new File(LightsuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_tc_light.jpg"));
					}

					/* =============16th image============== */

					if (FansImage != null) {
						byte[] FansdecodeBytes = null;
						File FansuploadsDir = null;
						if (FansImage != null) {
							FansdecodeBytes = Base64.getDecoder().decode(FansImage);
						}

						String FansfileType = MyConstants.detectFileType(FansdecodeBytes);
						if (FansfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile Fansfile = MyConstants.convertToMultipartFile(FansdecodeBytes, FansfileType);
						if (Fansfile != null) {
							FansuploadsDir = new File(MyConstants.UPLOAD_ACADEMIC_FANS);
							if (!FansuploadsDir.exists()) {
								FansuploadsDir.mkdir();
							}
						}

						Fansfile.transferTo(new File(FansuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_tc_fans.jpg"));
					}

					/* =============17th image============== */

					if (ElectricalPowerBackupImage != null) {
						byte[] ElectricalPowerBackupdecodeBytes = null;
						File ElectricalPowerBackupuploadsDir = null;
						if (ElectricalPowerBackupImage != null) {
							ElectricalPowerBackupdecodeBytes = Base64.getDecoder().decode(ElectricalPowerBackupImage);
						}

						String ElectricalPowerBackupfileType = MyConstants
								.detectFileType(ElectricalPowerBackupdecodeBytes);
						if (ElectricalPowerBackupfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile ElectricalPowerBackupfile = MyConstants.convertToMultipartFile(
								ElectricalPowerBackupdecodeBytes, ElectricalPowerBackupfileType);
						if (ElectricalPowerBackupfile != null) {
							ElectricalPowerBackupuploadsDir = new File(MyConstants.UPLOAD_ELECTRIC_POWER_BACKUP);
							if (!ElectricalPowerBackupuploadsDir.exists()) {
								ElectricalPowerBackupuploadsDir.mkdir();
							}
						}

						ElectricalPowerBackupfile.transferTo(new File(ElectricalPowerBackupuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_electric_power_backup.jpg"));
					}

					/* =============18th image============== */

					if (TheoryClassRoomPhotographImage != null) {
						byte[] TheoryClassRoomPhotographdecodeBytes = null;
						File TheoryClassRoomPhotographuploadsDir = null;
						if (TheoryClassRoomPhotographImage != null) {
							TheoryClassRoomPhotographdecodeBytes = Base64.getDecoder()
									.decode(TheoryClassRoomPhotographImage);
						}

						String TheoryClassRoomPhotographfileType = MyConstants
								.detectFileType(TheoryClassRoomPhotographdecodeBytes);
						if (TheoryClassRoomPhotographfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile TheoryClassRoomPhotographfile = MyConstants.convertToMultipartFile(
								TheoryClassRoomPhotographdecodeBytes, TheoryClassRoomPhotographfileType);
						if (TheoryClassRoomPhotographfile != null) {
							TheoryClassRoomPhotographuploadsDir = new File(MyConstants.UPLOAD_ROOM_PHOTOS);
							if (!TheoryClassRoomPhotographuploadsDir.exists()) {
								TheoryClassRoomPhotographuploadsDir.mkdir();
							}
						}

						TheoryClassRoomPhotographfile.transferTo(new File(TheoryClassRoomPhotographuploadsDir
								+ File.separator + objEntity.getTcAcademicAreaDetailsId() + "_"
								+ req.getRoomType().trim().replaceAll(" ", "_") + "_room_photographs.jpg"));
					}

					/* =============19th image============== */

					if (AirConditioningRoomImage != null) {
						byte[] AirConditioningRoomdecodeBytes = null;
						File AirConditioningRoomuploadsDir = null;
						if (AirConditioningRoomImage != null) {
							AirConditioningRoomdecodeBytes = Base64.getDecoder().decode(AirConditioningRoomImage);
						}

						String AirConditioningRoomfileType = MyConstants.detectFileType(AirConditioningRoomdecodeBytes);
						if (AirConditioningRoomfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile AirConditioningRoomfile = MyConstants
								.convertToMultipartFile(AirConditioningRoomdecodeBytes, AirConditioningRoomfileType);
						if (AirConditioningRoomfile != null) {
							AirConditioningRoomuploadsDir = new File(MyConstants.UPLOAD_AIR_CONDITION_ROOM);
							if (!AirConditioningRoomuploadsDir.exists()) {
								AirConditioningRoomuploadsDir.mkdir();
							}
						}

						AirConditioningRoomfile.transferTo(new File(AirConditioningRoomuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_aircondition_room.jpg"));
					}

					/* =============20th image============== */

					if (LanEnabledComputersImage != null) {
						byte[] LanEnabledComputersdecodeBytes = null;
						File LanEnabledComputersuploadsDir = null;
						if (LanEnabledComputersImage != null) {
							LanEnabledComputersdecodeBytes = Base64.getDecoder().decode(LanEnabledComputersImage);
						}

						String LanEnabledComputersfileType = MyConstants.detectFileType(LanEnabledComputersdecodeBytes);
						if (LanEnabledComputersfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile LanEnabledComputersfile = MyConstants
								.convertToMultipartFile(LanEnabledComputersdecodeBytes, LanEnabledComputersfileType);
						if (LanEnabledComputersfile != null) {
							LanEnabledComputersuploadsDir = new File(MyConstants.UPLOAD_LAN_ENABLE_COMPUTER);
							if (!LanEnabledComputersuploadsDir.exists()) {
								LanEnabledComputersuploadsDir.mkdir();
							}
						}

						LanEnabledComputersfile.transferTo(new File(LanEnabledComputersuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_lan_enable.jpg"));
					}

					/* =============21st image============== */

					if (InternetConnectionImage != null) {
						byte[] InternetConnectiondecodeBytes = null;
						File InternetConnectionuploadsDir = null;
						if (InternetConnectionImage != null) {
							InternetConnectiondecodeBytes = Base64.getDecoder().decode(InternetConnectionImage);
						}

						String InternetConnectionfileType = MyConstants.detectFileType(InternetConnectiondecodeBytes);
						if (InternetConnectionfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile InternetConnectionfile = MyConstants
								.convertToMultipartFile(InternetConnectiondecodeBytes, InternetConnectionfileType);
						if (InternetConnectionfile != null) {
							InternetConnectionuploadsDir = new File(MyConstants.UPLOAD_INTERNET_CONNECTION);
							if (!InternetConnectionuploadsDir.exists()) {
								InternetConnectionuploadsDir.mkdir();
							}
						}

						InternetConnectionfile.transferTo(new File(InternetConnectionuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_internet_connection.jpg"));
					}

					/* =============22nd image============== */

					if (TypingTuterComputersImage != null) {
						byte[] TypingTuterComputersdecodeBytes = null;
						File TypingTuterComputersuploadsDir = null;
						if (TypingTuterComputersImage != null) {
							TypingTuterComputersdecodeBytes = Base64.getDecoder().decode(TypingTuterComputersImage);
						}

						String TypingTuterComputersfileType = MyConstants
								.detectFileType(TypingTuterComputersdecodeBytes);
						if (TypingTuterComputersfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile TypingTuterComputersfile = MyConstants
								.convertToMultipartFile(TypingTuterComputersdecodeBytes, TypingTuterComputersfileType);
						if (TypingTuterComputersfile != null) {
							TypingTuterComputersuploadsDir = new File(MyConstants.UPLOAD_TYPING_TUTER_COMPUTERS);
							if (!TypingTuterComputersuploadsDir.exists()) {
								TypingTuterComputersuploadsDir.mkdir();
							}
						}

						TypingTuterComputersfile.transferTo(new File(TypingTuterComputersuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_typing_tuter_computer.jpg"));
					}

					/* =============23rd image============== */

					if (TabletsImage != null) {
						byte[] TabletsdecodeBytes = null;
						File TabletsuploadsDir = null;
						if (TabletsImage != null) {
							TabletsdecodeBytes = Base64.getDecoder().decode(TabletsImage);
						}

						String TabletsfileType = MyConstants.detectFileType(TabletsdecodeBytes);
						if (TabletsfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile Tabletsfile = MyConstants.convertToMultipartFile(TabletsdecodeBytes,
								TabletsfileType);
						if (Tabletsfile != null) {
							TabletsuploadsDir = new File(MyConstants.UPLOAD_TABLETS);
							if (!TabletsuploadsDir.exists()) {
								TabletsuploadsDir.mkdir();
							}
						}

						Tabletsfile.transferTo(new File(TabletsuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_tablets.jpg"));
					}

					/* =============24th image============== */

					if (OfficeTableImage != null) {
						byte[] OfficeTabledecodeBytes = null;
						File OfficeTableuploadsDir = null;
						if (OfficeTableImage != null) {
							OfficeTabledecodeBytes = Base64.getDecoder().decode(OfficeTableImage);
						}

						String OfficeTablefileType = MyConstants.detectFileType(OfficeTabledecodeBytes);
						if (OfficeTablefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile OfficeTablefile = MyConstants.convertToMultipartFile(OfficeTabledecodeBytes,
								OfficeTablefileType);
						if (OfficeTablefile != null) {
							OfficeTableuploadsDir = new File(MyConstants.UPLOAD_OFFICE_TABLES);
							if (!OfficeTableuploadsDir.exists()) {
								OfficeTableuploadsDir.mkdir();
							}
						}

						OfficeTablefile.transferTo(new File(OfficeTableuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_office_tables.jpg"));
					}

					/* =============25th image============== */

					if (OfficeChairImage != null) {
						byte[] OfficeChairdecodeBytes = null;
						File OfficeChairuploadsDir = null;
						if (OfficeChairImage != null) {
							OfficeChairdecodeBytes = Base64.getDecoder().decode(OfficeChairImage);
						}

						String OfficeChairfileType = MyConstants.detectFileType(OfficeChairdecodeBytes);
						if (OfficeChairfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile OfficeChairfile = MyConstants.convertToMultipartFile(OfficeChairdecodeBytes,
								OfficeChairfileType);
						if (OfficeChairfile != null) {
							OfficeChairuploadsDir = new File(MyConstants.UPLOAD_OFFICE_CHAIR);
							if (!OfficeChairuploadsDir.exists()) {
								OfficeChairuploadsDir.mkdir();
							}
						}

						OfficeChairfile.transferTo(new File(OfficeChairuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_office_chair.jpg"));
					}

					/* =============26th image============== */

					if (OfficeComputerTableImage != null) {
						byte[] OfficeComputerTabledecodeBytes = null;
						File OfficeComputerTableuploadsDir = null;
						if (OfficeComputerTableImage != null) {
							OfficeComputerTabledecodeBytes = Base64.getDecoder().decode(OfficeComputerTableImage);
						}

						String OfficeComputerTablefileType = MyConstants.detectFileType(OfficeComputerTabledecodeBytes);
						if (OfficeComputerTablefileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile OfficeComputerTablefile = MyConstants
								.convertToMultipartFile(OfficeComputerTabledecodeBytes, OfficeComputerTablefileType);
						if (OfficeComputerTablefile != null) {
							OfficeComputerTableuploadsDir = new File(MyConstants.UPLOAD_OFFICE_COMPUTERS_TABLES);
							if (!OfficeComputerTableuploadsDir.exists()) {
								OfficeComputerTableuploadsDir.mkdir();
							}
						}

						OfficeComputerTablefile.transferTo(new File(OfficeComputerTableuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_office_computer_table.jpg"));
					}

					/* =============27th image============== */

					if (DomainRelatedEquipmentImage != null) {
						byte[] DomainRelatedEquipmentdecodeBytes = null;
						File DomainRelatedEquipmentuploadsDir = null;
						if (DomainRelatedEquipmentImage != null) {
							DomainRelatedEquipmentdecodeBytes = Base64.getDecoder().decode(DomainRelatedEquipmentImage);
						}

						String DomainRelatedEquipmentfileType = MyConstants
								.detectFileType(DomainRelatedEquipmentdecodeBytes);
						if (DomainRelatedEquipmentfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile DomainRelatedEquipmentfile = MyConstants.convertToMultipartFile(
								DomainRelatedEquipmentdecodeBytes, DomainRelatedEquipmentfileType);
						if (DomainRelatedEquipmentfile != null) {
							DomainRelatedEquipmentuploadsDir = new File(MyConstants.UPLOAD_DOMAIN_RELATED_EQUIPMENT);
							if (!DomainRelatedEquipmentuploadsDir.exists()) {
								DomainRelatedEquipmentuploadsDir.mkdir();
							}
						}

						DomainRelatedEquipmentfile.transferTo(new File(DomainRelatedEquipmentuploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_domain_related_equipment.jpg"));
					}

					/* =============28th image============== */

					if (StorageSecuringDocumentImage != null) {
						byte[] StorageSecuringDocumentdecodeBytes = null;
						File StorageSecuringDocumentuploadsDir = null;
						if (StorageSecuringDocumentImage != null) {
							StorageSecuringDocumentdecodeBytes = Base64.getDecoder()
									.decode(StorageSecuringDocumentImage);
						}

						String StorageSecuringDocumentfileType = MyConstants
								.detectFileType(StorageSecuringDocumentdecodeBytes);
						if (StorageSecuringDocumentfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile StorageSecuringDocumentfile = MyConstants.convertToMultipartFile(
								StorageSecuringDocumentdecodeBytes, StorageSecuringDocumentfileType);
						if (StorageSecuringDocumentfile != null) {
							StorageSecuringDocumentuploadsDir = new File(MyConstants.UPLOAD_STORAGE_SECURING_DOCUMENT);
							if (!StorageSecuringDocumentuploadsDir.exists()) {
								StorageSecuringDocumentuploadsDir.mkdir();
							}
						}

						StorageSecuringDocumentfile
								.transferTo(new File(StorageSecuringDocumentuploadsDir + File.separator
										+ objEntity.getTcAcademicAreaDetailsId() + "_storage_securing_document.jpg"));
					}

					/* =============29th image============== */

					if (PrinterScannerImage != null) {
						byte[] PrinterScannerdecodeBytes = null;
						File PrinterScanneruploadsDir = null;
						if (PrinterScannerImage != null) {
							PrinterScannerdecodeBytes = Base64.getDecoder().decode(PrinterScannerImage);
						}

						String PrinterScannerfileType = MyConstants.detectFileType(PrinterScannerdecodeBytes);
						if (PrinterScannerfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile PrinterScannerfile = MyConstants.convertToMultipartFile(PrinterScannerdecodeBytes,
								PrinterScannerfileType);
						if (PrinterScannerfile != null) {
							PrinterScanneruploadsDir = new File(MyConstants.UPLOAD_PRINTER_SCANNER_ACADEMIC);
							if (!PrinterScanneruploadsDir.exists()) {
								PrinterScanneruploadsDir.mkdir();
							}
						}

						PrinterScannerfile.transferTo(new File(PrinterScanneruploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_printer_scanner_academic.jpg"));
					}

					/* =============30th image============== */

					if (DigitalCameraImage != null) {
						byte[] DigitalCameradecodeBytes = null;
						File DigitalCamerauploadsDir = null;
						if (DigitalCameraImage != null) {
							DigitalCameradecodeBytes = Base64.getDecoder().decode(DigitalCameraImage);
						}

						String DigitalCamerafileType = MyConstants.detectFileType(DigitalCameradecodeBytes);
						if (DigitalCamerafileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile DigitalCamerafile = MyConstants.convertToMultipartFile(DigitalCameradecodeBytes,
								DigitalCamerafileType);
						if (DigitalCamerafile != null) {
							DigitalCamerauploadsDir = new File(MyConstants.UPLOAD_DIGITAL_CAMERA_ACADEMIC);
							if (!DigitalCamerauploadsDir.exists()) {
								DigitalCamerauploadsDir.mkdir();
							}
						}

						DigitalCamerafile.transferTo(new File(DigitalCamerauploadsDir + File.separator
								+ objEntity.getTcAcademicAreaDetailsId() + "_digital_camera_academic.jpg"));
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

	public Response<Map<String, Object>> getTcAcademicNonAcademicAreaList(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		// String loginId = req.getLoginId();
		List<Object[]> tcAcademicAreaList = null;

		String tcId = req.getTcId();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {

				tcAcademicAreaList = repo.getTrainingCenterAcademicAreaList(Integer.parseInt(tcId),
						req.getSanctionOrder());
				if (tcAcademicAreaList != null && tcAcademicAreaList.size() != 0) {
					wrappedList = tcAcademicAreaList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("roomNo", p[2]);
						map.put("roomType", p[3]);
						map.put("roomLength", p[4]);
						map.put("roomWidth", p[5]);
						map.put("roomArea", p[6]);
						map.put("maxPermissibleCandidate", p[7]);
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

	public Response<Map<String, Object>> getTcToiletWashBasinDetails(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> tcToiletWashBasinList = null;

		String tcId = req.getTcId();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {

				tcToiletWashBasinList = repo.getTcToiletWashBasinList(Integer.parseInt(tcId), req.getSanctionOrder());
				if (tcToiletWashBasinList != null && tcToiletWashBasinList.size() != 0) {
					wrappedList = tcToiletWashBasinList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						long tcwashBasinId = (long) p[0];
						String maleToiletImage = (String) p[2];
						String maleToiletSignageImage = (String) p[3];
						String maleUrinalImage = (String) p[5];
						String maleWashBasinImage = (String) p[7];
						String femaleToiletImage = (String) p[9];
						String femaleToiletSignageImage = (String) p[10];
						String femaleWashBasinImage = (String) p[12];
						String overheadTankImage = (String) p[14];
						String flooringTypeImage = (String) p[16];

						String maleToiletImagePath;
						String maleToiletfilePath;
						String maleToiletPhotoPath = MyConstants.UPLOAD_MALE_TOILET;
						maleToiletfilePath = maleToiletPhotoPath + File.separator + tcwashBasinId + maleToiletImage;
						maleToiletImagePath = MyConstants.getImageAsBase64(maleToiletfilePath);

						String maleToiletSignageImagePath;
						String maleToiletSignageFilePath;
						String maleToiletSignagePhotoPath = MyConstants.UPLOAD_MALE_TOILET_SIGNAGE;
						maleToiletSignageFilePath = maleToiletSignagePhotoPath + File.separator + tcwashBasinId
								+ maleToiletSignageImage;
						maleToiletSignageImagePath = MyConstants.getImageAsBase64(maleToiletSignageFilePath);

						String maleUrinalImagePath;
						String maleUrinalFilePath;
						String maleUrinalPhotoPath = MyConstants.UPLOAD_MALE_URINAL;
						maleUrinalFilePath = maleUrinalPhotoPath + File.separator + tcwashBasinId + maleUrinalImage;
						maleUrinalImagePath = MyConstants.getImageAsBase64(maleUrinalFilePath);

						String maleWashBasinImagePath;
						String maleWashBasinFilePath;
						String maleWashBasinPhotoPath = MyConstants.UPLOAD_MALE_WASHBASIN;
						maleWashBasinFilePath = maleWashBasinPhotoPath + File.separator + tcwashBasinId
								+ maleWashBasinImage;
						maleWashBasinImagePath = MyConstants.getImageAsBase64(maleWashBasinFilePath);

						String femaleToiletImagePath;
						String femaleToiletFilePath;
						String femaleToiletPhotoPath = MyConstants.UPLOAD_FEMALE_TOILET;
						femaleToiletFilePath = femaleToiletPhotoPath + File.separator + tcwashBasinId
								+ femaleToiletImage;
						femaleToiletImagePath = MyConstants.getImageAsBase64(femaleToiletFilePath);

						String femaleToiletSignageImagePath;
						String femaleToiletSignageFilePath;
						String femaleToiletSignagePhotoPath = MyConstants.UPLOAD_FEMALE_TOILET_SIGNAGE;
						femaleToiletSignageFilePath = femaleToiletSignagePhotoPath + File.separator + tcwashBasinId
								+ femaleToiletSignageImage;
						femaleToiletSignageImagePath = MyConstants.getImageAsBase64(femaleToiletSignageFilePath);

						String femaleWashBasinImagePath;
						String femaleWashBasinFilePath;
						String femaleWashBasinPhotoPath = MyConstants.UPLOAD_FEMALE_WASHBASIN;
						femaleWashBasinFilePath = femaleWashBasinPhotoPath + File.separator + tcwashBasinId
								+ femaleWashBasinImage;
						femaleWashBasinImagePath = MyConstants.getImageAsBase64(femaleWashBasinFilePath);

						String overheadTankImagePath;
						String overheadTankFilePath;
						String overheadTankPhotoPath = MyConstants.UPLOAD_OVERHEAD_TANK;
						overheadTankFilePath = overheadTankPhotoPath + File.separator + tcwashBasinId
								+ overheadTankImage;
						overheadTankImagePath = MyConstants.getImageAsBase64(overheadTankFilePath);

						String flooringTypeImagePath;
						String flooringTypeFilePath;
						String flooringTypePhotoPath = MyConstants.UPLOAD_FLOORING_TYPE;
						flooringTypeFilePath = flooringTypePhotoPath + File.separator + tcwashBasinId
								+ flooringTypeImage;
						flooringTypeImagePath = MyConstants.getImageAsBase64(flooringTypeFilePath);

						map.put("maleToilet", p[1]);
						map.put("maleToiletImage", maleToiletImagePath);
						map.put("maleToiletSignageImage", maleToiletSignageImagePath);
						map.put("maleUrinalImage", maleUrinalImagePath);
						map.put("maleWashBasinImage", maleWashBasinImagePath);
						map.put("maleUrinal", p[4]);
						map.put("maleWashBasin", p[6]);
						map.put("femaleToilet", p[8]);
						map.put("femaleToiletImage", femaleToiletImagePath);
						map.put("femaleToiletSignageImage", femaleToiletSignageImagePath);
						map.put("femaleWashBasinImage", femaleWashBasinImagePath);
						map.put("femaleWashBasin", p[11]);
						map.put("overheadTanks", p[13]);
						map.put("overheadTankImage", overheadTankImagePath);
						map.put("flooringTypeImage", flooringTypeImagePath);
						map.put("flooringType", p[15]);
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

	public Response<Map<String, Object>> getDescriptionOtherAreaDetails(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> tcToiletWashBasinList = null;

		String tcId = req.getTcId();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				tcToiletWashBasinList = repo.getDescriptionAreaList(Integer.parseInt(tcId), req.getSanctionOrder());
				if (tcToiletWashBasinList != null && tcToiletWashBasinList.size() != 0) {
					wrappedList = tcToiletWashBasinList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						long decOtherAreaId = (long) p[0];
						String descProofImage = (String) p[7];
						String circulationAreaImage = (String) p[9];
						String openSpaceImage = (String) p[11];
						String parkingSpaceImage = (String) p[13];

						String descProofImagePath;
						String descProofFilePath;
						String descProofPhotoPath = MyConstants.UPLOAD_DESC_PROOF;
						descProofFilePath = descProofPhotoPath + File.separator + decOtherAreaId + descProofImage;
						descProofImagePath = MyConstants.getImageAsBase64(descProofFilePath);

						String circulationAreaImagePath;
						String circulationAreaFilePath;
						String circulationAreaPhotoPath = MyConstants.UPLOAD_CIRCULATION_AREA;
						circulationAreaFilePath = circulationAreaPhotoPath + File.separator + decOtherAreaId
								+ circulationAreaImage;
						circulationAreaImagePath = MyConstants.getImageAsBase64(circulationAreaFilePath);

						String openSpaceImagePath;
						String openSpaceFilePath;
						String openSpacePhotoPath = MyConstants.UPLOAD_OPEN_SPACE;
						openSpaceFilePath = openSpacePhotoPath + File.separator + decOtherAreaId + openSpaceImage;
						openSpaceImagePath = MyConstants.getImageAsBase64(openSpaceFilePath);

						String parkingSpaceImagePath;
						String parkingSpaceFilePath;
						String parkingSpacePhotoPath = MyConstants.UPLOAD_PARKING_SPACE;
						parkingSpaceFilePath = parkingSpacePhotoPath + File.separator + decOtherAreaId
								+ parkingSpaceImage;
						parkingSpaceImagePath = MyConstants.getImageAsBase64(parkingSpaceFilePath);

						map.put("corridorNo", p[1]);
						map.put("length", p[2]);
						map.put("width", p[3]);
						map.put("areas", p[4]);
						map.put("numberOfLights", p[5]);
						map.put("numberOfFans", p[6]);
						map.put("circulationArea", p[8]);
						map.put("openSpace", p[10]);
						map.put("parkingSpace", p[12]);
						map.put("descProofImagePath", descProofImagePath);
						map.put("circulationAreaImagePath", circulationAreaImagePath);
						map.put("openSpaceImagePath", openSpaceImagePath);
						map.put("parkingSpaceImagePath", parkingSpaceImagePath);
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

	public Response<Map<String, Object>> getTeachingLearningMaterialDetails(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		// String loginId = req.getLoginId();
		List<Object[]> trainingCenterInfoList = null;
		String tcId = req.getTcId();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				trainingCenterInfoList = repo.getTeachingLearningMaterialDetails(Integer.parseInt(tcId),
						req.getSanctionOrder());
				if (trainingCenterInfoList != null && trainingCenterInfoList.size() != 0) {
					wrappedList = trainingCenterInfoList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						String welcomeKit = (String) p[7];
						String welcomeKitPath = LIVE_SERVER_PATH + "TRAINING CENTER/selfDeclaration/" + welcomeKit;
						String welcomeKitPdf = MyConstants.getImageAsBase64(welcomeKitPath);

						// String imageBase64 =
						// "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";

						map.put("trade", p[0]);
						map.put("trainingNature", p[1]);
						map.put("tradesAvailable", p[2]);
						map.put("trainingPlan", p[3]);
						map.put("domainCurriculum", p[4]);
						map.put("availableACLP", p[5]);
						map.put("welcomeKit", p[6]);
						map.put("welcomeKitPdf", welcomeKitPdf);
						map.put("certifingAgencyName", p[8]);
						map.put("assessmentMaterial", p[9]);
						map.put("tradeName", p[10]);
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

	public Response<Map<String, Object>> getTcGeneralDetails(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> tcToiletWashBasinList = null;

		String tcId = req.getTcId();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				tcToiletWashBasinList = repo.getGeneralDetailsList(Integer.parseInt(tcId), req.getSanctionOrder());
				if (tcToiletWashBasinList != null && tcToiletWashBasinList.size() != 0) {
					wrappedList = tcToiletWashBasinList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						long decgenId = (long) p[0];
						String signLeakageImage = (String) p[2];
						String stairsProtectionImage = (String) p[4];

						String signLeakageImagePath;
						String signLeakageFilePath;
						String signLeakagePhotoPath = MyConstants.UPLOAD_SIGN_LEAKAGES;
						signLeakageFilePath = signLeakagePhotoPath + File.separator + decgenId + signLeakageImage;
						signLeakageImagePath = MyConstants.getImageAsBase64(signLeakageFilePath);

						String stairsProtectionImagePath;
						String stairsProtectionFilePath;
						String stairsProtectionPhotoPath = MyConstants.UPLOAD_STAIRS_PROTECTION;
						stairsProtectionFilePath = stairsProtectionPhotoPath + File.separator + decgenId
								+ stairsProtectionImage;
						stairsProtectionImagePath = MyConstants.getImageAsBase64(stairsProtectionFilePath);

						map.put("signLeakage", p[1]);
						map.put("stairsProtection", p[3]);
						map.put("ddugkyConfrence", p[5]);
						map.put("centerSafty", p[6]);
						map.put("signLeakageImage", signLeakageImagePath);
						map.put("stairsProtectionImage", stairsProtectionImagePath);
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

	public Response<Map<String, Object>> getElectricalWiringStandardDetails(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> tcToiletWashBasinList = null;

		String tcId = req.getTcId();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				tcToiletWashBasinList = repo.getElectricalWiringStandardList(Integer.parseInt(tcId),
						req.getSanctionOrder());
				if (tcToiletWashBasinList != null && tcToiletWashBasinList.size() != 0) {
					wrappedList = tcToiletWashBasinList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						long tcEcWireId = (long) p[0];
						String wireSecurityImage = (String) p[2];
						String switchBoardImage = (String) p[4];

						String wireSecurityImagePath;
						String wireSecurityFilePath;
						String wireSecurityPhotoPath = MyConstants.UPLOAD_WIRE_SECURITY;
						wireSecurityFilePath = wireSecurityPhotoPath + File.separator + tcEcWireId + wireSecurityImage;
						wireSecurityImagePath = MyConstants.getImageAsBase64(wireSecurityFilePath);

						String switchBoardImagePath;
						String switchBoardFilePath;
						String switchBoardPhotoPath = MyConstants.UPLOAD_SWITCH_BOARD;
						switchBoardFilePath = switchBoardPhotoPath + File.separator + tcEcWireId + switchBoardImage;
						switchBoardImagePath = MyConstants.getImageAsBase64(switchBoardFilePath);

						map.put("wireSecurity", p[1]);
						map.put("switchBoard", p[3]);
						map.put("wireSecurityImage", wireSecurityImagePath);
						map.put("switchBoardImage", switchBoardImagePath);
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

	public Response<Map<String, Object>> getSignagesAndInfoBoardDetails(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> tcToiletWashBasinList = null;

		String tcId = req.getTcId();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				tcToiletWashBasinList = repo.getSignagesAndInfoBoardDetailsList(Integer.parseInt(tcId),
						req.getSanctionOrder());
				if (tcToiletWashBasinList != null && tcToiletWashBasinList.size() != 0) {
					wrappedList = tcToiletWashBasinList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						long tcSignageInfoId = (long) p[0];
						String tcNameImage = (String) p[2];
						String activityAchivementImage = (String) p[4];
						String studentEntitlementImage = (String) p[6];
						String contactDetailsImage = (String) p[8];
						String basicInfoImage = (String) p[10];
						String codeConductImage = (String) p[12];
						String studentsAttendanceImage = (String) p[14];

						String tcNameImagePath;
						String tcNameFilePath;
						String tcNamePhotoPath = MyConstants.UPLOAD_TC_NAME;
						tcNameFilePath = tcNamePhotoPath + File.separator + tcSignageInfoId + tcNameImage;
						tcNameImagePath = MyConstants.getImageAsBase64(tcNameFilePath);

						String activityAchivementImagePath;
						String activityAchivementFilePath;
						String activityAchivementPhotoPath = MyConstants.UPLOAD_ACTIVITY_ACHIVEMENT;
						activityAchivementFilePath = activityAchivementPhotoPath + File.separator + tcSignageInfoId
								+ activityAchivementImage;
						activityAchivementImagePath = MyConstants.getImageAsBase64(activityAchivementFilePath);

						String studentEntitlementImagePath;
						String studentEntitlementFilePath;
						String studentEntitlementPhotoPath = MyConstants.UPLOAD_STUDENT_ENTITLEMENT;
						studentEntitlementFilePath = studentEntitlementPhotoPath + File.separator + tcSignageInfoId
								+ studentEntitlementImage;
						studentEntitlementImagePath = MyConstants.getImageAsBase64(studentEntitlementFilePath);

						String contactDetailsImagePath;
						String contactDetailsFilePath;
						String contactDetailsPhotoPath = MyConstants.UPLOAD_IMP_CONTACT_DETAIL;
						contactDetailsFilePath = contactDetailsPhotoPath + File.separator + tcSignageInfoId
								+ contactDetailsImage;
						contactDetailsImagePath = MyConstants.getImageAsBase64(contactDetailsFilePath);

						String basicInfoImagePath;
						String basicInfoFilePath;
						String basicInfoPhotoPath = MyConstants.UPLOAD_BASIC_INFO;
						basicInfoFilePath = basicInfoPhotoPath + File.separator + tcSignageInfoId + basicInfoImage;
						basicInfoImagePath = MyConstants.getImageAsBase64(basicInfoFilePath);

						String codeConductImagePath;
						String codeConductFilePath;
						String codeConductPhotoPath = MyConstants.UPLOAD_CODE_CONDUCT;
						codeConductFilePath = codeConductPhotoPath + File.separator + tcSignageInfoId
								+ codeConductImage;
						codeConductImagePath = MyConstants.getImageAsBase64(codeConductFilePath);

						String studentsAttendanceImagePath;
						String studentsAttendanceFilePath;
						String studentsAttendancePhotoPath = MyConstants.UPLOAD_STUDENT_ATTENDANCE_ENTITLEMENT;
						studentsAttendanceFilePath = studentsAttendancePhotoPath + File.separator + tcSignageInfoId
								+ studentsAttendanceImage;
						studentsAttendanceImagePath = MyConstants.getImageAsBase64(studentsAttendanceFilePath);

						map.put("tcName", p[1]);
						map.put("tcNameImage", tcNameImagePath);
						map.put("activityAchivement", p[3]);
						map.put("activityAchivementImage", activityAchivementImagePath);
						map.put("studentEntitlement", p[5]);
						map.put("studentEntitlementImage", studentEntitlementImagePath);
						map.put("contactDetails", p[7]);
						map.put("contactDetailsImage", contactDetailsImagePath);
						map.put("basicInfo", p[9]);
						map.put("basicInfoImage", basicInfoImagePath);
						map.put("codeConduct", p[11]);
						map.put("codeConductImage", codeConductImagePath);
						map.put("studentsAttendance", p[13]);
						map.put("studentsAttendanceImage", studentsAttendanceImagePath);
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

	public Response<Map<String, Object>> getIpEnabledcameraDetails(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> tcToiletWashBasinList = null;

		String tcId = req.getTcId();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				tcToiletWashBasinList = repo.getIpEnabledcameraDetailsList(Integer.parseInt(tcId),
						req.getSanctionOrder());
				if (tcToiletWashBasinList != null && tcToiletWashBasinList.size() != 0) {
					wrappedList = tcToiletWashBasinList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						long tcCameraId = (long) p[0];
						String centralMonitorImage = (String) p[2];
						String cctvConformanceImage = (String) p[4];
						String cctvStorageImage = (String) p[6];
						String dvrStaticIpImage = (String) p[8];

						String centralMonitorImagePath;
						String centralMonitorFilePath;
						String centralMonitorPhotoPath = MyConstants.UPLOAD_CENTRAL_MONITOR;
						centralMonitorFilePath = centralMonitorPhotoPath + File.separator + tcCameraId
								+ centralMonitorImage;
						centralMonitorImagePath = MyConstants.getImageAsBase64(centralMonitorFilePath);

						String cctvConformanceImagePath;
						String cctvConformanceFilePath;
						String cctvConformancePhotoPath = MyConstants.UPLOAD_CCTV_CONFORMANCE;
						cctvConformanceFilePath = cctvConformancePhotoPath + File.separator + tcCameraId
								+ cctvConformanceImage;
						cctvConformanceImagePath = MyConstants.getImageAsBase64(cctvConformanceFilePath);

						String cctvStorageImagePath;
						String cctvStorageFilePath;
						String cctvStoragePhotoPath = MyConstants.UPLOAD_CCTV_STORAGE;
						cctvStorageFilePath = cctvStoragePhotoPath + File.separator + tcCameraId + cctvStorageImage;
						cctvStorageImagePath = MyConstants.getImageAsBase64(cctvStorageFilePath);

						String dvrStaticIpImagePath;
						String dvrStaticIpFilePath;
						String dvrStaticIpPhotoPath = MyConstants.UPLOAD_DVR_STATICIP;
						dvrStaticIpFilePath = dvrStaticIpPhotoPath + File.separator + tcCameraId + dvrStaticIpImage;
						dvrStaticIpImagePath = MyConstants.getImageAsBase64(dvrStaticIpFilePath);

						map.put("centralMonitor", p[1]);
						map.put("cctvConformance", p[3]);
						map.put("cctvStorage", p[5]);
						map.put("dvrStaticIp", p[7]);
						map.put("ipEnable", p[9]);
						map.put("resolution", p[10]);
						map.put("videoStream", p[11]);
						map.put("remoteAccessBrowser", p[12]);
						map.put("simultaneousAccess", p[13]);
						map.put("supportedProtocol", p[14]);
						map.put("colorVideoAudit", p[15]);
						map.put("storageFacility", p[16]);
						map.put("centralMonitorImagePath", centralMonitorImagePath);
						map.put("cctvConformanceImagePath", cctvConformanceImagePath);
						map.put("cctvStorageImagePath", cctvStorageImagePath);
						map.put("dvrStaticIpImagePath", dvrStaticIpImagePath);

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

	public Response<Map<String, Object>> getCommonEquipmentDetails(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> tcToiletWashBasinList = null;

		String tcId = req.getTcId();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				tcToiletWashBasinList = repo.getCommonEquipmentList(Integer.parseInt(tcId), req.getSanctionOrder());
				if (tcToiletWashBasinList != null && tcToiletWashBasinList.size() != 0) {
					wrappedList = tcToiletWashBasinList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						long tcCommonEquipmentId = (long) p[0];
						String ecPowerBackupImage = (String) p[2];
						String biomatricDeviceInstallationImage = (String) p[4];
						String cctvMoniotrInstallImage = (String) p[6];
						String storageSecuringImage = (String) p[8];
						String printerScannerImage = (String) p[10];
						String digitalCameraImage = (String) p[12];
						String grievanceRegisterImage = (String) p[14];
						String minimumEquipmentImage = (String) p[16];
						String directionBoardImage = (String) p[18];

						String ecPowerBackupImagePath;
						String ecPowerBackupFilePath;
						String ecPowerBackupPhotoPath = MyConstants.UPLOAD_POWER_BACKUP;
						ecPowerBackupFilePath = ecPowerBackupPhotoPath + File.separator + tcCommonEquipmentId
								+ ecPowerBackupImage;
						ecPowerBackupImagePath = MyConstants.getImageAsBase64(ecPowerBackupFilePath);

						String biomatricDeviceInstallationImagePath;
						String biomatricDeviceInstallationFilePath;
						String biomatricDeviceInstallationPhotoPath = MyConstants.UPLOAD_BIOMATRIC_DEVICE;
						biomatricDeviceInstallationFilePath = biomatricDeviceInstallationPhotoPath + File.separator
								+ tcCommonEquipmentId + biomatricDeviceInstallationImage;
						biomatricDeviceInstallationImagePath = MyConstants
								.getImageAsBase64(biomatricDeviceInstallationFilePath);

						String cctvMoniotrInstallImagePath;
						String cctvMoniotrInstallFilePath;
						String cctvMoniotrInstallPhotoPath = MyConstants.UPLOAD_CCTV_MONITOR;
						cctvMoniotrInstallFilePath = cctvMoniotrInstallPhotoPath + File.separator + tcCommonEquipmentId
								+ cctvMoniotrInstallImage;
						cctvMoniotrInstallImagePath = MyConstants.getImageAsBase64(cctvMoniotrInstallFilePath);

						String storageSecuringImagePath;
						String storageSecuringFilePath;
						String storageSecuringPhotoPath = MyConstants.UPLOAD_DOCUMENT_STORAGE;
						storageSecuringFilePath = storageSecuringPhotoPath + File.separator + tcCommonEquipmentId
								+ storageSecuringImage;
						storageSecuringImagePath = MyConstants.getImageAsBase64(storageSecuringFilePath);

						String printerScannerImagePath;
						String printerScannerFilePath;
						String printerScannerPhotoPath = MyConstants.UPLOAD_PRINTER_SCANNER;
						printerScannerFilePath = printerScannerPhotoPath + File.separator + tcCommonEquipmentId
								+ printerScannerImage;
						printerScannerImagePath = MyConstants.getImageAsBase64(printerScannerFilePath);

						String digitalCameraImagePath;
						String digitalCameraFilePath;
						String digitalCameraPhotoPath = MyConstants.UPLOAD_DIGITAL_CAMERA;
						digitalCameraFilePath = digitalCameraPhotoPath + File.separator + tcCommonEquipmentId
								+ digitalCameraImage;
						digitalCameraImagePath = MyConstants.getImageAsBase64(digitalCameraFilePath);

						String grievanceRegisterImagePath;
						String grievanceRegisterFilePath;
						String grievanceRegisterPhotoPath = MyConstants.UPLOAD_GRIEVANCE_REGISTER;
						grievanceRegisterFilePath = grievanceRegisterPhotoPath + File.separator + tcCommonEquipmentId
								+ grievanceRegisterImage;
						grievanceRegisterImagePath = MyConstants.getImageAsBase64(grievanceRegisterFilePath);

						String minimumEquipmentImagePath;
						String minimumEquipmentFilePath;
						String minimumEquipmentPhotoPath = MyConstants.UPLOAD_MINIMUM_EQUIPMENT;
						minimumEquipmentFilePath = minimumEquipmentPhotoPath + File.separator + tcCommonEquipmentId
								+ minimumEquipmentImage;
						minimumEquipmentImagePath = MyConstants.getImageAsBase64(minimumEquipmentFilePath);

						String directionBoardImagePath;
						String directionBoardFilePath;
						String directionBoardPhotoPath = MyConstants.UPLOAD_DIRECTION_BOARD;
						directionBoardFilePath = directionBoardPhotoPath + File.separator + tcCommonEquipmentId
								+ directionBoardImage;
						directionBoardImagePath = MyConstants.getImageAsBase64(directionBoardFilePath);

						map.put("ecPowerBackup", p[1]);
						map.put("ecPowerBackupImage", ecPowerBackupImagePath);
						map.put("biomatricDeviceInstallation", p[3]);
						map.put("biomatricDeviceInstallationImage", biomatricDeviceInstallationImagePath);
						map.put("cctvMoniotrInstall", p[5]);
						map.put("cctvMoniotrInstallImage", cctvMoniotrInstallImagePath);
						map.put("storageSecuring", p[7]);
						map.put("storageSecuringImage", storageSecuringImagePath);
						map.put("printerScanner", p[9]);
						map.put("printerScannerImage", printerScannerImagePath);
						map.put("digitalCamera", p[11]);
						map.put("digitalCameraImage", digitalCameraImagePath);
						map.put("grievanceRegister", p[13]);
						map.put("grievanceRegisterImage", grievanceRegisterImagePath);
						map.put("minimumEquipment", p[15]);
						map.put("minimumEquipmentImage", minimumEquipmentImagePath);
						map.put("directionBoard", p[17]);
						map.put("directionBoardImage", directionBoardImagePath);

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

	public Response<Map<String, Object>> getAvailabilitySupportInfraDetails(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> tcToiletWashBasinList = null;

		String tcId = req.getTcId();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				tcToiletWashBasinList = repo.getAvailabilitySupportInfraList(Integer.parseInt(tcId),
						req.getSanctionOrder());
				if (tcToiletWashBasinList != null && tcToiletWashBasinList.size() != 0) {
					wrappedList = tcToiletWashBasinList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						long tcAvailSupportInfraId = (long) p[6];
						String drinkingWaterImage = (String) p[1];
						String fireFighterEquipImage = (String) p[3];
						String firstAidKitImage = (String) p[5];

						String drinkingWaterImagePath;
						String drinkingWaterFilePath;
						String drinkingWaterPhotoPath = MyConstants.UPLOAD_DRINKING_WATER;
						drinkingWaterFilePath = drinkingWaterPhotoPath + File.separator + tcAvailSupportInfraId
								+ drinkingWaterImage;
						drinkingWaterImagePath = MyConstants.getImageAsBase64(drinkingWaterFilePath);

						String fireFighterEquipImagePath;
						String fireFighterEquipFilePath;
						String fireFighterEquipPhotoPath = MyConstants.UPLOAD_FIRE_FIGHTING_EQUIPMENT;
						fireFighterEquipFilePath = fireFighterEquipPhotoPath + File.separator + tcAvailSupportInfraId
								+ fireFighterEquipImage;
						fireFighterEquipImagePath = MyConstants.getImageAsBase64(fireFighterEquipFilePath);

						String firstAidKitImagePath;
						String firstAidKitFilePath;
						String firstAidKitPhotoPath = MyConstants.UPLOAD_FIRST_AID_KIT;
						firstAidKitFilePath = firstAidKitPhotoPath + File.separator + tcAvailSupportInfraId
								+ firstAidKitImage;
						firstAidKitImagePath = MyConstants.getImageAsBase64(firstAidKitFilePath);

						map.put("drinkingWater", p[0]);
						map.put("drinkingWaterImage", drinkingWaterImagePath);
						map.put("fireFighterEquip", p[2]);
						map.put("fireFighterEquipImage", fireFighterEquipImagePath);
						map.put("firstAidKit", p[4]);
						map.put("firstAidKitImage", firstAidKitImagePath);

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

	public Response<Map<String, Object>> getAvailabilityStandardFormsDetails(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> tcToiletWashBasinList = null;

		String tcId = req.getTcId();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				tcToiletWashBasinList = repo.getTrainingCenterStandardFormList(Integer.parseInt(tcId),
						req.getSanctionOrder());
				if (tcToiletWashBasinList != null && tcToiletWashBasinList.size() != 0) {
					wrappedList = tcToiletWashBasinList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("trainingPlan", p[0]);
						map.put("aclp", p[1]);
						map.put("batchJobTrainingPlan", p[2]);
						map.put("tabletsDistribution", p[3]);
						map.put("studentEntitlement", p[4]);
						map.put("dulySignedformProof", p[5]);
						map.put("dulySignedformProofApplicable", p[6]);
						map.put("deployedStaffSumm", p[7]);
						map.put("trainerProfile", p[8]);
						map.put("candidateIdTemp", p[9]);
						map.put("indexInvdcandidateDossier", p[10]);
						map.put("parentsConsentForm", p[11]);
						map.put("candidateAttendRegBio", p[12]);
						map.put("trainersAttendRegBoi", p[13]);
						map.put("candidateChecklistItem", p[14]);
						map.put("prfEvelPlanCandidate", p[15]);
						map.put("prfEvelPlanTrainers", p[16]);
						map.put("evaluationAssessmentSumm", p[17]);
						map.put("tadaCalcRecord", p[18]);
						map.put("trainingCertificate", p[19]);
						map.put("trainingCompCertDisbRecord", p[20]);
						map.put("equipmentList", p[21]);
						map.put("tafEquipment", p[22]);
						map.put("dailyFailureItemReport", p[23]);
						map.put("days15Summery", p[24]);
						map.put("tcInspection", p[25]);
						map.put("ipEnabledCamera", p[26]);
						map.put("candidateCertificateAsmt", p[27]);
						map.put("letterToMobilizationPlan", p[28]);
						map.put("letterFromMobilizationPlan", p[29]);
						map.put("candidateOnFieldReg", p[30]);
						map.put("aptitudeTest", p[31]);
						map.put("tradeCounselling", p[32]);
						map.put("candidateAppForm", p[33]);
						map.put("enrolledCandidateList", p[34]);
						map.put("candidateAfterBatchFreeze", p[35]);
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

	public Response<Map<String, Object>> getAcademicRoomDetails(Request req, HttpServletRequest request,
			HttpServletResponse res) {

		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> tcToiletWashBasinList = null;

		String tcId = req.getTcId();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				tcToiletWashBasinList = repo.getAcademicRoomDetails(Integer.parseInt(tcId), req.getRoomNo(),
						req.getRoomType().trim(), req.getSanctionOrder());
				if (tcToiletWashBasinList != null && tcToiletWashBasinList.size() != 0) {
					wrappedList = tcToiletWashBasinList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						long academicId = (long) p[0];
						// String roomType = (String) p[1];

						String lanEnabledImage = (String) p[3];
						String lanEnabledImagePath = "N/A";
						String lanEnabledFilePath;
						String lanEnabledPhotoPath = MyConstants.UPLOAD_LAN_ENABLE_COMPUTER;
						lanEnabledFilePath = lanEnabledPhotoPath + File.separator + academicId + lanEnabledImage;
						if (lanEnabledFilePath != null) {
							lanEnabledImagePath = MyConstants.getImageAsBase64(lanEnabledFilePath);
						}

						String internetConnectionImage = (String) p[5];
						String internetConnectionImagePath = "N/A";
						String internetConnectionFilePath;
						String internetConnectionPhotoPath = MyConstants.UPLOAD_INTERNET_CONNECTION;
						internetConnectionFilePath = internetConnectionPhotoPath + File.separator + academicId
								+ internetConnectionImage;
						if (internetConnectionFilePath != null) {
							internetConnectionImagePath = MyConstants.getImageAsBase64(internetConnectionFilePath);
						}

						String typingTuterCompImage = (String) p[7];
						String typingTuterCompImagePath = "N/A";
						String typingTuterCompFilePath;
						String typingTuterCompPhotoPath = MyConstants.UPLOAD_TYPING_TUTER_COMPUTERS;
						typingTuterCompFilePath = typingTuterCompPhotoPath + File.separator + academicId
								+ typingTuterCompImage;
						if (typingTuterCompFilePath != null) {
							typingTuterCompImagePath = MyConstants.getImageAsBase64(typingTuterCompFilePath);
						}

						String tabletImage = (String) p[9];
						String tabletImagePath = "N/A";
						String tabletFilePath;
						String tabletPhotoPath = MyConstants.UPLOAD_TABLETS;
						tabletFilePath = tabletPhotoPath + File.separator + academicId + tabletImage;
						if (tabletFilePath != null) {
							tabletImagePath = MyConstants.getImageAsBase64(tabletFilePath);
						}

						String officeTableImage = (String) p[11];
						String officeTableImagePath = "N/A";
						String officeTableFilePath;
						String officeTablePhotoPath = MyConstants.UPLOAD_OFFICE_TABLES;
						officeTableFilePath = officeTablePhotoPath + File.separator + academicId + officeTableImage;
						if (officeTableFilePath != null) {
							officeTableImagePath = MyConstants.getImageAsBase64(officeTableFilePath);
						}

						String officeChairImage = (String) p[13];
						String officeChairImagePath = "N/A";
						String officeChairFilePath;
						String officeChairPhotoPath = MyConstants.UPLOAD_OFFICE_CHAIR;
						officeChairFilePath = officeChairPhotoPath + File.separator + academicId + officeChairImage;
						if (officeChairFilePath != null) {
							officeChairImagePath = MyConstants.getImageAsBase64(officeChairFilePath);
						}

						String officeComputerImage = (String) p[15];
						String officeComputerImagePath = "N/A";
						String officeComputerFilePath;
						String officeComputerPhotoPath = MyConstants.UPLOAD_OFFICE_COMPUTERS_TABLES;
						officeComputerFilePath = officeComputerPhotoPath + File.separator + academicId
								+ officeComputerImage;
						if (officeComputerFilePath != null) {
							officeComputerImagePath = MyConstants.getImageAsBase64(officeComputerFilePath);
						}

						String domainEquipmentImage = (String) p[17];
						String domainEquipmentImagePath = "N/A";
						String domainEquipmentFilePath;
						String domainEquipmentPhotoPath = MyConstants.UPLOAD_DOMAIN_RELATED_EQUIPMENT;
						domainEquipmentFilePath = domainEquipmentPhotoPath + File.separator + academicId
								+ domainEquipmentImage;
						if (domainEquipmentFilePath != null) {
							domainEquipmentImagePath = MyConstants.getImageAsBase64(domainEquipmentFilePath);
						}

						String secureDocumentStorageImage = (String) p[19];
						String secureDocumentStorageImagePath = "N/A";
						String secureDocumentStorageFilePath;
						String secureDocumentStoragePhotoPath = MyConstants.UPLOAD_STORAGE_SECURING_DOCUMENT;
						secureDocumentStorageFilePath = secureDocumentStoragePhotoPath + File.separator + academicId
								+ secureDocumentStorageImage;
						if (secureDocumentStorageFilePath != null) {
							secureDocumentStorageImagePath = MyConstants
									.getImageAsBase64(secureDocumentStorageFilePath);
						}

						String roofTypeImage = (String) p[21];
						String roofTypeImagePath = "N/A";
						String roofTypeFilePath;
						String roofTypePhotoPath = MyConstants.UPLOAD_ROOF_TYPE;
						roofTypeFilePath = roofTypePhotoPath + File.separator + academicId + roofTypeImage;
						if (roofTypeFilePath != null) {
							roofTypeImagePath = MyConstants.getImageAsBase64(roofTypeFilePath);
						}

						String falseCeilingImage = (String) p[23];
						String falseCeilingImagePath = "N/A";
						String falseCeilingFilePath;
						String falseCeilingPhotoPath = MyConstants.UPLOAD_FALSE_CEILING;
						falseCeilingFilePath = falseCeilingPhotoPath + File.separator + academicId + falseCeilingImage;
						if (falseCeilingFilePath != null) {
							falseCeilingImagePath = MyConstants.getImageAsBase64(falseCeilingFilePath);
						}

						String ceilingHeightImage = (String) p[25];
						String ceilingHeightImagePath = "N/A";
						String ceilingHeightFilePath;
						String ceilingHeightPhotoPath = MyConstants.UPLOAD_CEILING_HEIGHT;
						ceilingHeightFilePath = ceilingHeightPhotoPath + File.separator + academicId
								+ ceilingHeightImage;
						if (ceilingHeightFilePath != null) {
							ceilingHeightImagePath = MyConstants.getImageAsBase64(ceilingHeightFilePath);
						}

						String ventilationAreaImage = (String) p[27];
						String ventilationAreaImagePath = "N/A";
						String ventilationAreaFilePath;
						String ventilationAreaPhotoPath = MyConstants.UPLOAD_VENTILATION_AREA;
						ventilationAreaFilePath = ventilationAreaPhotoPath + File.separator + academicId
								+ ventilationAreaImage;
						if (ventilationAreaFilePath != null) {
							ventilationAreaImagePath = MyConstants.getImageAsBase64(ventilationAreaFilePath);
						}

						String soundLevelImage = (String) p[30];
						String soundLevelImagePath = "N/A";
						String soundLevelFilePath;
						String soundLevelPhotoPath = MyConstants.UPLOAD_SOUND_LEVEL;
						soundLevelFilePath = soundLevelPhotoPath + File.separator + academicId + soundLevelImage;
						if (soundLevelFilePath != null) {
							soundLevelImagePath = MyConstants.getImageAsBase64(soundLevelFilePath);
						}

						String centerSoundProofImage = (String) p[32];
						String centerSoundProofImagePath = "N/A";
						String centerSoundProofFilePath;
						String centerSoundProofPhotoPath = MyConstants.UPLOAD_SOUND_PROOF;
						centerSoundProofFilePath = centerSoundProofPhotoPath + File.separator + academicId
								+ centerSoundProofImage;
						if (centerSoundProofFilePath != null) {
							centerSoundProofImagePath = MyConstants.getImageAsBase64(centerSoundProofFilePath);
						}

						String roomInfoBoardImage = (String) p[34];
						String roomInfoBoardImagePath = "N/A";
						String roomInfoBoardFilePath;
						String roomInfoBoardPhotoPath = MyConstants.UPLOAD_ROOM_INFOBOARD;
						roomInfoBoardFilePath = roomInfoBoardPhotoPath + File.separator + academicId
								+ roomInfoBoardImage;
						if (roomInfoBoardFilePath != null) {
							roomInfoBoardImagePath = MyConstants.getImageAsBase64(roomInfoBoardFilePath);
						}

						String internalSignageImage = (String) p[36];
						String internalSignageImagePath = "N/A";
						String internalSignageFilePath;
						String internalSignagePhotoPath = MyConstants.UPLOAD_INTERNAL_SIGNAGE;
						internalSignageFilePath = internalSignagePhotoPath + File.separator + academicId
								+ internalSignageImage;
						if (internalSignageFilePath != null) {
							internalSignageImagePath = MyConstants.getImageAsBase64(internalSignageFilePath);
						}

						String audioCameraImage = (String) p[38];
						String audioCameraImagePath = "N/A";
						String audioCameraFilePath;
						String audioCameraPhotoPath = MyConstants.UPLOAD_AUDIO_CAMERA;
						audioCameraFilePath = audioCameraPhotoPath + File.separator + academicId + audioCameraImage;
						if (audioCameraFilePath != null) {
							audioCameraImagePath = MyConstants.getImageAsBase64(audioCameraFilePath);
						}

						String printerScannerImage = (String) p[40];
						String printerScannerImagePath = "N/A";
						String printerScannerFilePath;
						String printerScannerPhotoPath = MyConstants.UPLOAD_PRINTER_SCANNER_ACADEMIC;
						printerScannerFilePath = printerScannerPhotoPath + File.separator + academicId
								+ printerScannerImage;
						if (printerScannerFilePath != null) {
							printerScannerImagePath = MyConstants.getImageAsBase64(printerScannerFilePath);
						}

						String digitalCameraImage = (String) p[42];
						String digitalCameraImagePath = "N/A";
						String digitalCameraFilePath;
						String digitalCameraPhotoPath = MyConstants.UPLOAD_DIGITAL_CAMERA_ACADEMIC;
						digitalCameraFilePath = digitalCameraPhotoPath + File.separator + academicId
								+ digitalCameraImage;
						if (digitalCameraFilePath != null) {
							digitalCameraImagePath = MyConstants.getImageAsBase64(digitalCameraFilePath);
						}

						String digitalProjectorImage = (String) p[44];
						String digitalProjectorImagePath = "N/A";
						String digitalProjectorFilePath;
						String digitalProjectorPhotoPath = MyConstants.UPLOAD_DIGITAL_PROJECTOR;
						digitalProjectorFilePath = digitalProjectorPhotoPath + File.separator + academicId
								+ digitalProjectorImage;
						if (digitalProjectorFilePath != null) {
							digitalProjectorImagePath = MyConstants.getImageAsBase64(digitalProjectorFilePath);
						}

						String candidateChairImage = (String) p[46];
						String candidateChairImagePath = "N/A";
						String candidateChairFilePath;
						String candidateChairPhotoPath = MyConstants.UPLOAD_CANDIDATE_CHAIR;
						candidateChairFilePath = candidateChairPhotoPath + File.separator + academicId
								+ candidateChairImage;
						if (candidateChairFilePath != null) {
							candidateChairImagePath = MyConstants.getImageAsBase64(candidateChairFilePath);
						}

						String trainerChairImage = (String) p[48];
						String trainerChairImagePath = "N/A";
						String trainerChairFilePath;
						String trainerChairPhotoPath = MyConstants.UPLOAD_TRAINER_CHAIR;
						trainerChairFilePath = trainerChairPhotoPath + File.separator + academicId + trainerChairImage;
						if (trainerChairFilePath != null) {
							trainerChairImagePath = MyConstants.getImageAsBase64(trainerChairFilePath);
						}

						String trainerTableImage = (String) p[50];
						String trainerTableImagePath = "N/A";
						String trainerTableFilePath;
						String trainerTablePhotoPath = MyConstants.UPLOAD_TRAINER_TABLE;
						trainerTableFilePath = trainerTablePhotoPath + File.separator + academicId + trainerTableImage;
						if (trainerTableFilePath != null) {
							trainerTableImagePath = MyConstants.getImageAsBase64(trainerTableFilePath);
						}

						String writingBoardImage = (String) p[52];
						String writingBoardImagePath = "N/A";
						String writingBoardFilePath;
						String writingBoardPhotoPath = MyConstants.UPLOAD_WRITING_BOARD;
						writingBoardFilePath = writingBoardPhotoPath + File.separator + academicId + writingBoardImage;
						if (writingBoardFilePath != null) {
							writingBoardImagePath = MyConstants.getImageAsBase64(writingBoardFilePath);
						}

						String lightsImage = (String) p[54];
						String lightsImagePath = "N/A";
						String lightsFilePath;
						String lightsPhotoPath = MyConstants.UPLOAD_ACADEMIC_LIGHT;
						lightsFilePath = lightsPhotoPath + File.separator + academicId + lightsImage;
						if (lightsFilePath != null) {
							lightsImagePath = MyConstants.getImageAsBase64(lightsFilePath);
						}

						String fansImage = (String) p[56];
						String fansImagePath = "N/A";
						String fansFilePath;
						String fansPhotoPath = MyConstants.UPLOAD_ACADEMIC_FANS;
						fansFilePath = fansPhotoPath + File.separator + academicId + fansImage;
						if (fansFilePath != null) {
							fansImagePath = MyConstants.getImageAsBase64(fansFilePath);
						}

						String ecPowerBackupImage = (String) p[58];
						String ecPowerBackupImagePath = "N/A";
						String ecPowerBackupFilePath;
						String ecPowerBackupPhotoPath = MyConstants.UPLOAD_ELECTRIC_POWER_BACKUP;
						ecPowerBackupFilePath = ecPowerBackupPhotoPath + File.separator + academicId
								+ ecPowerBackupImage;
						if (ecPowerBackupFilePath != null) {
							ecPowerBackupImagePath = MyConstants.getImageAsBase64(ecPowerBackupFilePath);
						}

						String roomsPhotographsImage = (String) p[60];
						String roomsPhotographsImagePath = "N/A";
						String roomsPhotographsFilePath;
						String roomsPhotographsPhotoPath = MyConstants.UPLOAD_ROOM_PHOTOS;

						roomsPhotographsFilePath = roomsPhotographsPhotoPath + academicId + roomsPhotographsImage;

						if (roomsPhotographsFilePath != null) {
							roomsPhotographsImagePath = MyConstants.getImageAsBase64(roomsPhotographsFilePath);
						}

						String airConditionRoomImage = (String) p[62];
						String airConditionRoomImagePath = "N/A";
						String airConditionRoomFilePath;
						String airConditionRoomPhotoPath = MyConstants.UPLOAD_AIR_CONDITION_ROOM;

						airConditionRoomFilePath = airConditionRoomPhotoPath + File.separator + academicId
								+ airConditionRoomImage;
						if (airConditionRoomFilePath != null) {
							airConditionRoomImagePath = MyConstants.getImageAsBase64(airConditionRoomFilePath);
						}

						map.put("lanEnabled", p[2]);
						map.put("lanEnabledImage", lanEnabledImagePath);
						map.put("internetConnection", p[4]);
						map.put("internetConnectionImage", internetConnectionImagePath);
						map.put("typingTuterComp", p[6]);
						map.put("typingTuterCompImage", typingTuterCompImagePath);
						map.put("tablet", p[8]);
						map.put("tabletImage", tabletImagePath);
						map.put("officeTable", p[10]);
						map.put("officeTableImage", officeTableImagePath);
						map.put("officeChair", p[12]);
						map.put("officeChairImage", officeChairImagePath);
						map.put("officeComputer", p[14]);
						map.put("officeComputerImagePath", officeComputerImagePath);
						map.put("domainEquipment", p[16]);
						map.put("domainEquipmentImage", domainEquipmentImagePath);
						map.put("secureDocumentStorage", p[18]);
						map.put("secureDocumentStorageImage", secureDocumentStorageImagePath);
						map.put("roofType", p[20]);
						map.put("roofTypeImage", roofTypeImagePath);
						map.put("falseCeiling", p[22]);
						map.put("falseCeilingImage", falseCeilingImagePath);
						map.put("ceilingHeight", p[24]);
						map.put("ceilingHeightImage", ceilingHeightImagePath);
						map.put("ventilationArea", p[26]);
						map.put("ventilationAreaImage", ventilationAreaImagePath);
						map.put("sounfLevelSpecific", p[28]);
						map.put("soundLevel", p[29]);
						map.put("soundLevelImage", soundLevelImagePath);
						map.put("centerSoundProof", p[31]);
						map.put("centerSoundProofImage", centerSoundProofImagePath);
						map.put("roomInfoBoard", p[33]);
						map.put("roomInfoBoardImage", roomInfoBoardImagePath);
						map.put("internalSignage", p[35]);
						map.put("internalSignageImage", internalSignageImagePath);
						map.put("audioCamera", p[37]);
						map.put("audioCameraImage", audioCameraImagePath);
						map.put("printerScanner", p[39]);
						map.put("printerScannerImage", printerScannerImagePath);
						map.put("digitalCamera", p[41]);
						map.put("digitalCameraImage", digitalCameraImagePath);
						map.put("digitalProjector", p[43]);
						map.put("digitalProjectorImage", digitalProjectorImagePath);
						map.put("candidateChair", p[45]);
						map.put("candidateChairImage", candidateChairImagePath);
						map.put("trainerChair", p[47]);
						map.put("trainerChairImage", trainerChairImagePath);
						map.put("trainerTable", p[49]);
						map.put("trainerTableImage", trainerTableImagePath);
						map.put("writingBoard", p[51]);
						map.put("writingBoardImage", writingBoardImagePath);
						map.put("lights", p[53]);
						map.put("lightsImage", lightsImagePath);
						map.put("fans", p[55]);
						map.put("fansImage", fansImagePath);
						map.put("ecPowerBackup", p[57]);
						map.put("ecPowerBackupImage", ecPowerBackupImagePath);
						map.put("roomsPhotographs", p[59]);
						map.put("roomsPhotographsImage", roomsPhotographsImagePath);
						map.put("airConditionRoom", p[61]);
						map.put("airConditionRoomImage", airConditionRoomImagePath);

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

	@Transactional
	public Response<Map<String, Object>> trainingCenterFinalInsert(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		List<Object[]> sectionList = null;
		List<Object[]> capacityList = null;
		int totalCapacity = 0;
		int maleCapacity = 0;
		int femaleCapacity = 0;
		int finalcapacity = 0;
		int trainingCenterId = Integer.parseInt(req.getTcId());
		try {
			if (appStatusFlag) {
				sectionList = repo.getSectionCompletionList(trainingCenterId, req.getSanctionOrder());
				if (sectionList != null && sectionList.size() != 0) {
					for (int i = 0; i < sectionList.size(); i++) {
						Long ipSection = Long.parseLong(sectionList.get(i)[0].toString());
						Long wireSection = Long.parseLong(sectionList.get(i)[1].toString());
						Long gdSection = Long.parseLong(sectionList.get(i)[2].toString());
						Long signSection = Long.parseLong(sectionList.get(i)[3].toString());
						Long ceSection = Long.parseLong(sectionList.get(i)[4].toString());
						Long biSection = Long.parseLong(sectionList.get(i)[5].toString());
						Long asiSection = Long.parseLong(sectionList.get(i)[6].toString());
						Long doaSection = Long.parseLong(sectionList.get(i)[7].toString());
						Long twbSection = Long.parseLong(sectionList.get(i)[8].toString());
						Long aadSection = Long.parseLong(sectionList.get(i)[9].toString());

						if (ipSection == 0 || wireSection == 0 || gdSection == 0 || signSection == 0 || ceSection == 0
								|| biSection == 0 || asiSection == 0 || doaSection == 0 || twbSection == 0
								|| aadSection == 0) {

							response.setResponseCode(MyConstants.dataCodeErr);
							response.setResponseDesc("Please complete all section first.");
						} else {

							capacityList = repo.getTotalCapacityOfTrainingCenter(trainingCenterId,
									req.getSanctionOrder());
							if (capacityList != null && capacityList.size() != 0) {
								for (int j = 0; j < capacityList.size(); j++) {
									finalcapacity = (int) capacityList.get(j)[0];
									totalCapacity = (int) capacityList.get(j)[1];
									maleCapacity = (int) capacityList.get(j)[2];
									femaleCapacity = (int) capacityList.get(j)[3];

								}

							}

							if (finalcapacity == 0) {
								response.setResponseCode(MyConstants.dataCodeErr);
								response.setResponseDesc(
										"Please fill all required training center details, otherwise the final capacity will remain 0.");
								return response;
							}

							repo.setFinalCapacityOfTrainingCenter(finalcapacity, trainingCenterId,
									req.getSanctionOrder());
							repo.setTotalCapacityOfTrainingCenter(totalCapacity, trainingCenterId,
									req.getSanctionOrder());
							repo.setMaleCapacityOfTrainingCenter(maleCapacity, trainingCenterId,
									req.getSanctionOrder());
							repo.setFemaleTotalCapacityOfTrainingCenter(femaleCapacity, trainingCenterId,
									req.getSanctionOrder());
							repo.updateTrainingCenterSubmissionStatus(trainingCenterId, req.getSanctionOrder());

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

	@Transactional
	public Response<Map<String, Object>> insertQTeamVerification(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String loginId = req.getLoginId();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
		int trainingCenterId = Integer.parseInt(req.getTcId());
		String userId = "DDUGKYUSER";
		try {
			if (appStatusFlag) {

				if (loginId.equals(userId)) {
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc("Details Saved Successfully.");
					return response;
				}
				if (trainingCenterId != 0) {
					TrainingCenterQteamVerification instance = qteamVerifRepo
							.getQTeamVerificationInstance(trainingCenterId, req.getSanctionOrder());
					if (instance == null) {
						TrainingCenterQteamVerification obj = new TrainingCenterQteamVerification();

						obj.setTcId(trainingCenterId);
						obj.setSanctionOrder(req.getSanctionOrder());
						obj.setImeiNo(req.getImeiNo());
						obj.setOrgId(logvo.getOrgId());
						obj.setHrId(Integer.parseInt(logvo.getHrId()));
						obj.setEntityCode(logvo.getEntityCode());
						obj.setCreatedBy(loginId);
						obj.setCreatedOn(currentTimestamp);

						obj.setTcInfoRemark(req.getTcInfoRemark());
						obj.setTcInfoStatus(req.getTcInfoStatus());
						obj.setTcInfraRemark(req.getTcInfraRemark());
						obj.setTcInfraStatus(req.getTcInfraStatus());
						obj.setTcAcademicRemark(req.getTcAcademicRemark());
						obj.setTcAcademicStatus(req.getTcAcademicStatus());
						obj.setTcToiletRemark(req.getTcToiletRemark());
						obj.setTcToiletStatus(req.getTcToiletStatus());
						obj.setTcDescOtherAreaRemark(req.getTcDescOtherAreaRemark());
						obj.setTcDescOtherAreaStatus(req.getTcDescOtherAreaStatus());
						obj.setTcLearningMaterialRemark(req.getTcLearningMaterialRemark());
						obj.setTcLearningMaterialStatus(req.getTcLearningMaterialStatus());
						obj.setTcGdRemark(req.getTcGdRemark());
						obj.setTcGdStatus(req.getTcGdStatus());
						obj.setTcEcWiringRemark(req.getTcEcWiringRemark());
						obj.setTcEcWiringStatus(req.getTcEcWiringStatus());
						obj.setTcSignageInfoRemark(req.getTcSignageInfoRemark());
						obj.setTcSignageInfoStatus(req.getTcSignageInfoStatus());
						obj.setTcIpEnableRemark(req.getTcIpEnableRemark());
						obj.setTcIpEnableStatus(req.getTcIpEnableStatus());
						obj.setTcCommonEquipmentRemark(req.getTcCommonEquipmentRemark());
						obj.setTcCommonEquipmentStatus(req.getTcCommonEquipmentStatus());
						obj.setTcSupportInfraRemark(req.getTcSupportInfraRemark());
						obj.setTcSupportInfraStatus(req.getTcSupportInfraStatus());
						obj.setTcStandardFormRemark(req.getTcStandardFormRemark());
						obj.setTcStandardFormStatus(req.getTcStandardFormStatus());
						obj.setLatitude(req.getLatitude());
						obj.setLongitude(req.getLongitude());

						qteamVerifRepo.save(obj);

						boolean modify = Stream
								.of(req.getTcInfoStatus(), req.getTcInfraStatus(), req.getTcAcademicStatus(),
										req.getTcToiletStatus(), req.getTcDescOtherAreaStatus(),
										req.getTcLearningMaterialStatus(), req.getTcGdStatus(),
										req.getTcEcWiringStatus(), req.getTcSignageInfoStatus(),
										req.getTcIpEnableStatus(), req.getTcCommonEquipmentStatus(),
										req.getTcSupportInfraStatus(), req.getTcStandardFormStatus())
								.anyMatch(s -> "M".equalsIgnoreCase(s));

						if (modify) {
							qteamVerifRepo.updateTrainingCenterQteamModifyStatus(trainingCenterId,
									req.getSanctionOrder());
						} else {
							qteamVerifRepo.updateTrainingCenterQteamSubmissionStatus(trainingCenterId,
									req.getSanctionOrder());
						}

					} else {

						instance.setImeiNo(req.getImeiNo());
						instance.setUpdatedBy(loginId);
						instance.setUpdatedOn(currentTimestamp);
						instance.setTcInfoRemark(req.getTcInfoRemark());
						instance.setTcInfoStatus(req.getTcInfoStatus());
						instance.setTcInfraRemark(req.getTcInfraRemark());
						instance.setTcInfraStatus(req.getTcInfraStatus());
						instance.setTcAcademicRemark(req.getTcAcademicRemark());
						instance.setTcAcademicStatus(req.getTcAcademicStatus());
						instance.setTcToiletRemark(req.getTcToiletRemark());
						instance.setTcToiletStatus(req.getTcToiletStatus());
						instance.setTcDescOtherAreaRemark(req.getTcDescOtherAreaRemark());
						instance.setTcDescOtherAreaStatus(req.getTcDescOtherAreaStatus());
						instance.setTcLearningMaterialRemark(req.getTcLearningMaterialRemark());
						instance.setTcLearningMaterialStatus(req.getTcLearningMaterialStatus());
						instance.setTcGdRemark(req.getTcGdRemark());
						instance.setTcGdStatus(req.getTcGdStatus());
						instance.setTcEcWiringRemark(req.getTcEcWiringRemark());
						instance.setTcEcWiringStatus(req.getTcEcWiringStatus());
						instance.setTcSignageInfoRemark(req.getTcSignageInfoRemark());
						instance.setTcSignageInfoStatus(req.getTcSignageInfoStatus());
						instance.setTcIpEnableRemark(req.getTcIpEnableRemark());
						instance.setTcIpEnableStatus(req.getTcIpEnableStatus());
						instance.setTcCommonEquipmentRemark(req.getTcCommonEquipmentRemark());
						instance.setTcCommonEquipmentStatus(req.getTcCommonEquipmentStatus());
						instance.setTcSupportInfraRemark(req.getTcSupportInfraRemark());
						instance.setTcSupportInfraStatus(req.getTcSupportInfraStatus());
						instance.setTcStandardFormRemark(req.getTcStandardFormRemark());
						instance.setTcStandardFormStatus(req.getTcStandardFormStatus());
						instance.setLatitude(req.getLatitude());
						instance.setLongitude(req.getLongitude());

						qteamVerifRepo.save(instance);

						if (req.getTcInfoStatus().trim().equals("M") || req.getTcInfraStatus().trim().equals("M")
								|| req.getTcAcademicStatus().trim().equals("M")
								|| req.getTcToiletStatus().trim().equals("M")
								|| req.getTcDescOtherAreaStatus().trim().equals("M")
								|| req.getTcLearningMaterialStatus().trim().equals("M")
								|| req.getTcGdStatus().trim().equals("M")
								|| req.getTcEcWiringStatus().trim().equals("M")
								|| req.getTcSignageInfoStatus().trim().equals("M")
								|| req.getTcIpEnableStatus().trim().equals("M")
								|| req.getTcCommonEquipmentStatus().trim().equals("M")
								|| req.getTcSupportInfraStatus().trim().equals("M")
								|| req.getTcStandardFormStatus().trim().equals("M")) {
							qteamVerifRepo.updateTrainingCenterQteamModifyStatus(trainingCenterId,
									req.getSanctionOrder());

						} else {
							qteamVerifRepo.updateTrainingCenterQteamSubmissionStatus(trainingCenterId,
									req.getSanctionOrder());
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

	@Transactional
	public Response<Map<String, Object>> insertSrlmVerification(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res) {

		Response<Map<String, Object>> response = new Response<>();

		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (!appStatusFlag) {
				response.setResponseCode(MyConstant.appVersionCodeErr);
				response.setResponseDesc(MyConstant.appVersionNameErr);
				return response;
			}

			int trainingCenterId = Integer.parseInt(req.getTcId());
			if (trainingCenterId == 0) {
				response.setResponseCode(MyConstants.dataCodeErr);
				response.setResponseDesc("Training Center Id Not Found.");
				return response;
			}

			Timestamp currentTimestamp = Timestamp.from(Instant.now());
			String loginId = req.getLoginId();

			int finalCapacity = repo.getFinalCapacity(trainingCenterId, req.getSanctionOrder().trim());

			
			boolean modify = Stream.of(req.getTcInfoStatus(), req.getTcInfraStatus(), req.getTcAcademicStatus(),
					req.getTcToiletStatus(), req.getTcDescOtherAreaStatus(), req.getTcLearningMaterialStatus(),
					req.getTcGdStatus(), req.getTcEcWiringStatus(), req.getTcSignageInfoStatus(),
					req.getTcIpEnableStatus(), req.getTcCommonEquipmentStatus(), req.getTcSupportInfraStatus(),
					req.getTcStandardFormStatus()).anyMatch(s -> "M".equalsIgnoreCase(s));

			TrainingCenterSRLMVerification instance = srlmRepo.getSrlmVerificationInstance(trainingCenterId,
					req.getSanctionOrder());

			if (instance == null) {
				instance = new TrainingCenterSRLMVerification();

				instance.setTcId(trainingCenterId);
				instance.setSanctionOrder(req.getSanctionOrder());
				instance.setOrgId(logvo.getOrgId());
				instance.setHrId(Integer.parseInt(logvo.getHrId()));
				instance.setEntityCode(logvo.getEntityCode());
				instance.setCreatedBy(loginId);
				instance.setCreatedOn(currentTimestamp);
			} else {
				instance.setUpdatedBy(loginId);
				instance.setUpdatedOn(currentTimestamp);
			}

			// Common fields
			instance.setImeiNo(req.getImeiNo());
			instance.setTcInfoRemark(req.getTcInfoRemark());
			instance.setTcInfoStatus(req.getTcInfoStatus());
			instance.setTcInfraRemark(req.getTcInfraRemark());
			instance.setTcInfraStatus(req.getTcInfraStatus());
			instance.setTcAcademicRemark(req.getTcAcademicRemark());
			instance.setTcAcademicStatus(req.getTcAcademicStatus());
			instance.setTcToiletRemark(req.getTcToiletRemark());
			instance.setTcToiletStatus(req.getTcToiletStatus());
			instance.setLatitude(req.getLatitude());
			instance.setLongitude(req.getLongitude());
			instance.setTcCapacityBySrlm(req.getTcCapacityBySrlm());
			instance.setCapacityRemark(req.getCapacityRemark());

			if (modify) {
				srlmRepo.updateTrainingCenterSrlmModifyStatus(trainingCenterId, req.getSanctionOrder());
				srlmRepo.save(instance);
			} else {
				
				if (finalCapacity == 0 || req.getTcCapacityBySrlm() == 0) {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc("Training center can not be approved by 0 capacity.");
					return response;
				}else {
					srlmRepo.updateTrainingCenterSrlmSubmissionStatus(trainingCenterId, req.getSanctionOrder());
					repo.updateFinalCapacityOfTrainingCenter(req.getTcCapacityBySrlm(), finalCapacity, trainingCenterId,
							req.getSanctionOrder());
					
					srlmRepo.save(instance);
				}				
				
			}

			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc("Details Saved Successfully.");

		} catch (Exception e) {

			// Important for debugging
			e.printStackTrace();

			throw new RuntimeException("Error while saving SRLM verification", e);
		}

		return response;
	}

//	public Response<Map<String, Object>> insertSrlmVerification(TrainingCenterBean req, HttpServletRequest request,
//			HttpServletResponse res) {
//		Response<Map<String, Object>> response = new Response<>();
//		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		String loginId = req.getLoginId();
//		Timestamp currentTimestamp = Timestamp.from(Instant.now());
//		boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
//		int trainingCenterId = Integer.parseInt(req.getTcId());
//		int finalCapacity =  repo.getFinalCapacity(trainingCenterId, req.getSanctionOrder().trim());
//		try {
//			if (appStatusFlag) {
//
//				if (trainingCenterId != 0) {
//					TrainingCenterSRLMVerification instance = srlmRepo.getSrlmVerificationInstance(trainingCenterId,
//							req.getSanctionOrder());
//					if (instance == null) {
//						TrainingCenterSRLMVerification obj = new TrainingCenterSRLMVerification();
//
//						obj.setTcId(trainingCenterId);
//						obj.setSanctionOrder(req.getSanctionOrder());
//						obj.setImeiNo(req.getImeiNo());
//						obj.setOrgId(logvo.getOrgId());
//						obj.setHrId(Integer.parseInt(logvo.getHrId()));
//						obj.setEntityCode(logvo.getEntityCode());
//						obj.setCreatedBy(loginId);
//						obj.setCreatedOn(currentTimestamp);
//						obj.setUpdatedBy(loginId);
//						obj.setUpdatedOn(currentTimestamp);
//
//						obj.setTcInfoRemark(req.getTcInfoRemark());
//						obj.setTcInfoStatus(req.getTcInfoStatus());
//						obj.setTcInfraRemark(req.getTcInfraRemark());
//						obj.setTcInfraStatus(req.getTcInfraStatus());
//						obj.setTcAcademicRemark(req.getTcAcademicRemark());
//						obj.setTcAcademicStatus(req.getTcAcademicStatus());
//						obj.setTcToiletRemark(req.getTcToiletRemark());
//						obj.setTcToiletStatus(req.getTcToiletStatus());
//						obj.setTcDescOtherAreaRemark(req.getTcDescOtherAreaRemark());
//						obj.setTcDescOtherAreaStatus(req.getTcDescOtherAreaStatus());
//						obj.setTcLearningMaterialRemark(req.getTcLearningMaterialRemark());
//						obj.setTcLearningMaterialStatus(req.getTcLearningMaterialStatus());
//						obj.setTcGdRemark(req.getTcGdRemark());
//						obj.setTcGdStatus(req.getTcGdStatus());
//						obj.setTcEcWiringRemark(req.getTcEcWiringRemark());
//						obj.setTcEcWiringStatus(req.getTcEcWiringStatus());
//						obj.setTcSignageInfoRemark(req.getTcSignageInfoRemark());
//						obj.setTcSignageInfoStatus(req.getTcSignageInfoStatus());
//						obj.setTcIpEnableRemark(req.getTcIpEnableRemark());
//						obj.setTcIpEnableStatus(req.getTcIpEnableStatus());
//						obj.setTcCommonEquipmentRemark(req.getTcCommonEquipmentRemark());
//						obj.setTcCommonEquipmentStatus(req.getTcCommonEquipmentStatus());
//						obj.setTcSupportInfraRemark(req.getTcSupportInfraRemark());
//						obj.setTcSupportInfraStatus(req.getTcSupportInfraStatus());
//						obj.setTcStandardFormRemark(req.getTcStandardFormRemark());
//						obj.setTcStandardFormStatus(req.getTcStandardFormStatus());
//						obj.setLatitude(req.getLatitude());
//						obj.setLongitude(req.getLongitude());
//						obj.setTcCapacityBySrlm(req.getTcCapacityBySrlm());
//						obj.setCapacityRemark(req.getCapacityRemark());
//
//						srlmRepo.save(obj);
//
//						if (req.getTcInfoStatus().trim().equals("M") || req.getTcInfraStatus().trim().equals("M")
//								|| req.getTcAcademicStatus().trim().equals("M")
//								|| req.getTcToiletStatus().trim().equals("M")
//								|| req.getTcDescOtherAreaStatus().trim().equals("M")
//								|| req.getTcLearningMaterialStatus().trim().equals("M")
//								|| req.getTcGdStatus().trim().equals("M")
//								|| req.getTcEcWiringStatus().trim().equals("M")
//								|| req.getTcSignageInfoStatus().trim().equals("M")
//								|| req.getTcIpEnableStatus().trim().equals("M")
//								|| req.getTcCommonEquipmentStatus().trim().equals("M")
//								|| req.getTcSupportInfraStatus().trim().equals("M")
//								|| req.getTcStandardFormStatus().trim().equals("M")) {
//							srlmRepo.updateTrainingCenterSrlmModifyStatus(trainingCenterId, req.getSanctionOrder());
//
//						} else {
//							srlmRepo.updateTrainingCenterSrlmSubmissionStatus(trainingCenterId, req.getSanctionOrder());
//							
//							repo.updateFinalCapacityOfTrainingCenter(req.getTcCapacityBySrlm(), finalCapacity,trainingCenterId, req.getSanctionOrder());
//						}
//
//					} else {
//
//						instance.setImeiNo(req.getImeiNo());
//						instance.setUpdatedBy(loginId);
//						instance.setUpdatedOn(currentTimestamp);
//						instance.setTcInfoRemark(req.getTcInfoRemark());
//						instance.setTcInfoStatus(req.getTcInfoStatus());
//						instance.setTcInfraRemark(req.getTcInfraRemark());
//						instance.setTcInfraStatus(req.getTcInfraStatus());
//						instance.setTcAcademicRemark(req.getTcAcademicRemark());
//						instance.setTcAcademicStatus(req.getTcAcademicStatus());
//						instance.setTcToiletRemark(req.getTcToiletRemark());
//						instance.setTcToiletStatus(req.getTcToiletStatus());
//						instance.setTcDescOtherAreaRemark(req.getTcDescOtherAreaRemark());
//						instance.setTcDescOtherAreaStatus(req.getTcDescOtherAreaStatus());
//						instance.setTcLearningMaterialRemark(req.getTcLearningMaterialRemark());
//						instance.setTcLearningMaterialStatus(req.getTcLearningMaterialStatus());
//						instance.setTcGdRemark(req.getTcGdRemark());
//						instance.setTcGdStatus(req.getTcGdStatus());
//						instance.setTcEcWiringRemark(req.getTcEcWiringRemark());
//						instance.setTcEcWiringStatus(req.getTcEcWiringStatus());
//						instance.setTcSignageInfoRemark(req.getTcSignageInfoRemark());
//						instance.setTcSignageInfoStatus(req.getTcSignageInfoStatus());
//						instance.setTcIpEnableRemark(req.getTcIpEnableRemark());
//						instance.setTcIpEnableStatus(req.getTcIpEnableStatus());
//						instance.setTcCommonEquipmentRemark(req.getTcCommonEquipmentRemark());
//						instance.setTcCommonEquipmentStatus(req.getTcCommonEquipmentStatus());
//						instance.setTcSupportInfraRemark(req.getTcSupportInfraRemark());
//						instance.setTcSupportInfraStatus(req.getTcSupportInfraStatus());
//						instance.setTcStandardFormRemark(req.getTcStandardFormRemark());
//						instance.setTcStandardFormStatus(req.getTcStandardFormStatus());
//						instance.setLatitude(req.getLatitude());
//						instance.setLongitude(req.getLongitude());
//						instance.setTcCapacityBySrlm(req.getTcCapacityBySrlm());
//						instance.setCapacityRemark(req.getCapacityRemark());
//
//						srlmRepo.save(instance);
//
//						
//						if (req.getTcInfoStatus().trim().equals("M") || req.getTcInfraStatus().trim().equals("M")
//								|| req.getTcAcademicStatus().trim().equals("M")
//								|| req.getTcToiletStatus().trim().equals("M")
//								|| req.getTcDescOtherAreaStatus().trim().equals("M")
//								|| req.getTcLearningMaterialStatus().trim().equals("M")
//								|| req.getTcGdStatus().trim().equals("M")
//								|| req.getTcEcWiringStatus().trim().equals("M")
//								|| req.getTcSignageInfoStatus().trim().equals("M")
//								|| req.getTcIpEnableStatus().trim().equals("M")
//								|| req.getTcCommonEquipmentStatus().trim().equals("M")
//								|| req.getTcSupportInfraStatus().trim().equals("M")
//								|| req.getTcStandardFormStatus().trim().equals("M")) {
//							srlmRepo.updateTrainingCenterSrlmModifyStatus(trainingCenterId, req.getSanctionOrder());
//						} else {
//							srlmRepo.updateTrainingCenterSrlmSubmissionStatus(trainingCenterId, req.getSanctionOrder());
//							
//							repo.updateFinalCapacityOfTrainingCenter(req.getTcCapacityBySrlm(), finalCapacity,trainingCenterId, req.getSanctionOrder());
//						}
//
//					}
//
//					response.setResponseCode(HttpStatus.OK.value());
//					response.setResponseDesc("Details Saved Successfully.");
//
//				} else {
//					response.setResponseCode(MyConstants.dataCodeErr);
//					response.setResponseDesc("Training Center Id Not Found.");
//				}
//
//			} else {
//				response.setResponseCode(MyConstant.appVersionCodeErr);
//				response.setResponseDesc(MyConstant.appVersionNameErr);
//			}
//		} catch (Exception e) {
//			throw new RuntimeException(e);
//		}
//
//		return response;
//
//	}

	public Response<Map<String, Object>> getAcademicRoomTypes(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> roomTypesList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				roomTypesList = repo.getTrainingCentersRoomTypesList();
				if (roomTypesList != null && roomTypesList.size() != 0) {
					wrappedList = roomTypesList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("roomTypeId", p[0]);
						map.put("roomType", p[1]);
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
			throw new RuntimeException(e);
		}
		return response;
	}

	public Response<Map<String, Object>> deleteAcademicRoomDetails(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res) {
		int trainingCenterId = Integer.parseInt(req.getTcId());

		Response<Map<String, Object>> response = new Response<>();
		String appVersion = req.getAppVersion();
		String loginId = req.getLoginId();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {

				int deleteFlag = tcAcademindetailsRepo.deleteAcademicRoomDetailsByRoomNo(trainingCenterId,
						req.getSanctionOrder(), req.getRoomType().trim(), Integer.parseInt(req.getRoomNo()), loginId);
				if (deleteFlag == 1) {
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc("Room Number " + req.getRoomNo() + "-" + req.getRoomType().trim()
							+ " has been deleted Successfully.");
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

	public Response<Map<String, Object>> getTcSectionStatus(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		List<Object[]> sectionList = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				sectionList = repo.getSectionCompletionList(Integer.parseInt(req.getTcId()), req.getSanctionOrder());
				if (sectionList != null && sectionList.size() != 0) {
					wrappedList = sectionList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("careraSection", p[0]);
						map.put("wiringSection", p[1]);
						map.put("generalDetailsSection", p[2]);
						map.put("signageSection", p[3]);
						map.put("commonEquipSection", p[4]);
						map.put("infoSection", p[5]);
						map.put("supportInfraSection", p[6]);
						map.put("descOtherAreaSection", p[7]);
						map.put("toiletWashBasinSection", p[8]);
						map.put("academicSection", p[9]);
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

	public Response<Map<String, Object>> getFansCount(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		String appVersion = req.getAppVersion();
		Map<String, String> requestBody = new HashMap<>();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {

				if (req.getFansAttachment().trim() == null || req.getFansAttachment().trim().isEmpty()) {
					throw new HandledException(HttpStatus.BAD_REQUEST, "Image file is required!");
				}

				String image = req.getFansAttachment().trim();
				String url = null;
				if (req.getDetObject().trim().equals(ObjectType.FAN.name())) {
					url = "http://localhost:5001/fan";

				} else if (req.getDetObject().trim().equals(ObjectType.LIGHT.name())) {
					url = "http://localhost:5001/light";

				} else if (req.getDetObject().trim().equals(ObjectType.CHAIR.name())) {
					url = "http://localhost:5001/chair";

				} else if (req.getDetObject().trim().equals(ObjectType.TABLE.name())) {
					url = "http://localhost:5001/table";

				} else if (req.getDetObject().trim().equals(ObjectType.BIOMETRIC_DEVICES.name())) {
					url = "http://localhost:5001/biometricdevice";

				} else if (req.getDetObject().trim().equals(ObjectType.HEADS.name())) {
					url = "http://localhost:5000/detect_heads";

				}

				requestBody.put("image", image);
				HttpHeaders headers = new HttpHeaders();
				headers.setContentType(MediaType.APPLICATION_JSON);
				HttpEntity<Map<String, String>> entity = new HttpEntity<>(requestBody, headers);
				ResponseEntity<String> responseEntity = restTemplate.exchange(url, HttpMethod.POST, entity,
						String.class);

				if (!responseEntity.getStatusCode().is2xxSuccessful()) {
					throw new HandledException(HttpStatus.BAD_GATEWAY,
							"Fan API Error: " + responseEntity.getStatusCode());
				}

				String rawResponse = responseEntity.getBody();

				if (rawResponse == null || rawResponse.isEmpty()) {
					throw new HandledException(HttpStatus.BAD_GATEWAY, "Python API sent empty response");
				}

				ObjectMapper mapper = new ObjectMapper();
				JsonNode jsonNode = mapper.readTree(rawResponse);

				int fanCount = 0;
				String base64Image = null;
				if (req.getDetObject().trim().equals(ObjectType.HEADS.name())) {
					fanCount = jsonNode.has("detected_heads") ? jsonNode.get("detected_heads").asInt() : 0;
					base64Image = jsonNode.has("processed_image") ? jsonNode.get("processed_image").asText() : null;
				} else {
					fanCount = jsonNode.has("count") ? jsonNode.get("count").asInt() : 0;
				}

				response.setResultImage(base64Image);
				response.setFacilityId(fanCount);
				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc(HttpStatus.OK.name());

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}
}
