package com.ddugky.inspection;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.ddugky.SecurtiyConfig.EncryptionUtil;
import com.ddugky.SecurtiyConfig.JwtHelper.HandledException;
import com.ddugky.SecurtiyConfig.JwtHelper.LoginVo;
import com.ddugky.helper.MyConstants;
import com.ddugky.helper.Request;
import com.ddugky.helper.Response;
import com.ddugky.inspection.entity.BatchCandidateAssessmentVerificationLog;
import com.ddugky.inspection.entity.BatchCandidateAttendanceVerificationLog;
import com.ddugky.inspection.entity.CandidateAssessmentInspection;
import com.ddugky.inspection.entity.CandidateAttendanceVerification;
import com.ddugky.inspection.entity.CandidateEntitlementsDistributionInspection;
import com.ddugky.inspection.entity.CandidateEntitlementsDistributionLog;
import com.ddugky.inspection.entity.CandidatePreviousBatchDataInspection;
import com.ddugky.inspection.entity.CandidateRecordVerification;
import com.ddugky.inspection.entity.CandidateRecordVerificationLog;
import com.ddugky.inspection.entity.DistributedTeachingLearningMaterialInspectionEntity;
import com.ddugky.inspection.entity.DueDiligenceInspectionFinalSubmission;
import com.ddugky.inspection.entity.DueDiligenceOngoingBatchCandidates;
import com.ddugky.inspection.entity.DueDiligencePreviousBatchCandidates;
import com.ddugky.inspection.entity.DueDiligenceUInspectionEntity;
import com.ddugky.inspection.entity.InspectionStandardForm;
import com.ddugky.inspection.entity.LearningMaterialVerificationLog;
import com.ddugky.inspection.entity.PreviousBatchCandidateDataInspectionLog;
import com.ddugky.inspection.entity.PreviousDueDiligenceInspection;
import com.ddugky.inspection.entity.ResidentialFacilityVerification;
import com.ddugky.inspection.entity.ResidentialFacilityVerificationLog;
import com.ddugky.inspection.entity.StandardFormLog;
import com.ddugky.inspection.entity.TrainerAttendanceInspection;
import com.ddugky.inspection.entity.TrainerAttendanceLog;
import com.ddugky.inspection.entity.TrainerClassObservationInspection;
import com.ddugky.inspection.entity.TrainerClassObservationLog;
import com.ddugky.inspection.modal.AssessmentInspectionRequest;
import com.ddugky.inspection.modal.DistributedLearningMaterialInspectionRequest;
import com.ddugky.inspection.modal.EntitlementsDistributionInspectionRequest;
import com.ddugky.inspection.modal.InspectionRequest;
import com.ddugky.inspection.modal.InspectionStandardFormBean;
import com.ddugky.inspection.modal.PreviousInspectionAdvisorySubmission;
import com.ddugky.inspection.modal.RecordVerificationRequest;
import com.ddugky.inspection.modal.ResidentialFacilityVerificationBean;
import com.ddugky.inspection.modal.TrainerAttendanceInspectionBean;
import com.ddugky.inspection.modal.TrainerClassObservationInspectionBean;
import com.ddugky.inspection.repository.BatchCandidateAssessmentVerificationLogRepository;
import com.ddugky.inspection.repository.BatchCandidateAttendanceVerificationLogRepository;
import com.ddugky.inspection.repository.CandidateAssessmentInspectionRepository;
import com.ddugky.inspection.repository.CandidateAttendanceVerificationRepository;
import com.ddugky.inspection.repository.CandidateEntitlementsDistributionInspectionRepository;
import com.ddugky.inspection.repository.CandidateEntitlementsDistributionLogRepository;
import com.ddugky.inspection.repository.CandidatePreviousBatchDataInspectionRepository;
import com.ddugky.inspection.repository.CandidateRecordVerificationLogRepository;
import com.ddugky.inspection.repository.CandidateRecordVerificationRepository;
import com.ddugky.inspection.repository.DistributedTeachingLearningMaterialInspectionRepository;
import com.ddugky.inspection.repository.DueDiligenceInspectionFinalSubmissionRepository;
import com.ddugky.inspection.repository.DueDiligenceOngoingBatchCandidatesRepository;
import com.ddugky.inspection.repository.DueDiligencePreviousBatchCandidatesRepository;
import com.ddugky.inspection.repository.DueDiligenceUInspectionRepository;
import com.ddugky.inspection.repository.InspectionStandardFormRepository;
import com.ddugky.inspection.repository.LearningMaterialVerificationLogRepository;
import com.ddugky.inspection.repository.PreviousBatchCandidateDataInspectionLogRepository;
import com.ddugky.inspection.repository.PreviousDueDiligenceInspectionRepository;
import com.ddugky.inspection.repository.ResidentialFacilityVerificationLogRepository;
import com.ddugky.inspection.repository.ResidentialFacilityVerificationRepository;
import com.ddugky.inspection.repository.StandardFormLogRepository;
import com.ddugky.inspection.repository.TrainerAttendanceInspectionRepository;
import com.ddugky.inspection.repository.TrainerAttendanceLogRepository;
import com.ddugky.inspection.repository.TrainerClassObservationInspectionRepository;
import com.ddugky.inspection.repository.TrainerClassObservationLogRepository;
import com.ddugky.login.LoginRepository;

import jakarta.servlet.http.HttpServletResponse;

@Service
public class DueDiligenceUInspectionServiceImpl implements DueDiligenceUInspectionService {

	@Autowired
	DueDiligenceUInspectionRepository inspectRepo;

	@Autowired
	LoginRepository logrepo;

	@Autowired
	DueDiligencePreviousBatchCandidatesRepository candidateRepo;

	@Autowired
	PreviousBatchCandidateDataInspectionLogRepository candidatelogRepo;

	@Autowired
	DueDiligenceOngoingBatchCandidatesRepository ongoingCandidateRepo;

	@Autowired
	CandidatePreviousBatchDataInspectionRepository batchInspectionRepo;

	@Autowired
	PreviousBatchCandidateDataInspectionLogRepository batchInspectionLogRepo;

	@Autowired
	CandidateRecordVerificationRepository recordRepo;

	@Autowired
	CandidateRecordVerificationLogRepository recordLogRepo;

	@Autowired
	CandidateAttendanceVerificationRepository attendRepo;

	@Autowired
	BatchCandidateAttendanceVerificationLogRepository attendLogRepo;

	@Autowired
	CandidateAssessmentInspectionRepository assessRepo;

	@Autowired
	BatchCandidateAssessmentVerificationLogRepository assessLogRepo;

	@Autowired
	DistributedTeachingLearningMaterialInspectionRepository materialRepo;

	@Autowired
	LearningMaterialVerificationLogRepository materialLogRepo;

	@Autowired
	CandidateEntitlementsDistributionInspectionRepository entitleRepo;

	@Autowired
	CandidateEntitlementsDistributionLogRepository entitleLogRepo;

	@Autowired
	ResidentialFacilityVerificationRepository rfvRepo;

	@Autowired
	ResidentialFacilityVerificationLogRepository rfvLogRepo;

	@Autowired
	TrainerAttendanceInspectionRepository trainerRepo;

	@Autowired
	TrainerAttendanceLogRepository trainerLogRepo;

	@Autowired
	TrainerClassObservationInspectionRepository classRepo;

	@Autowired
	TrainerClassObservationLogRepository classLogRepo;

	@Autowired
	InspectionStandardFormRepository sfRepo;

	@Autowired
	StandardFormLogRepository sfLogRepo;

	@Autowired
	PreviousDueDiligenceInspectionRepository duediliRepo;

	@Autowired
	DueDiligenceInspectionFinalSubmissionRepository finalRepo;

	@Autowired
	EncryptionUtil enc;

	@Value("${LIVE_SERVER_PATH}")
	private String LIVE_SERVER_PATH;

	private void upLoadFileOnServer(String fileName, MultipartFile multipartFile, long primaryKey)
			throws IllegalStateException, IOException {
		if (multipartFile != null) {

			File folder = new File(LIVE_SERVER_PATH + "DDUGKYAPP/INSPECTION/");
			if (!folder.exists()) {
				folder.mkdirs();
			}

			MultipartFile file = multipartFile;
			file.transferTo(
					new File(LIVE_SERVER_PATH + "DDUGKYAPP/INSPECTION/" + primaryKey + "_" + fileName + ".jpg"));
		}

	}

	public Response<Map<String, Object>> getDueDiligenceInspection(Request req) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();

		List<Object[]> list = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

				list = inspectRepo.getDueDiligenceInspectionList(auth.getLoginId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();
						map.put("trainingCenterId", obj[0]);
						map.put("trainingCenterName", obj[1]);
						map.put("prnRegistrationNo", obj[2]);
						map.put("piaName", obj[3]);
						map.put("sanctionOrder", obj[4]);
						map.put("inspectionType", obj[5]);
						map.put("inspectionId", obj[6]);
						map.put("inspectionCode", obj[7]);
						map.put("centerType", obj[8]);
						map.put("inspectionDate", obj[9]);
						map.put("trainingCenterCode", obj[10]);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getDueDiligenceTcDetails(Request req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();

		List<Object[]> list = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

				list = inspectRepo.getDueDiligenceTcDetailsList(req.getTrainingCenterId(), req.getSanctionOrder(),
						auth.getLoginId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();
						String sanctionOrder = (String) obj[9];
						int sanctionOrderid = (Integer) obj[10];
						String sanctionOrderDoc = (String) obj[11];
						String imagePath = null;
						String filePath;
						String photoPath = LIVE_SERVER_PATH + "ERP/REVISED SANCTION ORDER/";
						filePath = photoPath + sanctionOrderDoc + sanctionOrder + sanctionOrderid + ".pdf";
						imagePath = MyConstants.getImageAsBase64(filePath);
						map.put("trainingCenterName", obj[0]);
						map.put("trainingCenterId", obj[1]);
						map.put("trainingCenterIncharge", obj[2]);
						map.put("inchargeName", obj[3]);
						map.put("mobileNumber", obj[4]);
						map.put("emailId", obj[5]);
						map.put("tradeAndCapacity", obj[6]);
						map.put("coordinate", obj[7]);
						map.put("roleName", obj[8]);
						map.put("revisedSanctionOrderDoc", imagePath);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;

	}

	public Response<Map<String, Object>> getPreviousInspectionDetails(Request req) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();

		List<Object[]> list = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = inspectRepo.getPreviousInspectionList(req.getTrainingCenterId(), req.getSanctionOrder());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();
						map.put("inspectorId", obj[0]);
						map.put("inspectorName", obj[1]);
						map.put("inspectionDate", obj[2]);
						map.put("inspectionCode", obj[3]);
						map.put("previousInspectionId", obj[4]);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getDueDiligenceDetails(Request req) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();

		List<Object[]> list = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = inspectRepo.getDueDiligenceList(req.getTrainingCenterId(), req.getSanctionOrder());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();
						map.put("verifierId", obj[0]);
						map.put("verifierName", obj[1]);
						map.put("verificationDate", obj[2]);
						map.put("trainingCenterCode", obj[3]);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getTrainingCenterPreviousBatchList(Request req) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();

		List<Object[]> list = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = inspectRepo.getTrainingCenterPreviousBatchList(req.getTrainingCenterId(),
						req.getSanctionOrder());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();
						map.put("batchId", obj[0]);
						map.put("batchRegNo", obj[1]);
						map.put("batchName", obj[2]);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getCandiateForInspection(Request req) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<Object[]> list = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {
				boolean candidateFlag = candidateRepo.candidateExistsOrNot(req.getInspectionId(), auth.getOrgId(), req.getBatchId());
				if (candidateFlag) {
					list = inspectRepo.getExistCandiateListForInspection(req.getBatchId(), auth.getOrgId(), req.getInspectionId());
					if (list != null && !list.isEmpty()) {
						wrappedList = list.stream().map(obj -> {

							Map<String, Object> map = new LinkedHashMap<String, Object>();

							Long attachmentId = (Long) obj[6];
							String state = (String) obj[4];
							String imagePath = null;
							String filePath;
							String photoPath = LIVE_SERVER_PATH + "KAUSHAL_PANJEE/aadhar/" + state;
							String adhaarImage = (String) obj[5];
							filePath = photoPath + File.separator + attachmentId + adhaarImage;
							imagePath = MyConstants.getImageAsBase64(filePath);

							map.put("candidateId", obj[0]);
							map.put("candidateName", obj[1]);
							map.put("rollNo", obj[2]);
							map.put("mobileNo", obj[3]);
							map.put("candidateProfilePic", imagePath);
							map.put("status", obj[7]);
							return map;

						}).collect(Collectors.toList());

						response.setWrappedList(wrappedList);
						response.setResponseCode(HttpStatus.OK.value());
						response.setResponseDesc(HttpStatus.OK.name());
						return response;
					} else {
						response.setResponseCode(MyConstants.dataCodeErr);
						response.setResponseDesc(MyConstants.dataNameErr);
						return response;
					}
				} else {
					list = inspectRepo.getCandiateListForInspection(req.getBatchId());

					if (list != null && !list.isEmpty()) {
						wrappedList = list.stream().map(obj -> {

							Map<String, Object> map = new LinkedHashMap<String, Object>();
							DueDiligencePreviousBatchCandidates object = new DueDiligencePreviousBatchCandidates();
							String candidateId = (String) obj[0];
							String candidateName = (String) obj[1];
							int rollNo = (Integer) obj[2];
							String mobileNo = (String) obj[3];
							Long attachmentId = (Long) obj[5];
							String state = (String) obj[6];

							String imagePath = null;
							String filePath;
							String photoPath = LIVE_SERVER_PATH + "KAUSHAL_PANJEE/aadhar/" + state;
							String adhaarImage = (String) obj[4];
							filePath = photoPath + File.separator + attachmentId + adhaarImage;
							imagePath = MyConstants.getImageAsBase64(filePath);

							object.setInspectionId(req.getInspectionId());
							object.setBatchId(req.getBatchId());
							object.setCandidateId(candidateId);
							object.setCandidateName(candidateName);
							object.setRollNo(rollNo);
							object.setMobileNo(mobileNo);
							object.setStateName(state);
							object.setOrgId(auth.getOrgId());
							object.setHrId(Integer.parseInt(auth.getHrId()));
							object.setEntityCode(auth.getEntityCode());
							object.setLevelCd(auth.getLevelCd());
							object.setCreatedOn(currentTimestamp);
							object.setCreatedBy(auth.getLoginId());
							candidateRepo.save(object);

							map.put("candidateId", candidateId);
							map.put("candidateName", candidateName);
							map.put("rollNo", rollNo);
							map.put("mobileNo", mobileNo);
							map.put("candidateProfilePic", imagePath);
							map.put("status", obj[7]);
							return map;

						}).collect(Collectors.toList());

						response.setWrappedList(wrappedList);
						response.setResponseCode(HttpStatus.OK.value());
						response.setResponseDesc(HttpStatus.OK.name());
						return response;
					} else {
						response.setResponseCode(MyConstants.dataCodeErr);
						response.setResponseDesc(MyConstants.dataNameErr);
						return response;
					}

				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}
	
	@Transactional
	public Response<Map<String, Object>> saveCandidateBatchDataVerification(InspectionRequest req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				CandidatePreviousBatchDataInspection instance = batchInspectionRepo
						.getInstanceById(req.getInspectionId(), req.getBatchId(), req.getCandidateId());
				if (instance == null) {
					CandidatePreviousBatchDataInspection obj = new CandidatePreviousBatchDataInspection();
					obj.setInspectionId(req.getInspectionId());
					obj.setBatchId(req.getBatchId());
					obj.setCandidateId(req.getCandidateId());
					obj.setExternalAssessmentQId(req.getExternalAssessmentQId());
					obj.setExternalAssessment(req.getExternalAssessment());
					obj.setExternalAssessmentRemark(req.getExternalAssessmentRemark());
					obj.setPassedFailedQId(req.getPassedFailedQId());
					obj.setPassedFailed(req.getPassedFailed());
					obj.setPassedFailedRemark(req.getPassedFailedRemark());
					obj.setReceivedCertificateQId(req.getReceivedCertificateQId());
					obj.setReceivedCertificate(req.getReceivedCertificate());
					obj.setReceivedCertificateRemark(req.getReceivedCertificateRemark());
					obj.setOjtJoinedQId(req.getOjtJoinedQId());
					obj.setOjtJoined(req.getOjtJoined());
					obj.setOjtJoinedRemark(req.getOjtJoinedRemark());
					obj.setOjtCertificateReceivedQId(req.getOjtCertificateReceivedQId());
					obj.setOjtCertificateReceived(req.getOjtCertificateReceived());
					obj.setOjtCertificateReceivedRemark(req.getOjtCertificateReceivedRemark());
					obj.setOjtEntitlementReceivedQId(req.getOjtEntitlementReceivedQId());
					obj.setOjtEntitlementReceived(req.getOjtEntitlementReceived());
					obj.setOjtEntitlementReceivedRemark(req.getOjtEntitlementReceivedRemark());
					obj.setEntitlementDetails(req.getEntitlementDetails());
					obj.setOjtVerificationQId(req.getOjtVerificationQId());
					obj.setOjtVerification(req.getOjtVerification());
					obj.setOjtVerificationRemark(req.getOjtVerificationRemark());
					obj.setPerformanceEvaluationPlanQId(req.getPerformanceEvaluationPlanQId());
					obj.setPerformanceEvaluationPlan(req.getPerformanceEvaluationPlan());
					obj.setPerformanceEvaluationPlanRemark(req.getPerformanceEvaluationPlanRemark());
					obj.setGotOfferLetterQId(req.getGotOfferLetterQId());
					obj.setGotOfferLetter(req.getGotOfferLetter());
					obj.setGotOfferLetterRemark(req.getGotOfferLetterRemark());
					obj.setJobJoinedQId(req.getJobJoinedQId());
					obj.setJobJoined(req.getJobJoined());
					obj.setJobJoinedRemark(req.getJobJoinedRemark());
					obj.setSalaryQId(req.getSalaryQId());
					obj.setSalary(req.getSalary());
					obj.setSalaryRemark(req.getSalaryRemark());
					obj.setMatchWithMinimumWagesOfTheStateQId(req.getMatchWithMinimumWagesOfTheStateQId());
					obj.setMatchWithMinimumWagesOfTheState(req.getMatchWithMinimumWagesOfTheState());
					obj.setMatchWithMinimumWagesOfTheStateRemark(req.getMatchWithMinimumWagesOfTheStateRemark());
					obj.setCandidateCurrentStatusQId(req.getCandidateCurrentStatusQId());
					obj.setCandidateCurrentStatus(req.getCandidateCurrentStatus());
					obj.setCandidateCurrentStatusRemark(req.getCandidateCurrentStatusRemark());
					obj.setPssAmountDisbursedToTheCandidateQId(req.getPssAmountDisbursedToTheCandidateQId());
					obj.setPssAmountDisbursedToTheCandidate(req.getPssAmountDisbursedToTheCandidate());
					obj.setPssAmountDisbursedToTheCandidateRemark(req.getPssAmountDisbursedToTheCandidateRemark());
					obj.setWorkingMonthNumbers(req.getWorkingMonthNumbers());
					obj.setReasonForNotWorking(req.getReasonForNotWorking());
					obj.setReplacementActionByPia(req.getReplacementActionByPia());
					obj.setOrgId(auth.getOrgId());
					obj.setHrId(Integer.parseInt(auth.getHrId()));
					obj.setEntityCode(auth.getEntityCode());
					obj.setLevelCd(auth.getLevelCd());
					obj.setStatus(1);
					obj.setCreatedBy(auth.getLoginId());
					obj.setCreatedOn(currentTimestamp);
					batchInspectionRepo.save(obj);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					instance.setExternalAssessmentQId(req.getExternalAssessmentQId());
					instance.setExternalAssessment(req.getExternalAssessment());
					instance.setExternalAssessmentRemark(req.getExternalAssessmentRemark());
					instance.setPassedFailedQId(req.getPassedFailedQId());
					instance.setPassedFailed(req.getPassedFailed());
					instance.setPassedFailedRemark(req.getPassedFailedRemark());
					instance.setReceivedCertificateQId(req.getReceivedCertificateQId());
					instance.setReceivedCertificate(req.getReceivedCertificate());
					instance.setReceivedCertificateRemark(req.getReceivedCertificateRemark());
					instance.setOjtJoinedQId(req.getOjtJoinedQId());
					instance.setOjtJoined(req.getOjtJoined());
					instance.setOjtJoinedRemark(req.getOjtJoinedRemark());
					instance.setOjtCertificateReceivedQId(req.getOjtCertificateReceivedQId());
					instance.setOjtCertificateReceived(req.getOjtCertificateReceived());
					instance.setOjtCertificateReceivedRemark(req.getOjtCertificateReceivedRemark());
					instance.setOjtEntitlementReceivedQId(req.getOjtEntitlementReceivedQId());
					instance.setOjtEntitlementReceived(req.getOjtEntitlementReceived());
					instance.setOjtEntitlementReceivedRemark(req.getOjtEntitlementReceivedRemark());
					instance.setEntitlementDetails(req.getEntitlementDetails());
					instance.setOjtVerificationQId(req.getOjtVerificationQId());
					instance.setOjtVerification(req.getOjtVerification());
					instance.setOjtVerificationRemark(req.getOjtVerificationRemark());
					instance.setPerformanceEvaluationPlanQId(req.getPerformanceEvaluationPlanQId());
					instance.setPerformanceEvaluationPlan(req.getPerformanceEvaluationPlan());
					instance.setPerformanceEvaluationPlanRemark(req.getPerformanceEvaluationPlanRemark());
					instance.setGotOfferLetterQId(req.getGotOfferLetterQId());
					instance.setGotOfferLetter(req.getGotOfferLetter());
					instance.setGotOfferLetterRemark(req.getGotOfferLetterRemark());
					instance.setJobJoinedQId(req.getJobJoinedQId());
					instance.setJobJoined(req.getJobJoined());
					instance.setJobJoinedRemark(req.getJobJoinedRemark());
					instance.setSalaryQId(req.getSalaryQId());
					instance.setSalary(req.getSalary());
					instance.setSalaryRemark(req.getSalaryRemark());
					instance.setMatchWithMinimumWagesOfTheStateQId(req.getMatchWithMinimumWagesOfTheStateQId());
					instance.setMatchWithMinimumWagesOfTheState(req.getMatchWithMinimumWagesOfTheState());
					instance.setMatchWithMinimumWagesOfTheStateRemark(req.getMatchWithMinimumWagesOfTheStateRemark());
					instance.setCandidateCurrentStatusQId(req.getCandidateCurrentStatusQId());
					instance.setCandidateCurrentStatus(req.getCandidateCurrentStatus());
					instance.setCandidateCurrentStatusRemark(req.getCandidateCurrentStatusRemark());
					instance.setPssAmountDisbursedToTheCandidateQId(req.getPssAmountDisbursedToTheCandidateQId());
					instance.setPssAmountDisbursedToTheCandidate(req.getPssAmountDisbursedToTheCandidate());
					instance.setPssAmountDisbursedToTheCandidateRemark(req.getPssAmountDisbursedToTheCandidateRemark());
					instance.setWorkingMonthNumbers(req.getWorkingMonthNumbers());
					instance.setReasonForNotWorking(req.getReasonForNotWorking());
					instance.setReplacementActionByPia(req.getReplacementActionByPia());
					instance.setUpdatedBy(auth.getLoginId());
					instance.setUpdatedOn(currentTimestamp);
					batchInspectionRepo.save(instance);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getCandiateInspectionDetails(Request req) {
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();

		List<Object[]> list = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = inspectRepo.getCandiateInspectionDetailsList(req.getInspectionId(), req.getBatchId(),
						req.getCandidateId(), auth.getOrgId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();
						map.put("inspectionId", obj[0]);
						map.put("batchId", obj[1]);
						map.put("candidateId", obj[2]);
						map.put("externalAssessment", obj[3]);
						map.put("externalAssessmentRemark", obj[4]);
						map.put("passedFailed", obj[5]);
						map.put("passedFailedRemark", obj[6]);
						map.put("receivedCertificate", obj[7]);
						map.put("receivedCertificateRemark", obj[8]);
						map.put("ojtJoined", obj[9]);
						map.put("ojtJoinedRemark", obj[10]);
						map.put("ojtCertificateReceived", obj[11]);
						map.put("ojtCertificateReceivedRemark", obj[12]);
						map.put("ojtEntitlementReceived", obj[13]);
						map.put("ojtEntitlementReceivedRemark", obj[14]);
						map.put("entitlementDetails", obj[15]);
						map.put("ojtVerification", obj[16]);
						map.put("ojtVerificationRemark", obj[17]);
						map.put("performanceEvaluationPlan", obj[18]);
						map.put("performanceEvaluationPlanRemark", obj[19]);
						map.put("gotOfferLetter", obj[20]);
						map.put("gotOfferLetterRemark", obj[21]);
						map.put("jobJoined", obj[22]);
						map.put("jobJoinedRemark", obj[23]);
						map.put("salary", obj[24]);
						map.put("salaryRemark", obj[25]);
						map.put("matchWithMinimumWagesOfTheState", obj[26]);
						map.put("matchWithMinimumWagesOfTheStateRemark", obj[27]);
						map.put("candidateCurrentStatus", obj[28]);
						map.put("candidateCurrentStatusRemark", obj[29]);
						map.put("pssAmountDisbursedToTheCandidate", obj[30]);
						map.put("pssAmountDisbursedToTheCandidateRemark", obj[31]);
						map.put("workingMonthNumbers", obj[32]);
						map.put("reasonForNotWorking", obj[33]);
						map.put("replacementActionByPia", obj[34]);
						map.put("status", obj[35]);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getInspectionOngoingBatchList(Request req) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();

		List<Object[]> list = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = inspectRepo.getTrainingCenterCurrentBatchList(req.getTrainingCenterId(), req.getSanctionOrder());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();
						map.put("batchId", obj[0]);
						map.put("batchRegNo", obj[1]);
						map.put("batchName", obj[2]);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Transactional(rollbackFor = Exception.class, isolation = Isolation.SERIALIZABLE)
	public Response<Map<String, Object>> getOngoingBatchCandiateList(Request req) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<Object[]> list = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {
				boolean candidateFlag = ongoingCandidateRepo.candidateExistsOrNot(req.getInspectionId(),
						req.getBatchId(), auth.getOrgId());
				int status = 0;
				if (candidateFlag) {
					list = inspectRepo.getOngoingBatchExistCandiateListForInspection(req.getBatchId(), auth.getOrgId(), req.getInspectionId());
					if (list != null && !list.isEmpty()) {
						wrappedList = list.stream().map(obj -> {

							Map<String, Object> map = new LinkedHashMap<String, Object>();

							Long attachmentId = (Long) obj[6];
							String state = (String) obj[4];
							String imagePath = null;
							String filePath;
							String photoPath = LIVE_SERVER_PATH + "KAUSHAL_PANJEE/aadhar/" + state;
							String adhaarImage = (String) obj[5];
							filePath = photoPath + File.separator + attachmentId + adhaarImage;
							imagePath = MyConstants.getImageAsBase64(filePath);

							map.put("candidateId", obj[0]);
							map.put("candidateName", obj[1]);
							map.put("rollNo", obj[2]);
							map.put("mobileNo", obj[3]);
							map.put("candidateProfilePic", imagePath);
							map.put("status", status);
							return map;

						}).collect(Collectors.toList());

						response.setWrappedList(wrappedList);
						response.setResponseCode(HttpStatus.OK.value());
						response.setResponseDesc(HttpStatus.OK.name());
						return response;
					} else {
						response.setResponseCode(MyConstants.dataCodeErr);
						response.setResponseDesc(MyConstants.dataNameErr);
						return response;
					}
				} else {
					list = inspectRepo.getPresentCandidateList(req.getBatchId());
					if (list.size() < 5) {
						list = inspectRepo.getOngoingBatchCandiateListForInspection(req.getBatchId());
					}
					if (list != null && !list.isEmpty()) {
						wrappedList = list.stream().map(obj -> {

							Map<String, Object> map = new LinkedHashMap<String, Object>();
							DueDiligenceOngoingBatchCandidates object = new DueDiligenceOngoingBatchCandidates();
							String candidateId = (String) obj[0];
							String candidateName = (String) obj[1];
							int rollNo = (Integer) obj[2];
							String mobileNo = (String) obj[3];
							Long attachmentId = (Long) obj[5];
							String state = (String) obj[6];

							String imagePath = null;
							String filePath;
							String photoPath = LIVE_SERVER_PATH + "KAUSHAL_PANJEE/aadhar/" + state;
							String adhaarImage = (String) obj[4];
							filePath = photoPath + File.separator + attachmentId + adhaarImage;
							imagePath = MyConstants.getImageAsBase64(filePath);

							object.setInspectionId(req.getInspectionId());
							object.setBatchId(req.getBatchId());
							object.setCandidateId(candidateId);
							object.setCandidateName(candidateName);
							object.setRollNo(rollNo);
							object.setMobileNo(mobileNo);
							object.setStateName(state);
							object.setOrgId(auth.getOrgId());
							object.setHrId(Integer.parseInt(auth.getHrId()));
							object.setEntityCode(auth.getEntityCode());
							object.setLevelCd(auth.getLevelCd());
							object.setCreatedOn(currentTimestamp);
							object.setCreatedBy(auth.getLoginId());
							ongoingCandidateRepo.save(object);

							map.put("candidateId", candidateId);
							map.put("candidateName", candidateName);
							map.put("rollNo", rollNo);
							map.put("mobileNo", mobileNo);
							map.put("candidateProfilePic", imagePath);
							map.put("status", status);
							return map;

						}).collect(Collectors.toList());

						response.setWrappedList(wrappedList);
						response.setResponseCode(HttpStatus.OK.value());
						response.setResponseDesc(HttpStatus.OK.name());
						return response;
					} else {
						response.setResponseCode(MyConstants.dataCodeErr);
						response.setResponseDesc(MyConstants.dataNameErr);
						return response;
					}

				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getCandiateRecords(Request req) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		Map<String, Object> map1 = new HashMap<>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();

		String categoryCert = "";
		String categoryCertPath = null;
		String categoryCertFilePath = "";
		String minorityCert = "";
		String minorityCertFilePath = "";
		String minorityCertPath = null;
		String disablityCert = "";
		String disablityCertFilePath = "";
		String disablityCertPath = null;
		String naregaCard = "";
		String naregaCardFilePath = "";
		String naregaCardPath = null;
		String rationCard = "";
		String rationCardFilePath = "";
		String rationCardPath = null;
		String rsbyCard = "";
		String rsbyCardFilePath = "";
		String rsbyCardPath = null;
		String pipCert = "";
		String pipCertFilePath = "";
		String pipCertPath = null;
		String shgImage = "";
		String shgImageFilePath = "";
		String shgImagePath = null;
		String pmaygCert = "";
		String pmaygCertFilePath = "";
		String pmaygCertPath = null;

		long attachIdcategoryCert = 0;
		String categoryCertState = "";
		long attachIdminorityCert = 0;
		String minorityCertState = "";
		long attachIddisablityCert = 0;
		String disablityCertState = "";
		long attachIdnaregaCard = 0;
		String naregaCardState = "";
		long attachIdrationCard = 0;
		String rationCardState = "";
		long attachIdrsbyCard = 0;
		String rsbyCardState = "";
		long attachIdpipCert = 0;
		String pipCertState = "";
		long attachIdShgImage = 0;
		String shgImageState = "";
		long attachIdpmaygCert = 0;
		String pmaygCertState = "";
		
		String isSHG = "No";
		String isCastCategory = "No";
		String isMinority = "No";
		String isDisablity = "No";
		String isNrega = "No";
		String isRationCard = "No";
		String isRsby = "No";
		String isPip = "No";
		String isPmayg = "No";

		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {
				String loginid = req.getCandidateId();
				/* ============SHG Image============= */
				List<Object[]> shgImageList = candidateRepo.getCandidateSHGImage(loginid);
				if (shgImageList != null && shgImageList.size() != 0) {
					for (Object[] shgImage1 : shgImageList) {
						shgImage = (String) shgImage1[0];
						attachIdShgImage = (long) shgImage1[1];
						shgImageState = (String) shgImage1[2];
						isSHG = (String) shgImage1[3];

					}					
				}
				if (shgImage != null && !shgImage.isEmpty()) {
					String shgImagePhotoPath = LIVE_SERVER_PATH + "KAUSHAL_PANJEE/shg/" + shgImageState;
					shgImageFilePath = shgImagePhotoPath + File.separator + attachIdShgImage + shgImage;
					shgImagePath = MyConstants.getImageAsBase64(shgImageFilePath);
					map1.put("shgImage", shgImagePath);
					map1.put("isSHG", isSHG);
				} else {
					map1.put("shgImage", "N/A");
					map1.put("isSHG", isSHG);
				}

				

				/* ============Category Certificate============= */
				List<Object[]> categoryCertList = candidateRepo.getCandidateCategoryCertificate(loginid);
				if (categoryCertList != null && categoryCertList.size() != 0) {
					for (Object[] categoryCert1 : categoryCertList) {
						categoryCert = (String) categoryCert1[0];
						attachIdcategoryCert = (long) categoryCert1[1];
						categoryCertState = (String) categoryCert1[2];
						isCastCategory = (String) categoryCert1[3];

					}
				}
				if (categoryCert != null && !categoryCert.isEmpty()) {
					String categoryCertPhotoPath = LIVE_SERVER_PATH + "KAUSHAL_PANJEE/cast/" + categoryCertState;
					categoryCertFilePath = categoryCertPhotoPath + File.separator + attachIdcategoryCert + categoryCert;
					categoryCertPath = MyConstants.getImageAsBase64(categoryCertFilePath);
					map1.put("categoryCertPath", categoryCertPath);
					map1.put("isCastCategory", isCastCategory);
				} else {
					map1.put("categoryCertPath", "N/A");
					map1.put("isCastCategory", isCastCategory);
				}

				/* ===========Minority Certificate============== */
				List<Object[]> minorityCertList = candidateRepo.getCandidateMinorityCertificate(loginid);
				if (minorityCertList != null && minorityCertList.size() != 0) {
					for (Object[] minorityCert1 : minorityCertList) {
						minorityCert = (String) minorityCert1[0];
						attachIdminorityCert = (long) minorityCert1[1];
						minorityCertState = (String) minorityCert1[2];
						isMinority = (String) minorityCert1[3];

					}
				}
				if (minorityCert != null && !minorityCert.isEmpty()) {
					String minorityCertPhotoPath = LIVE_SERVER_PATH + "KAUSHAL_PANJEE/minority/" + minorityCertState;
					minorityCertFilePath = minorityCertPhotoPath + File.separator + attachIdminorityCert + minorityCert;
					minorityCertPath = MyConstants.getImageAsBase64(minorityCertFilePath);
					map1.put("minorityCertPath", minorityCertPath);
					map1.put("isMinority", isMinority);
				} else {
					map1.put("minorityCertPath", "N/A");
					map1.put("isMinority", isMinority);
				}
				

				/* ===========disability Certificate============== */
				List<Object[]> disablityCertList = candidateRepo.getCandidateDisabilityCertificate(loginid);
				if (disablityCertList != null && disablityCertList.size() != 0) {
					for (Object[] disablityCert1 : disablityCertList) {
						disablityCert = (String) disablityCert1[0];
						attachIddisablityCert = (long) disablityCert1[1];
						disablityCertState = (String) disablityCert1[2];
						isDisablity = (String) disablityCert1[3];

					}
				}
				if (disablityCert != null && !disablityCert.isEmpty()) {
					String disablityCertPhotoPath = LIVE_SERVER_PATH + "KAUSHAL_PANJEE/disablity/" + disablityCertState;
					disablityCertFilePath = disablityCertPhotoPath + File.separator + attachIddisablityCert
							+ disablityCert;
					disablityCertPath = MyConstants.getImageAsBase64(disablityCertFilePath);
					map1.put("disablityCertPath", disablityCertPath);
					map1.put("isDisablity", isDisablity);
				} else {
					map1.put("disablityCertPath", "N/A");
					map1.put("isDisablity", isDisablity);
				}
				

				/* ===========Narega Card============== */
				List<Object[]> naregaCardList = candidateRepo.getCandidateNaregaCard(loginid);
				if (naregaCardList != null && naregaCardList.size() != 0) {
					for (Object[] naregaCard1 : naregaCardList) {
						naregaCard = (String) naregaCard1[0];
						attachIdnaregaCard = (long) naregaCard1[1];
						naregaCardState = (String) naregaCard1[2];

					}
				}
				if (naregaCard != null && !naregaCard.isEmpty()) {
					String naregaCardPhotoPath = LIVE_SERVER_PATH + "KAUSHAL_PANJEE/nrega/" + naregaCardState;
					naregaCardFilePath = naregaCardPhotoPath + File.separator + attachIdnaregaCard + naregaCard;
					naregaCardPath = MyConstants.getImageAsBase64(naregaCardFilePath);
					map1.put("naregaCardPath", naregaCardPath);
					map1.put("isNrega", isNrega);
				} else {
					map1.put("naregaCardPath", "N/A");
					map1.put("isNrega", isNrega);
				}
				

				/* ===========Antyodaya Card============== */
				List<Object[]> rationCardList = candidateRepo.getCandidateRationCard(loginid);
				if (rationCardList != null && rationCardList.size() != 0) {
					for (Object[] rationCard1 : rationCardList) {
						rationCard = (String) rationCard1[0];
						attachIdrationCard = (long) rationCard1[1];
						rationCardState = (String) rationCard1[2];
						isRationCard = (String) rationCard1[3];

					}
				}
				if (rationCard != null && !rationCard.isEmpty()) {
					String rationCardPhotoPath = LIVE_SERVER_PATH + "KAUSHAL_PANJEE/ration/" + rationCardState;
					rationCardFilePath = rationCardPhotoPath + File.separator + attachIdrationCard + rationCard;
					rationCardPath = MyConstants.getImageAsBase64(rationCardFilePath);
					map1.put("rationCardPath", rationCardPath);
					map1.put("isRationCard", isRationCard);
				} else {
					map1.put("rationCardPath", "N/A");
					map1.put("isRationCard", isRationCard);
				}
				

				/* ===========RSBY Card============== */
				List<Object[]> rsbyCardList = candidateRepo.getCandidateRsbyCard(loginid);
				if (rsbyCardList != null && rsbyCardList.size() != 0) {
					for (Object[] rsbyCard1 : rsbyCardList) {
						rsbyCard = (String) rsbyCard1[0];
						attachIdrsbyCard = (long) rsbyCard1[1];
						rsbyCardState = (String) rsbyCard1[2];
						isRsby = (String) rsbyCard1[3];

					}
				}
				if (rsbyCard != null && !rsbyCard.isEmpty()) {
					String rsbyCardPhotoPath = LIVE_SERVER_PATH + "KAUSHAL_PANJEE/rsby/" + rsbyCardState;
					rsbyCardFilePath = rsbyCardPhotoPath + File.separator + attachIdrsbyCard + rsbyCard;
					rsbyCardPath = MyConstants.getImageAsBase64(rsbyCardFilePath);
					map1.put("rsbyCardPath", rsbyCardPath);
					map1.put("isRsby", isRsby);
				} else {
					map1.put("rsbyCardPath", "N/A");
					map1.put("isRsby", isRsby);
				}
				

				/* ===========PIP Cert============== */

				List<Object[]> pipCertList = candidateRepo.getCandidatePipCert(loginid);
				if (pipCertList != null && pipCertList.size() != 0) {
					for (Object[] pipCertId : pipCertList) {
						pipCert = (String) pipCertId[0];
						attachIdpipCert = (long) pipCertId[1];
						pipCertState = (String) pipCertId[2];
						isPip = (String) pipCertId[3];

					}
				}
				if (pipCert != null && !pipCert.isEmpty()) {
					String pipCertPhotoPath = LIVE_SERVER_PATH + "KAUSHAL_PANJEE/pip/" + pipCertState;
					pipCertFilePath = pipCertPhotoPath + File.separator + attachIdpipCert + pipCert;
					pipCertPath = MyConstants.getImageAsBase64(pipCertFilePath);
					map1.put("pipCert", pipCertPath);
					map1.put("isPip", isPip);
				} else {
					map1.put("pipCert", "N/A");
					map1.put("isPip", isPip);
				}
				
				
				/* ===========PMAY-G Cert============== */

				List<Object[]> pmaygCertList = candidateRepo.getCandidatePmaygCert(loginid);
				if (pmaygCertList != null && pmaygCertList.size() != 0) {
					for (Object[] pmaygCertId : pmaygCertList) {
						pmaygCert = (String) pmaygCertId[0];
						attachIdpmaygCert = (long) pmaygCertId[1];
						pmaygCertState = (String) pmaygCertId[2];
						isPmayg = (String) pmaygCertId[3];

					}

				}
				if (pmaygCert != null && !pmaygCert.isEmpty()) {
					String pmaygCertPhotoPath = LIVE_SERVER_PATH + "KAUSHAL_PANJEE/pmayg/" + pmaygCertState;
					pmaygCertFilePath = pmaygCertPhotoPath + File.separator + attachIdpmaygCert + pmaygCert;
					pmaygCertPath = MyConstants.getImageAsBase64(pmaygCertFilePath);
					map1.put("pmaygAttachment", pmaygCertPath);
					map1.put("isPmayg", isPmayg);
				} else {
					map1.put("pmaygAttachment", "N/A");
					map1.put("isPmayg", isPmayg);
				}

				wrappedList.add(map1);

				response.setWrappedList(wrappedList);
				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc(HttpStatus.OK.name());
				return response;

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> insertCandiateRecords(RecordVerificationRequest req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				CandidateRecordVerification instance = recordRepo.getInstanceById(req.getInspectionId(),
						req.getBatchId(), req.getCandidateId());
				if (instance == null) {
					CandidateRecordVerification obj = new CandidateRecordVerification();
					obj.setInspectionId(req.getInspectionId());
					obj.setBatchId(req.getBatchId());
					obj.setCandidateId(req.getCandidateId());

					obj.setPovertyProofQid(req.getPovertyProofQid());
					obj.setPovertyProof(req.getPovertyProof());
					obj.setPovertyProofRemark(req.getPovertyProofRemark());
					obj.setCategoryProofQid(req.getCategoryProofQid());
					obj.setCategoryProof(req.getCategoryProof());
					obj.setCategoryProofRemark(req.getCategoryProofRemark());
					obj.setMinorityProofQid(req.getMinorityProofQid());
					obj.setMinorityProof(req.getMinorityProof());
					obj.setMinorityProofRemark(req.getMinorityProofRemark());
					obj.setEducationProofQid(req.getEducationProofQid());
					obj.setEducationProof(req.getEducationProof());
					obj.setEducationProofRemark(req.getEducationProofRemark());
					obj.setPwdProofQid(req.getPwdProofQid());
					obj.setPwdProof(req.getPwdProof());
					obj.setPwdProofRemark(req.getPwdProofRemark());
					obj.setOrgId(auth.getOrgId());
					obj.setHrId(Integer.parseInt(auth.getHrId()));
					obj.setEntityCode(auth.getEntityCode());
					obj.setLevelCd(auth.getLevelCd());
					obj.setStatus(1);
					obj.setCreatedBy(auth.getLoginId());
					obj.setCreatedOn(currentTimestamp);
					recordRepo.save(obj);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					instance.setPovertyProofQid(req.getPovertyProofQid());
					instance.setPovertyProof(req.getPovertyProof());
					instance.setPovertyProofRemark(req.getPovertyProofRemark());
					instance.setCategoryProofQid(req.getCategoryProofQid());
					instance.setCategoryProof(req.getCategoryProof());
					instance.setCategoryProofRemark(req.getCategoryProofRemark());
					instance.setMinorityProofQid(req.getMinorityProofQid());
					instance.setMinorityProof(req.getMinorityProof());
					instance.setMinorityProofRemark(req.getMinorityProofRemark());
					instance.setEducationProofQid(req.getEducationProofQid());
					instance.setEducationProof(req.getEducationProof());
					instance.setEducationProofRemark(req.getEducationProofRemark());
					instance.setPwdProofQid(req.getPwdProofQid());
					instance.setPwdProof(req.getPwdProof());
					instance.setPwdProofRemark(req.getPwdProofRemark());

					instance.setUpdatedBy(auth.getLoginId());
					instance.setUpdatedOn(currentTimestamp);
					recordRepo.save(instance);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getCandiateRecordsVerification(Request req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		List<Object[]> list = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = recordRepo.getCandiateRecordsVerificationList(req.getInspectionId(), req.getBatchId(),
						req.getCandidateId(), auth.getOrgId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();
						map.put("inspectionId", obj[0]);
						map.put("batchId", obj[1]);
						map.put("candidateId", obj[2]);
						map.put("povertyProofQid", obj[3]);
						map.put("povertyProof", obj[4]);
						map.put("povertyProofRemark", obj[5]);
						map.put("categoryProofQid", obj[6]);
						map.put("categoryProof", obj[7]);
						map.put("categoryProofRemark", obj[8]);
						map.put("minorityProofQid", obj[9]);
						map.put("minorityProof", obj[10]);
						map.put("minorityProofRemark", obj[11]);
						map.put("educationProofQid", obj[12]);
						map.put("educationProof", obj[13]);
						map.put("educationProofRemark", obj[14]);
						map.put("pwdProofQid", obj[15]);
						map.put("pwdProof", obj[16]);
						map.put("pwdProofRemark", obj[17]);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getCandiateTodayAttendanceStatus(Request req) {
		Map<String, Object> map1 = new HashMap<>();
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				boolean attendanceFlag = inspectRepo.getCandiateTodayAttendanceStatus(req.getCandidateId(),
						LocalDate.now(), req.getBatchId());
				int attendancePercentage = inspectRepo.getAttendancePercentage(req.getCandidateId());
				String status = "No";
				if (attendancePercentage >= 75) {
					status = "Yes";
				}

				System.out.println("New Date : " + LocalDate.now());
				if (attendanceFlag) {
					map1.put("attendanceStatus", "Attendance Marked");
					map1.put("counsellingStatus", "N/A");
					map1.put("regularAttendance", status);
					map1.put("attendancePercentage", attendancePercentage);
				} else {
					map1.put("attendanceStatus", "Attendance Not Marked");
					map1.put("counsellingStatus", "N/A");
					map1.put("regularAttendance", status);
					map1.put("attendancePercentage", "0");
				}
				wrappedList.add(map1);
				response.setWrappedList(wrappedList);
				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc(HttpStatus.OK.name());
				return response;

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> saveCandiateAttendanceInspection(RecordVerificationRequest req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				CandidateAttendanceVerification instance = attendRepo.getInstanceById(req.getInspectionId(),
						req.getBatchId(), req.getCandidateId());
				if (instance == null) {
					CandidateAttendanceVerification obj = new CandidateAttendanceVerification();
					obj.setInspectionId(req.getInspectionId());
					obj.setBatchId(req.getBatchId());
					obj.setCandidateId(req.getCandidateId());

					obj.setBiomatricAttendanceQid(req.getBiomatricAttendanceQid());
					obj.setBiomatricAttendance(req.getBiomatricAttendance());
					obj.setBiomatricAttendanceRemark(req.getBiomatricAttendanceRemark());
					obj.setAttendanceCounsellingQid(req.getAttendanceCounsellingQid());
					obj.setAttendanceCounselling(req.getAttendanceCounselling());
					obj.setAttendanceCounsellingRemark(req.getAttendanceCounsellingRemark());
					obj.setRegularlyAttendQid(req.getRegularlyAttendQid());
					obj.setRegularlyAttend(req.getRegularlyAttend());
					obj.setRegularlyAttendRemark(req.getRegularlyAttendRemark());
					obj.setOrgId(auth.getOrgId());
					obj.setHrId(Integer.parseInt(auth.getHrId()));
					obj.setEntityCode(auth.getEntityCode());
					obj.setLevelCd(auth.getLevelCd());

					obj.setStatus(1);
					obj.setCreatedBy(auth.getLoginId());
					obj.setCreatedOn(currentTimestamp);
					attendRepo.save(obj);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {

					instance.setBiomatricAttendanceQid(req.getBiomatricAttendanceQid());
					instance.setBiomatricAttendance(req.getBiomatricAttendance());
					instance.setBiomatricAttendanceRemark(req.getBiomatricAttendanceRemark());
					instance.setAttendanceCounsellingQid(req.getAttendanceCounsellingQid());
					instance.setAttendanceCounselling(req.getAttendanceCounselling());
					instance.setAttendanceCounsellingRemark(req.getAttendanceCounsellingRemark());
					instance.setRegularlyAttendQid(req.getRegularlyAttendQid());
					instance.setRegularlyAttend(req.getRegularlyAttend());
					instance.setRegularlyAttendRemark(req.getRegularlyAttendRemark());
					instance.setUpdatedBy(auth.getLoginId());
					instance.setUpdatedOn(currentTimestamp);
					attendRepo.save(instance);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getCandiateAttendanceInspectionDetails(Request req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		List<Object[]> list = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = attendRepo.getCandiateAttendanceInspectionDetailsList(req.getInspectionId(), req.getBatchId(),
						req.getCandidateId(), auth.getOrgId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();
						map.put("inspectionId", obj[0]);
						map.put("batchId", obj[1]);
						map.put("candidateId", obj[2]);
						map.put("biomatricAttendanceQid", obj[3]);
						map.put("biomatricAttendance", obj[4]);
						map.put("biomatricAttendanceRemark", obj[5]);
						map.put("attendanceCounsellingQid", obj[6]);
						map.put("attendanceCounselling", obj[7]);
						map.put("attendanceCounsellingRemark", obj[8]);
						map.put("regularlyAttendQid", obj[9]);
						map.put("regularlyAttend", obj[10]);
						map.put("regularlyAttendRemark", obj[11]);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getBatchCandidateInspectionSectionStatus(Request req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		List<Object[]> list = null;
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = inspectRepo.getBatchCandidateInspectionSectionStatusList(req.getInspectionId(),
						req.getCandidateId(), auth.getOrgId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();
						map.put("recordStatus", obj[0]);
						map.put("attendanceStatus", obj[1]);
						map.put("assessmentStatus", obj[2]);
						map.put("learningMaterialStatus", obj[3]);
						map.put("entitlementsDistributionStatus", obj[4]);
						map.put("rfVerificationStatus", obj[5]);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getAssessmentStatusForInspection(Request req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		// List<Object[]> list = null;
		String isPresent = "No";
		String assessmentDate = "N/A";
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				// list =
				// inspectRepo.getBatchCandidateInspectionSectionStatusList(req.getInspectionId(),req.getCandidateId());

				// if (list != null && !list.isEmpty()) {
				// wrappedList = list.stream().map(obj -> {

				Map<String, Object> map = new LinkedHashMap<String, Object>();
				map.put("assessmentStatus", "Confirmed");
				map.put("isPresent", isPresent);
				map.put("assessmentDate", assessmentDate);
				// return map;

				// }).collect(Collectors.toList());
				wrappedList.add(map);
				response.setWrappedList(wrappedList);
				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc(HttpStatus.OK.name());
				return response;

				/*
				 * } else { response.setResponseCode(MyConstants.dataCodeErr);
				 * response.setResponseDesc(MyConstants.dataNameErr); return response; }
				 */

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> saveCandiateAssessmentInspection(AssessmentInspectionRequest req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				CandidateAssessmentInspection instance = assessRepo.getInstanceById(req.getInspectionId(),
						req.getBatchId(), req.getCandidateId());
				if (instance == null) {
					CandidateAssessmentInspection obj = new CandidateAssessmentInspection();
					obj.setInspectionId(req.getInspectionId());
					obj.setBatchId(req.getBatchId());
					obj.setCandidateId(req.getCandidateId());
					obj.setPresentAssessmentQid(req.getPresentAssessmentQid());
					obj.setPresentAssessment(req.getPresentAssessment());
					obj.setPresentAssessmentRemark(req.getPresentAssessmentRemark());
					obj.setCameraVerifiedQid(req.getCameraVerifiedQid());
					obj.setCameraVerified(req.getCameraVerified());
					obj.setCameraVerifiedRemark(req.getCameraVerifiedRemark());
					obj.setSeriousnessQid(req.getSeriousnessQid());
					obj.setSeriousness(req.getSeriousness());
					obj.setSeriousnessRemark(req.getSeriousnessRemark());
					obj.setMalpracticesObservedQid(req.getMalpracticesObservedQid());
					obj.setMalpracticesObserved(req.getMalpracticesObserved());
					obj.setMalpracticesObservedRemark(req.getMalpracticesObservedRemark());
					obj.setActualAndRevaluationMarksQid(req.getActualAndRevaluationMarksQid());
					obj.setActualAndRevaluationMarks(req.getActualAndRevaluationMarks());
					obj.setActualAndRevaluationMarksRemark(req.getActualAndRevaluationMarksRemark());
					obj.setRetestMarksDifferenceQid(req.getRetestMarksDifferenceQid());
					obj.setRetestMarksDifference(req.getRetestMarksDifference());
					obj.setRetestMarksDifferenceRemark(req.getRetestMarksDifferenceRemark());
					obj.setOrgId(auth.getOrgId());
					obj.setHrId(Integer.parseInt(auth.getHrId()));
					obj.setEntityCode(auth.getEntityCode());
					obj.setLevelCd(auth.getLevelCd());
					obj.setStatus(1);
					obj.setCreatedBy(auth.getLoginId());
					obj.setCreatedOn(currentTimestamp);
					assessRepo.save(obj);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					instance.setPresentAssessmentQid(req.getPresentAssessmentQid());
					instance.setPresentAssessment(req.getPresentAssessment());
					instance.setPresentAssessmentRemark(req.getPresentAssessmentRemark());
					instance.setCameraVerifiedQid(req.getCameraVerifiedQid());
					instance.setCameraVerified(req.getCameraVerified());
					instance.setCameraVerifiedRemark(req.getCameraVerifiedRemark());
					instance.setSeriousnessQid(req.getSeriousnessQid());
					instance.setSeriousness(req.getSeriousness());
					instance.setSeriousnessRemark(req.getSeriousnessRemark());
					instance.setMalpracticesObservedQid(req.getMalpracticesObservedQid());
					instance.setMalpracticesObserved(req.getMalpracticesObserved());
					instance.setMalpracticesObservedRemark(req.getMalpracticesObservedRemark());
					instance.setActualAndRevaluationMarksQid(req.getActualAndRevaluationMarksQid());
					instance.setActualAndRevaluationMarks(req.getActualAndRevaluationMarks());
					instance.setActualAndRevaluationMarksRemark(req.getActualAndRevaluationMarksRemark());
					instance.setRetestMarksDifferenceQid(req.getRetestMarksDifferenceQid());
					instance.setRetestMarksDifference(req.getRetestMarksDifference());
					instance.setRetestMarksDifferenceRemark(req.getRetestMarksDifferenceRemark());
					instance.setUpdatedBy(auth.getLoginId());
					instance.setUpdatedOn(currentTimestamp);
					assessRepo.save(instance);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getCandidateAssessmentInspection(Request req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		List<Object[]> list = null;

		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = assessRepo.getCandidateAssessmentInspectionList(req.getInspectionId(), req.getBatchId(),
						req.getCandidateId(), auth.getOrgId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();
						map.put("inspectionId", obj[0]);
						map.put("batchId", obj[1]);
						map.put("candidateId", obj[2]);
						map.put("presentAssessmentQid", obj[3]);
						map.put("presentAssessment", obj[4]);
						map.put("presentAssessmentRemark", obj[5]);
						map.put("cameraVerifiedQid", obj[6]);
						map.put("cameraVerified", obj[7]);
						map.put("cameraVerifiedRemark", obj[8]);
						map.put("seriousnessQid", obj[9]);
						map.put("seriousness", obj[10]);
						map.put("seriousnessRemark", obj[11]);
						map.put("malpracticesObservedQid", obj[12]);
						map.put("malpracticesObserved", obj[13]);
						map.put("malpracticesObservedRemark", obj[14]);
						map.put("actualAndRevaluationMarksQid", obj[15]);
						map.put("actualAndRevaluationMarks", obj[16]);
						map.put("actualAndRevaluationMarksRemark", obj[17]);
						map.put("retestMarksDifferenceQid", obj[18]);
						map.put("retestMarksDifference", obj[19]);
						map.put("retestMarksDifferenceRemark", obj[20]);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> insertDistributedLearningMaterialInspectionDetails(
			DistributedLearningMaterialInspectionRequest req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String domainCurriculumAttachment = req.getDomainCurriculumAttachment();
		String BilingualTlmItSkillsAttachment = req.getBilingualTlmItSkillsAttachment();
		String BilingualTlmSoftSkillsAttachment = req.getBilingualTlmSoftSkillsAttachment();
		String BilingualTlmEnglishSkillsAttachment = req.getBilingualTlmEnglishSkillsAttachment();
		String trainingKitAttachment = req.getTrainingKitAttachment();
		String bilingualIDCardAttachment = req.getBilingualIDCardAttachment();
		String practicalLearningProvidedAttachment = req.getPracticalLearningProvidedAttachment();
		String UsageLabEquipmentAttachment = req.getUsageLabEquipmentAttachment();
		String tabletsUploadedAttachment = req.getTabletsUploadedAttachment();
		String IpEnabledCameraFootageAssessmentsAttachment = req.getIpEnabledCameraFootageAssessmentsAttachment();

		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				DistributedTeachingLearningMaterialInspectionEntity instance = materialRepo
						.getInstanceById(req.getInspectionId(), req.getBatchId(), req.getCandidateId());
				if (instance == null) {
					DistributedTeachingLearningMaterialInspectionEntity obj = new DistributedTeachingLearningMaterialInspectionEntity();
					obj.setInspectionId(req.getInspectionId());
					obj.setBatchId(req.getBatchId());
					obj.setCandidateId(req.getCandidateId());

					obj.setDomainCurriculumQid(req.getDomainCurriculumQid());
					obj.setDomainCurriculum(req.getDomainCurriculum());
					obj.setDomainCurriculumRemark(req.getDomainCurriculumRemark());
					obj.setDomainCurriculumPiaRemark(req.getDomainCurriculumPiaRemark());

					if (domainCurriculumAttachment != null) {
						obj.setDomainCurriculumAttachment("_DomainCurriculum");
					}

					obj.setBilingualTlmItSkillsQid(req.getBilingualTlmItSkillsQid());
					obj.setBilingualTlmItSkills(req.getBilingualTlmItSkills());
					obj.setBilingualTlmItSkillsRemark(req.getBilingualTlmItSkillsRemark());
					obj.setBilingualTlmItSkillsPiaRemark(req.getBilingualTlmItSkillsPiaRemark());

					if (BilingualTlmItSkillsAttachment != null) {
						obj.setBilingualTlmItSkillsAttachment("_BilingualTlmItSkills");
					}

					obj.setBilingualTlmSoftSkillsQid(req.getBilingualTlmSoftSkillsQid());
					obj.setBilingualTlmSoftSkills(req.getBilingualTlmSoftSkills());
					obj.setBilingualTlmSoftSkillsRemark(req.getBilingualTlmSoftSkillsRemark());
					obj.setBilingualTlmSoftSkillsPiaRemark(req.getBilingualTlmSoftSkillsPiaRemark());

					if (BilingualTlmSoftSkillsAttachment != null) {
						obj.setBilingualTlmSoftSkillsAttachment("_BilingualTlmSoftSkills");
					}

					obj.setBilingualTlmEnglishSkillsQid(req.getBilingualTlmEnglishSkillsQid());
					obj.setBilingualTlmEnglishSkills(req.getBilingualTlmEnglishSkills());
					obj.setBilingualTlmEnglishSkillsRemark(req.getBilingualTlmEnglishSkillsRemark());
					obj.setBilingualTlmEnglishSkillsPiaRemark(req.getBilingualTlmEnglishSkillsPiaRemark());

					if (BilingualTlmEnglishSkillsAttachment != null) {
						obj.setBilingualTlmEnglishSkillsAttachment("_BilingualTlmEnglishSkills");
					}

					obj.setTrainingKitQid(req.getTrainingKitQid());
					obj.setTrainingKit(req.getTrainingKit());
					obj.setTrainingKitRemark(req.getTrainingKitRemark());
					obj.setTrainingKitPiaRemark(req.getTrainingKitPiaRemark());

					if (trainingKitAttachment != null) {
						obj.setTrainingKitAttachment("_TrainingKit");
					}

					obj.setBilingualIDCardQid(req.getBilingualIDCardQid());
					obj.setBilingualIDCard(req.getBilingualIDCard());
					obj.setBilingualIDCardRemark(req.getBilingualIDCardRemark());
					obj.setBilingualIDCardPiaRemark(req.getBilingualIDCardPiaRemark());

					if (bilingualIDCardAttachment != null) {
						obj.setBilingualIDCardAttachment("_BilingualIDCard");
					}

					obj.setPracticalLearningProvidedQid(req.getPracticalLearningProvidedQid());
					obj.setPracticalLearningProvided(req.getPracticalLearningProvided());
					obj.setPracticalLearningProvidedRemark(req.getPracticalLearningProvidedRemark());
					obj.setPracticalLearningProvidedPiaRemark(req.getPracticalLearningProvidedPiaRemark());

					if (practicalLearningProvidedAttachment != null) {
						obj.setPracticalLearningProvidedAttachment("_PracticalLearningProvided");
					}

					obj.setUsageLabEquipmentQid(req.getUsageLabEquipmentQid());
					obj.setUsageLabEquipment(req.getUsageLabEquipment());
					obj.setUsageLabEquipmentRemark(req.getUsageLabEquipmentRemark());
					obj.setUsageLabEquipmentPiaRemark(req.getUsageLabEquipmentPiaRemark());

					if (UsageLabEquipmentAttachment != null) {
						obj.setUsageLabEquipmentAttachment("_UsageLabEquipment");
					}

					obj.setTabletsUploadedQid(req.getTabletsUploadedQid());
					obj.setTabletsUploaded(req.getTabletsUploaded());
					obj.setTabletsUploadedRemark(req.getTabletsUploadedRemark());
					obj.setTabletsUploadedPiaRemark(req.getTabletsUploadedPiaRemark());

					if (tabletsUploadedAttachment != null) {
						obj.setTabletsUploadedAttachment("_TabletsUploaded");
					}

					obj.setIpEnabledCameraFootageAssessmentsQid(req.getIpEnabledCameraFootageAssessmentsQid());
					obj.setIpEnabledCameraFootageAssessments(req.getIpEnabledCameraFootageAssessments());
					obj.setIpEnabledCameraFootageAssessmentsRemark(req.getIpEnabledCameraFootageAssessmentsRemark());
					obj.setIpEnabledCameraFootageAssessmentsPiaRemark(
							req.getIpEnabledCameraFootageAssessmentsPiaRemark());

					if (IpEnabledCameraFootageAssessmentsAttachment != null) {
						obj.setIpEnabledCameraFootageAssessmentsAttachment("_IpEnabledCameraFootageAssessments");
					}

					obj.setOrgId(auth.getOrgId());
					obj.setHrId(Integer.parseInt(auth.getHrId()));
					obj.setEntityCode(auth.getEntityCode());
					obj.setLevelCd(auth.getLevelCd());

					obj.setStatus(1);
					obj.setCreatedBy(auth.getLoginId());
					obj.setCreatedOn(currentTimestamp);

					DistributedTeachingLearningMaterialInspectionEntity entity = (DistributedTeachingLearningMaterialInspectionEntity) materialRepo
							.save(obj);

					// =======================================================//

					if (domainCurriculumAttachment != null) {
						byte[] domainCurriculumAttachmentDecodeBytes = null;
						if (domainCurriculumAttachment != null) {
							domainCurriculumAttachmentDecodeBytes = Base64.getDecoder()
									.decode(domainCurriculumAttachment);
						}
						String domainCurriculumfileType = MyConstants
								.detectFileType(domainCurriculumAttachmentDecodeBytes);
						if (domainCurriculumfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile domainCurriculum = MyConstants.convertToMultipartFile(
								domainCurriculumAttachmentDecodeBytes, domainCurriculumfileType);
						upLoadFileOnServer("DomainCurriculum", domainCurriculum, entity.getId());
					}

					// ==========================================================//

					if (BilingualTlmItSkillsAttachment != null) {
						byte[] bilingualTlmItSkillsDecodeBytes = null;
						if (BilingualTlmItSkillsAttachment != null) {
							bilingualTlmItSkillsDecodeBytes = Base64.getDecoder()
									.decode(BilingualTlmItSkillsAttachment);
						}
						String bilingualTlmItSkillsfileType = MyConstants
								.detectFileType(bilingualTlmItSkillsDecodeBytes);
						if (bilingualTlmItSkillsfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile bilingualTlmItSkills = MyConstants
								.convertToMultipartFile(bilingualTlmItSkillsDecodeBytes, bilingualTlmItSkillsfileType);
						upLoadFileOnServer("BilingualTlmItSkills", bilingualTlmItSkills, entity.getId());
					}

					// ==========================================================//

					if (BilingualTlmSoftSkillsAttachment != null) {
						byte[] bilingualTlmSoftSkillsDecodeBytes = null;
						if (BilingualTlmSoftSkillsAttachment != null) {
							bilingualTlmSoftSkillsDecodeBytes = Base64.getDecoder()
									.decode(BilingualTlmSoftSkillsAttachment);
						}
						String bilingualTlmSoftSkillsfileType = MyConstants
								.detectFileType(bilingualTlmSoftSkillsDecodeBytes);
						if (bilingualTlmSoftSkillsfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile bilingualTlmSoftSkills = MyConstants.convertToMultipartFile(
								bilingualTlmSoftSkillsDecodeBytes, bilingualTlmSoftSkillsfileType);
						upLoadFileOnServer("BilingualTlmSoftSkills", bilingualTlmSoftSkills, entity.getId());
					}

					// ==========================================================//

					if (BilingualTlmEnglishSkillsAttachment != null) {
						byte[] bilingualTlmEnglishSkillsDecodeBytes = Base64.getDecoder()
								.decode(BilingualTlmEnglishSkillsAttachment);

						String bilingualTlmEnglishSkillsfileType = MyConstants
								.detectFileType(bilingualTlmEnglishSkillsDecodeBytes);
						if (bilingualTlmEnglishSkillsfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile bilingualTlmEnglishSkills = MyConstants.convertToMultipartFile(
								bilingualTlmEnglishSkillsDecodeBytes, bilingualTlmEnglishSkillsfileType);
						upLoadFileOnServer("BilingualTlmEnglishSkills", bilingualTlmEnglishSkills, entity.getId());
					}

					// ==========================================================//

					if (trainingKitAttachment != null) {
						byte[] trainingKitDecodeBytes = Base64.getDecoder().decode(trainingKitAttachment);

						String trainingKitfileType = MyConstants.detectFileType(trainingKitDecodeBytes);
						if (trainingKitfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile trainingKit = MyConstants.convertToMultipartFile(trainingKitDecodeBytes,
								trainingKitfileType);
						upLoadFileOnServer("TrainingKit", trainingKit, entity.getId());
					}

					// ==========================================================//

					if (bilingualIDCardAttachment != null) {
						byte[] bilingualIDCardDecodeBytes = Base64.getDecoder().decode(bilingualIDCardAttachment);

						String bilingualIDCardfileType = MyConstants.detectFileType(bilingualIDCardDecodeBytes);
						if (bilingualIDCardfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile bilingualIDCard = MyConstants.convertToMultipartFile(bilingualIDCardDecodeBytes,
								bilingualIDCardfileType);
						upLoadFileOnServer("BilingualIDCard", bilingualIDCard, entity.getId());
					}

					// ==========================================================//

					if (practicalLearningProvidedAttachment != null) {
						byte[] practicalLearningProvidedDecodeBytes = Base64.getDecoder()
								.decode(practicalLearningProvidedAttachment);

						String practicalLearningProvidedfileType = MyConstants
								.detectFileType(practicalLearningProvidedDecodeBytes);
						if (practicalLearningProvidedfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile practicalLearningProvided = MyConstants.convertToMultipartFile(
								practicalLearningProvidedDecodeBytes, practicalLearningProvidedfileType);
						upLoadFileOnServer("PracticalLearningProvided", practicalLearningProvided, entity.getId());
					}

					// ==========================================================//

					if (UsageLabEquipmentAttachment != null) {
						byte[] usageLabEquipmentDecodeBytes = Base64.getDecoder().decode(UsageLabEquipmentAttachment);

						String usageLabEquipmentfileType = MyConstants.detectFileType(usageLabEquipmentDecodeBytes);
						if (usageLabEquipmentfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile usageLabEquipment = MyConstants
								.convertToMultipartFile(usageLabEquipmentDecodeBytes, usageLabEquipmentfileType);
						upLoadFileOnServer("UsageLabEquipment", usageLabEquipment, entity.getId());
					}

					// ==========================================================//

					if (tabletsUploadedAttachment != null) {
						byte[] tabletsUploadedDecodeBytes = Base64.getDecoder().decode(tabletsUploadedAttachment);

						String tabletsUploadedfileType = MyConstants.detectFileType(tabletsUploadedDecodeBytes);
						if (tabletsUploadedfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile tabletsUploaded = MyConstants.convertToMultipartFile(tabletsUploadedDecodeBytes,
								tabletsUploadedfileType);
						upLoadFileOnServer("TabletsUploaded", tabletsUploaded, entity.getId());
					}

					// ==========================================================//

					if (IpEnabledCameraFootageAssessmentsAttachment != null) {
						byte[] ipEnabledCameraFootageAssessmentsDecodeBytes = Base64.getDecoder()
								.decode(IpEnabledCameraFootageAssessmentsAttachment);

						String ipEnabledCameraFootageAssessmentsfileType = MyConstants
								.detectFileType(ipEnabledCameraFootageAssessmentsDecodeBytes);
						if (ipEnabledCameraFootageAssessmentsfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile ipEnabledCameraFootageAssessments = MyConstants.convertToMultipartFile(
								ipEnabledCameraFootageAssessmentsDecodeBytes,
								ipEnabledCameraFootageAssessmentsfileType);
						upLoadFileOnServer("IpEnabledCameraFootageAssessments", ipEnabledCameraFootageAssessments,
								entity.getId());
					}

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {

					instance.setDomainCurriculumQid(req.getDomainCurriculumQid());
					instance.setDomainCurriculum(req.getDomainCurriculum());
					instance.setDomainCurriculumRemark(req.getDomainCurriculumRemark());
					instance.setDomainCurriculumPiaRemark(req.getDomainCurriculumPiaRemark());

					if (domainCurriculumAttachment != null) {
						instance.setDomainCurriculumAttachment("_DomainCurriculum");
					}

					instance.setBilingualTlmItSkillsQid(req.getBilingualTlmItSkillsQid());
					instance.setBilingualTlmItSkills(req.getBilingualTlmItSkills());
					instance.setBilingualTlmItSkillsRemark(req.getBilingualTlmItSkillsRemark());
					instance.setBilingualTlmItSkillsPiaRemark(req.getBilingualTlmItSkillsPiaRemark());

					if (BilingualTlmItSkillsAttachment != null) {
						instance.setBilingualTlmItSkillsAttachment("_BilingualTlmItSkills");
					}

					instance.setBilingualTlmSoftSkillsQid(req.getBilingualTlmSoftSkillsQid());
					instance.setBilingualTlmSoftSkills(req.getBilingualTlmSoftSkills());
					instance.setBilingualTlmSoftSkillsRemark(req.getBilingualTlmSoftSkillsRemark());
					instance.setBilingualTlmSoftSkillsPiaRemark(req.getBilingualTlmSoftSkillsPiaRemark());

					if (BilingualTlmSoftSkillsAttachment != null) {
						instance.setBilingualTlmSoftSkillsAttachment("_BilingualTlmSoftSkills");
					}

					instance.setBilingualTlmEnglishSkillsQid(req.getBilingualTlmEnglishSkillsQid());
					instance.setBilingualTlmEnglishSkills(req.getBilingualTlmEnglishSkills());
					instance.setBilingualTlmEnglishSkillsRemark(req.getBilingualTlmEnglishSkillsRemark());
					instance.setBilingualTlmEnglishSkillsPiaRemark(req.getBilingualTlmEnglishSkillsPiaRemark());

					if (BilingualTlmEnglishSkillsAttachment != null) {
						instance.setBilingualTlmEnglishSkillsAttachment("_BilingualTlmEnglishSkills");
					}

					instance.setTrainingKitQid(req.getTrainingKitQid());
					instance.setTrainingKit(req.getTrainingKit());
					instance.setTrainingKitRemark(req.getTrainingKitRemark());
					instance.setTrainingKitPiaRemark(req.getTrainingKitPiaRemark());

					if (trainingKitAttachment != null) {
						instance.setTrainingKitAttachment("_TrainingKit");
					}

					instance.setBilingualIDCardQid(req.getBilingualIDCardQid());
					instance.setBilingualIDCard(req.getBilingualIDCard());
					instance.setBilingualIDCardRemark(req.getBilingualIDCardRemark());
					instance.setBilingualIDCardPiaRemark(req.getBilingualIDCardPiaRemark());

					if (bilingualIDCardAttachment != null) {
						instance.setBilingualIDCardAttachment("_BilingualIDCard");
					}

					instance.setPracticalLearningProvidedQid(req.getPracticalLearningProvidedQid());
					instance.setPracticalLearningProvided(req.getPracticalLearningProvided());
					instance.setPracticalLearningProvidedRemark(req.getPracticalLearningProvidedRemark());
					instance.setPracticalLearningProvidedPiaRemark(req.getPracticalLearningProvidedPiaRemark());

					if (practicalLearningProvidedAttachment != null) {
						instance.setPracticalLearningProvidedAttachment("_PracticalLearningProvided");
					}

					instance.setUsageLabEquipmentQid(req.getUsageLabEquipmentQid());
					instance.setUsageLabEquipment(req.getUsageLabEquipment());
					instance.setUsageLabEquipmentRemark(req.getUsageLabEquipmentRemark());
					instance.setUsageLabEquipmentPiaRemark(req.getUsageLabEquipmentPiaRemark());

					if (UsageLabEquipmentAttachment != null) {
						instance.setUsageLabEquipmentAttachment("_UsageLabEquipment");
					}

					instance.setTabletsUploadedQid(req.getTabletsUploadedQid());
					instance.setTabletsUploaded(req.getTabletsUploaded());
					instance.setTabletsUploadedRemark(req.getTabletsUploadedRemark());
					instance.setTabletsUploadedPiaRemark(req.getTabletsUploadedPiaRemark());

					if (tabletsUploadedAttachment != null) {
						instance.setTabletsUploadedAttachment("_TabletsUploaded");
					}

					instance.setIpEnabledCameraFootageAssessmentsQid(req.getIpEnabledCameraFootageAssessmentsQid());
					instance.setIpEnabledCameraFootageAssessments(req.getIpEnabledCameraFootageAssessments());
					instance.setIpEnabledCameraFootageAssessmentsRemark(
							req.getIpEnabledCameraFootageAssessmentsRemark());
					instance.setIpEnabledCameraFootageAssessmentsPiaRemark(
							req.getIpEnabledCameraFootageAssessmentsPiaRemark());

					if (IpEnabledCameraFootageAssessmentsAttachment != null) {
						instance.setIpEnabledCameraFootageAssessmentsAttachment("_IpEnabledCameraFootageAssessments");
					}

					instance.setUpdatedBy(auth.getLoginId());
					instance.setUpdatedOn(currentTimestamp);
					materialRepo.save(instance);

					// =======================================================//

					if (domainCurriculumAttachment != null) {
						byte[] domainCurriculumAttachmentDecodeBytes = null;
						if (domainCurriculumAttachment != null) {
							domainCurriculumAttachmentDecodeBytes = Base64.getDecoder()
									.decode(domainCurriculumAttachment);
						}
						String domainCurriculumfileType = MyConstants
								.detectFileType(domainCurriculumAttachmentDecodeBytes);
						if (domainCurriculumfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile domainCurriculum = MyConstants.convertToMultipartFile(
								domainCurriculumAttachmentDecodeBytes, domainCurriculumfileType);
						upLoadFileOnServer("DomainCurriculum", domainCurriculum, instance.getId());
					}

					// ==========================================================//

					if (BilingualTlmItSkillsAttachment != null) {
						byte[] bilingualTlmItSkillsDecodeBytes = null;
						if (BilingualTlmItSkillsAttachment != null) {
							bilingualTlmItSkillsDecodeBytes = Base64.getDecoder()
									.decode(BilingualTlmItSkillsAttachment);
						}
						String bilingualTlmItSkillsfileType = MyConstants
								.detectFileType(bilingualTlmItSkillsDecodeBytes);
						if (bilingualTlmItSkillsfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile bilingualTlmItSkills = MyConstants
								.convertToMultipartFile(bilingualTlmItSkillsDecodeBytes, bilingualTlmItSkillsfileType);
						upLoadFileOnServer("BilingualTlmItSkills", bilingualTlmItSkills, instance.getId());
					}

					// ==========================================================//

					if (BilingualTlmSoftSkillsAttachment != null) {
						byte[] bilingualTlmSoftSkillsDecodeBytes = null;
						if (BilingualTlmSoftSkillsAttachment != null) {
							bilingualTlmSoftSkillsDecodeBytes = Base64.getDecoder()
									.decode(BilingualTlmSoftSkillsAttachment);
						}
						String bilingualTlmSoftSkillsfileType = MyConstants
								.detectFileType(bilingualTlmSoftSkillsDecodeBytes);
						if (bilingualTlmSoftSkillsfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile bilingualTlmSoftSkills = MyConstants.convertToMultipartFile(
								bilingualTlmSoftSkillsDecodeBytes, bilingualTlmSoftSkillsfileType);
						upLoadFileOnServer("BilingualTlmSoftSkills", bilingualTlmSoftSkills, instance.getId());
					}

					// ==========================================================//

					if (BilingualTlmEnglishSkillsAttachment != null) {
						byte[] bilingualTlmEnglishSkillsDecodeBytes = Base64.getDecoder()
								.decode(BilingualTlmEnglishSkillsAttachment);

						String bilingualTlmEnglishSkillsfileType = MyConstants
								.detectFileType(bilingualTlmEnglishSkillsDecodeBytes);
						if (bilingualTlmEnglishSkillsfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile bilingualTlmEnglishSkills = MyConstants.convertToMultipartFile(
								bilingualTlmEnglishSkillsDecodeBytes, bilingualTlmEnglishSkillsfileType);
						upLoadFileOnServer("BilingualTlmEnglishSkills", bilingualTlmEnglishSkills, instance.getId());
					}

					// ==========================================================//

					if (trainingKitAttachment != null) {
						byte[] trainingKitDecodeBytes = Base64.getDecoder().decode(trainingKitAttachment);

						String trainingKitfileType = MyConstants.detectFileType(trainingKitDecodeBytes);
						if (trainingKitfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile trainingKit = MyConstants.convertToMultipartFile(trainingKitDecodeBytes,
								trainingKitfileType);
						upLoadFileOnServer("TrainingKit", trainingKit, instance.getId());
					}

					// ==========================================================//

					if (bilingualIDCardAttachment != null) {
						byte[] bilingualIDCardDecodeBytes = Base64.getDecoder().decode(bilingualIDCardAttachment);

						String bilingualIDCardfileType = MyConstants.detectFileType(bilingualIDCardDecodeBytes);
						if (bilingualIDCardfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile bilingualIDCard = MyConstants.convertToMultipartFile(bilingualIDCardDecodeBytes,
								bilingualIDCardfileType);
						upLoadFileOnServer("BilingualIDCard", bilingualIDCard, instance.getId());
					}

					// ==========================================================//

					if (practicalLearningProvidedAttachment != null) {
						byte[] practicalLearningProvidedDecodeBytes = Base64.getDecoder()
								.decode(practicalLearningProvidedAttachment);

						String practicalLearningProvidedfileType = MyConstants
								.detectFileType(practicalLearningProvidedDecodeBytes);
						if (practicalLearningProvidedfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile practicalLearningProvided = MyConstants.convertToMultipartFile(
								practicalLearningProvidedDecodeBytes, practicalLearningProvidedfileType);
						upLoadFileOnServer("PracticalLearningProvided", practicalLearningProvided, instance.getId());
					}

					// ==========================================================//

					if (UsageLabEquipmentAttachment != null) {
						byte[] usageLabEquipmentDecodeBytes = Base64.getDecoder().decode(UsageLabEquipmentAttachment);

						String usageLabEquipmentfileType = MyConstants.detectFileType(usageLabEquipmentDecodeBytes);
						if (usageLabEquipmentfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile usageLabEquipment = MyConstants
								.convertToMultipartFile(usageLabEquipmentDecodeBytes, usageLabEquipmentfileType);
						upLoadFileOnServer("UsageLabEquipment", usageLabEquipment, instance.getId());
					}

					// ==========================================================//

					if (tabletsUploadedAttachment != null) {
						byte[] tabletsUploadedDecodeBytes = Base64.getDecoder().decode(tabletsUploadedAttachment);

						String tabletsUploadedfileType = MyConstants.detectFileType(tabletsUploadedDecodeBytes);
						if (tabletsUploadedfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile tabletsUploaded = MyConstants.convertToMultipartFile(tabletsUploadedDecodeBytes,
								tabletsUploadedfileType);
						upLoadFileOnServer("TabletsUploaded", tabletsUploaded, instance.getId());
					}

					// ==========================================================//

					if (IpEnabledCameraFootageAssessmentsAttachment != null) {
						byte[] ipEnabledCameraFootageAssessmentsDecodeBytes = Base64.getDecoder()
								.decode(IpEnabledCameraFootageAssessmentsAttachment);

						String ipEnabledCameraFootageAssessmentsfileType = MyConstants
								.detectFileType(ipEnabledCameraFootageAssessmentsDecodeBytes);
						if (ipEnabledCameraFootageAssessmentsfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile ipEnabledCameraFootageAssessments = MyConstants.convertToMultipartFile(
								ipEnabledCameraFootageAssessmentsDecodeBytes,
								ipEnabledCameraFootageAssessmentsfileType);
						upLoadFileOnServer("IpEnabledCameraFootageAssessments", ipEnabledCameraFootageAssessments,
								instance.getId());
					}

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getDistributedLearningMaterialInspectionDetails(Request req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		List<Object[]> list = null;

		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = materialRepo.getDistributedLearningMaterialInspectionDetailsList(req.getInspectionId(),
						req.getBatchId(), req.getCandidateId(), auth.getOrgId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();
						long distributedLearningMaterialId = (long) obj[0];
						String domainCurriculumAttachment = (String) obj[7];
						String bilingualTlmItSkillsAttachment = (String) obj[11];
						String bilingualTlmSoftSkillsAttachment = (String) obj[15];
						String bilingualTlmEnglishSkillsAttachment = (String) obj[19];
						String trainingKitAttachment = (String) obj[23];
						String bilingualIDCardAttachment = (String) obj[27];
						String practicalLearningProvidedAttachment = (String) obj[31];
						String usageLabEquipmentAttachment = (String) obj[35];
						String tabletsUploadedAttachment = (String) obj[39];
						String ipEnabledCameraFootageAssessmentsAttachment = (String) obj[43];

						String domainCurriculumPath = LIVE_SERVER_PATH + "DDUGKYAPP/INSPECTION/"
								+ distributedLearningMaterialId + domainCurriculumAttachment + ".jpg";
						String bilingualTlmItSkillsPath = LIVE_SERVER_PATH + "DDUGKYAPP/INSPECTION/"
								+ distributedLearningMaterialId + bilingualTlmItSkillsAttachment + ".jpg";
						String bilingualTlmSoftSkillsPath = LIVE_SERVER_PATH + "DDUGKYAPP/INSPECTION/"
								+ distributedLearningMaterialId + bilingualTlmSoftSkillsAttachment + ".jpg";
						String bilingualTlmEnglishSkillsPath = LIVE_SERVER_PATH + "DDUGKYAPP/INSPECTION/"
								+ distributedLearningMaterialId + bilingualTlmEnglishSkillsAttachment + ".jpg";

						String trainingKitPath = LIVE_SERVER_PATH + "DDUGKYAPP/INSPECTION/"
								+ distributedLearningMaterialId + trainingKitAttachment + ".jpg";

						String bilingualIDCardPath = LIVE_SERVER_PATH + "DDUGKYAPP/INSPECTION/"
								+ distributedLearningMaterialId + bilingualIDCardAttachment + ".jpg";

						String practicalLearningProvidedPath = LIVE_SERVER_PATH + "DDUGKYAPP/INSPECTION/"
								+ distributedLearningMaterialId + practicalLearningProvidedAttachment + ".jpg";

						String usageLabEquipmentPath = LIVE_SERVER_PATH + "DDUGKYAPP/INSPECTION/"
								+ distributedLearningMaterialId + usageLabEquipmentAttachment + ".jpg";

						String tabletsUploadedPath = LIVE_SERVER_PATH + "DDUGKYAPP/INSPECTION/"
								+ distributedLearningMaterialId + tabletsUploadedAttachment + ".jpg";

						String ipEnabledCameraFootageAssessmentsPath = LIVE_SERVER_PATH + "DDUGKYAPP/INSPECTION/"
								+ distributedLearningMaterialId + ipEnabledCameraFootageAssessmentsAttachment + ".jpg";

						String domainCurriculumImage = MyConstants.getImageAsBase64(domainCurriculumPath);
						String bilingualTlmItSkillsImage = MyConstants.getImageAsBase64(bilingualTlmItSkillsPath);
						String bilingualTlmSoftSkillsImage = MyConstants.getImageAsBase64(bilingualTlmSoftSkillsPath);
						String bilingualTlmEnglishSkillsImage = MyConstants
								.getImageAsBase64(bilingualTlmEnglishSkillsPath);
						String trainingKitImage = MyConstants.getImageAsBase64(trainingKitPath);
						String bilingualIDCardImage = MyConstants.getImageAsBase64(bilingualIDCardPath);
						String practicalLearningProvidedImage = MyConstants
								.getImageAsBase64(practicalLearningProvidedPath);
						String usageLabEquipmentImage = MyConstants.getImageAsBase64(usageLabEquipmentPath);
						String tabletsUploadedImage = MyConstants.getImageAsBase64(tabletsUploadedPath);
						String ipEnabledCameraFootageAssessmentsImage = MyConstants
								.getImageAsBase64(ipEnabledCameraFootageAssessmentsPath);

						map.put("inspectionId", obj[1]);
						map.put("batchId", obj[2]);
						map.put("candidateId", obj[3]);
						map.put("domainCurriculumQid", obj[4]);
						map.put("domainCurriculum", obj[5]);
						map.put("domainCurriculumRemark", obj[6]);
						map.put("bilingualTlmItSkillsQid", obj[8]);
						map.put("bilingualTlmItSkills", obj[9]);
						map.put("bilingualTlmItSkillsRemark", obj[10]);
						map.put("bilingualTlmSoftSkillsQid", obj[12]);
						map.put("bilingualTlmSoftSkills", obj[13]);
						map.put("bilingualTlmSoftSkillsRemark", obj[14]);
						map.put("bilingualTlmEnglishSkillsQid", obj[16]);
						map.put("bilingualTlmEnglishSkills", obj[17]);
						map.put("bilingualTlmEnglishSkillsRemark", obj[18]);
						map.put("trainingKitQid", obj[20]);
						map.put("trainingKit", obj[21]);
						map.put("trainingKitRemark", obj[22]);
						map.put("bilingualIDCardQid", obj[24]);
						map.put("bilingualIDCard", obj[25]);
						map.put("bilingualIDCardRemark", obj[26]);
						map.put("practicalLearningProvidedQid", obj[28]);
						map.put("practicalLearningProvided", obj[29]);
						map.put("practicalLearningProvidedRemark", obj[30]);
						map.put("usageLabEquipmentQid", obj[32]);
						map.put("usageLabEquipment", obj[33]);
						map.put("usageLabEquipmentRemark", obj[34]);
						map.put("tabletsUploadedQid", obj[36]);
						map.put("tabletsUploaded", obj[37]);
						map.put("tabletsUploadedRemark", obj[38]);
						map.put("ipEnabledCameraFootageAssessmentsQid", obj[40]);
						map.put("ipEnabledCameraFootageAssessments", obj[41]);
						map.put("ipEnabledCameraFootageAssessmentsRemark", obj[42]);
						map.put("domainCurriculumImage", domainCurriculumImage);
						map.put("bilingualTlmItSkillsImage", bilingualTlmItSkillsImage);
						map.put("bilingualTlmSoftSkillsImage", bilingualTlmSoftSkillsImage);
						map.put("bilingualTlmEnglishSkillsImage", bilingualTlmEnglishSkillsImage);
						map.put("trainingKitImage", trainingKitImage);
						map.put("bilingualIDCardImage", bilingualIDCardImage);
						map.put("practicalLearningProvidedImage", practicalLearningProvidedImage);
						map.put("usageLabEquipmentImage", usageLabEquipmentImage);
						map.put("tabletsUploadedImage", tabletsUploadedImage);
						map.put("ipEnabledCameraFootageAssessmentsImage", ipEnabledCameraFootageAssessmentsImage);

						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> insertEntitlementsDistributionInspection(
			EntitlementsDistributionInspectionRequest req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				CandidateEntitlementsDistributionInspection instance = entitleRepo
						.getInstanceById(req.getInspectionId(), req.getBatchId(), req.getCandidateId());
				if (instance == null) {
					CandidateEntitlementsDistributionInspection obj = new CandidateEntitlementsDistributionInspection();
					obj.setInspectionId(req.getInspectionId());
					obj.setBatchId(req.getBatchId());
					obj.setCandidateId(req.getCandidateId());

					obj.setTrainingFreeQid(req.getTrainingFreeQid());
					obj.setTrainingFree(req.getTrainingFree());
					obj.setTrainingFreeRemark(req.getTrainingFreeRemark());
					obj.setTrainingFreePiaRemark(req.getTrainingFreePiaRemark());

					obj.setBankAccountOpenedQid(req.getBankAccountOpenedQid());
					obj.setBankAccountOpened(req.getBankAccountOpened());
					obj.setBankAccountOpenedRemark(req.getBankAccountOpenedRemark());
					obj.setBankAccountOpenedPiaRemark(req.getBankAccountOpenedPiaRemark());

					obj.setEntitlementsPaidQid(req.getEntitlementsPaidQid());
					obj.setEntitlementsPaid(req.getEntitlementsPaid());
					obj.setEntitlementsPaidRemark(req.getEntitlementsPaidRemark());
					obj.setEntitlementsPaidPiaRemark(req.getEntitlementsPaidPiaRemark());

					obj.setReceivedFreeTrainingMaterialQid(req.getReceivedFreeTrainingMaterialQid());
					obj.setReceivedFreeTrainingMaterial(req.getReceivedFreeTrainingMaterial());
					obj.setReceivedFreeTrainingMaterialRemark(req.getReceivedFreeTrainingMaterialRemark());
					obj.setReceivedFreeTrainingMaterialPiaRemark(req.getReceivedFreeTrainingMaterialPiaRemark());

					obj.setUniformProvidedinFirstMonthQid(req.getUniformProvidedinFirstMonthQid());
					obj.setUniformProvidedinFirstMonth(req.getUniformProvidedinFirstMonth());
					obj.setUniformProvidedinFirstMonthRemark(req.getUniformProvidedinFirstMonthRemark());
					obj.setUniformProvidedinFirstMonthPiaRemark(req.getUniformProvidedinFirstMonthPiaRemark());

					obj.setPadsMasksProvidedQid(req.getPadsMasksProvidedQid());
					obj.setPadsMasksProvided(req.getPadsMasksProvided());
					obj.setPadsMasksProvidedRemark(req.getPadsMasksProvidedRemark());
					obj.setPadsMasksProvidedPiaRemark(req.getPadsMasksProvidedPiaRemark());

					obj.setMedicineProvidedQid(req.getMedicineProvidedQid());
					obj.setMedicineProvided(req.getMedicineProvided());
					obj.setMedicineProvidedRemark(req.getMedicineProvidedRemark());
					obj.setMedicineProvidedPiaRemark(req.getMedicineProvidedPiaRemark());

					obj.setInsuranceBenefitsProvidedQid(req.getInsuranceBenefitsProvidedQid());
					obj.setInsuranceBenefitsProvided(req.getInsuranceBenefitsProvided());
					obj.setInsuranceBenefitsProvidedRemark(req.getInsuranceBenefitsProvidedRemark());
					obj.setInsuranceBenefitsProvidedPiaRemark(req.getInsuranceBenefitsProvidedPiaRemark());

					obj.setToFroEntitlementPaidQid(req.getToFroEntitlementPaidQid());
					obj.setToFroEntitlementPaid(req.getToFroEntitlementPaid());
					obj.setToFroEntitlementPaidRemark(req.getToFroEntitlementPaidRemark());
					obj.setToFroEntitlementPaidPiaRemark(req.getToFroEntitlementPaidPiaRemark());
					obj.setOrgId(auth.getOrgId());
					obj.setHrId(Integer.parseInt(auth.getHrId()));
					obj.setEntityCode(auth.getEntityCode());
					obj.setLevelCd(auth.getLevelCd());

					obj.setStatus(1);
					obj.setCreatedBy(auth.getLoginId());
					obj.setCreatedOn(currentTimestamp);
					entitleRepo.save(obj);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					instance.setTrainingFreeQid(req.getTrainingFreeQid());
					instance.setTrainingFree(req.getTrainingFree());
					instance.setTrainingFreeRemark(req.getTrainingFreeRemark());
					instance.setTrainingFreePiaRemark(req.getTrainingFreePiaRemark());

					instance.setBankAccountOpenedQid(req.getBankAccountOpenedQid());
					instance.setBankAccountOpened(req.getBankAccountOpened());
					instance.setBankAccountOpenedRemark(req.getBankAccountOpenedRemark());
					instance.setBankAccountOpenedPiaRemark(req.getBankAccountOpenedPiaRemark());

					instance.setEntitlementsPaidQid(req.getEntitlementsPaidQid());
					instance.setEntitlementsPaid(req.getEntitlementsPaid());
					instance.setEntitlementsPaidRemark(req.getEntitlementsPaidRemark());
					instance.setEntitlementsPaidPiaRemark(req.getEntitlementsPaidPiaRemark());

					instance.setReceivedFreeTrainingMaterialQid(req.getReceivedFreeTrainingMaterialQid());
					instance.setReceivedFreeTrainingMaterial(req.getReceivedFreeTrainingMaterial());
					instance.setReceivedFreeTrainingMaterialRemark(req.getReceivedFreeTrainingMaterialRemark());
					instance.setReceivedFreeTrainingMaterialPiaRemark(req.getReceivedFreeTrainingMaterialPiaRemark());

					instance.setUniformProvidedinFirstMonthQid(req.getUniformProvidedinFirstMonthQid());
					instance.setUniformProvidedinFirstMonth(req.getUniformProvidedinFirstMonth());
					instance.setUniformProvidedinFirstMonthRemark(req.getUniformProvidedinFirstMonthRemark());
					instance.setUniformProvidedinFirstMonthPiaRemark(req.getUniformProvidedinFirstMonthPiaRemark());

					instance.setPadsMasksProvidedQid(req.getPadsMasksProvidedQid());
					instance.setPadsMasksProvided(req.getPadsMasksProvided());
					instance.setPadsMasksProvidedRemark(req.getPadsMasksProvidedRemark());
					instance.setPadsMasksProvidedPiaRemark(req.getPadsMasksProvidedPiaRemark());

					instance.setMedicineProvidedQid(req.getMedicineProvidedQid());
					instance.setMedicineProvided(req.getMedicineProvided());
					instance.setMedicineProvidedRemark(req.getMedicineProvidedRemark());
					instance.setMedicineProvidedPiaRemark(req.getMedicineProvidedPiaRemark());

					instance.setInsuranceBenefitsProvidedQid(req.getInsuranceBenefitsProvidedQid());
					instance.setInsuranceBenefitsProvided(req.getInsuranceBenefitsProvided());
					instance.setInsuranceBenefitsProvidedRemark(req.getInsuranceBenefitsProvidedRemark());
					instance.setInsuranceBenefitsProvidedPiaRemark(req.getInsuranceBenefitsProvidedPiaRemark());

					instance.setToFroEntitlementPaidQid(req.getToFroEntitlementPaidQid());
					instance.setToFroEntitlementPaid(req.getToFroEntitlementPaid());
					instance.setToFroEntitlementPaidRemark(req.getToFroEntitlementPaidRemark());
					instance.setToFroEntitlementPaidPiaRemark(req.getToFroEntitlementPaidPiaRemark());

					instance.setUpdatedBy(auth.getLoginId());
					instance.setUpdatedOn(currentTimestamp);
					entitleRepo.save(instance);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getEntitlementsDistributionInspectionDetails(Request req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		List<Object[]> list = null;

		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = entitleRepo.getEntitlementsDistributionInspectionDetailsList(req.getInspectionId(),
						req.getBatchId(), req.getCandidateId(), auth.getOrgId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();
						map.put("inspectionId", obj[0]);
						map.put("batchId", obj[1]);
						map.put("candidateId", obj[2]);
						map.put("trainingFreeQid", obj[3]);
						map.put("trainingFree", obj[4]);
						map.put("trainingFreeRemark", obj[5]);
						map.put("bankAccountOpenedQid", obj[6]);
						map.put("bankAccountOpened", obj[7]);
						map.put("bankAccountOpenedRemark", obj[8]);
						map.put("entitlementsPaidQid", obj[9]);
						map.put("entitlementsPaid", obj[10]);
						map.put("entitlementsPaidRemark", obj[11]);
						map.put("receivedFreeTrainingMaterialQid", obj[12]);
						map.put("receivedFreeTrainingMaterial", obj[13]);
						map.put("receivedFreeTrainingMaterialRemark", obj[14]);
						map.put("uniformProvidedinFirstMonthQid", obj[15]);
						map.put("uniformProvidedinFirstMonth", obj[16]);
						map.put("uniformProvidedinFirstMonthRemark", obj[17]);
						map.put("padsMasksProvidedQid", obj[18]);
						map.put("padsMasksProvided", obj[19]);
						map.put("padsMasksProvidedRemark", obj[20]);
						map.put("medicineProvidedQid", obj[21]);
						map.put("medicineProvided", obj[22]);
						map.put("medicineProvidedRemark", obj[23]);
						map.put("insuranceBenefitsProvidedQid", obj[24]);
						map.put("insuranceBenefitsProvided", obj[25]);
						map.put("insuranceBenefitsProvidedRemark", obj[26]);
						map.put("toFroEntitlementPaidQid", obj[27]);
						map.put("toFroEntitlementPaid", obj[28]);
						map.put("toFroEntitlementPaidRemark", obj[29]);
						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> saveResidentialFacilityVerificationDetails(
			ResidentialFacilityVerificationBean req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				ResidentialFacilityVerification instance = rfvRepo.getInstanceById(req.getInspectionId(),
						req.getBatchId(), req.getCandidateId());
				if (instance == null) {
					ResidentialFacilityVerification obj = new ResidentialFacilityVerification();
					obj.setInspectionId(req.getInspectionId());
					obj.setBatchId(req.getBatchId());
					obj.setCandidateId(req.getCandidateId());

					obj.setSeparateHostelsQid(req.getSeparateHostelsQid());
					obj.setSeparateHostels(req.getSeparateHostels());
					obj.setSeparateHostelsRemark(req.getSeparateHostelsRemark());
					obj.setSeparateHostelsPiaRemark(req.getSeparateHostelsPiaRemark());

					obj.setHostelNameBoardAvailableQid(req.getHostelNameBoardAvailableQid());
					obj.setHostelNameBoardAvailable(req.getHostelNameBoardAvailable());
					obj.setHostelNameBoardAvailableRemark(req.getHostelNameBoardAvailableRemark());
					obj.setHostelNameBoardAvailablePiaRemark(req.getHostelNameBoardAvailablePiaRemark());

					obj.setContactDetailsBoardQid(req.getContactDetailsBoardQid());
					obj.setContactDetailsBoard(req.getContactDetailsBoard());
					obj.setContactDetailsBoardRemark(req.getContactDetailsBoardRemark());
					obj.setContactDetailsBoardPiaRemark(req.getContactDetailsBoardPiaRemark());

					obj.setEntitlementResponsibilitiesBoardQid(req.getEntitlementResponsibilitiesBoardQid());
					obj.setEntitlementResponsibilitiesBoard(req.getEntitlementResponsibilitiesBoard());
					obj.setEntitlementResponsibilitiesBoardRemark(req.getEntitlementResponsibilitiesBoardRemark());
					obj.setEntitlementResponsibilitiesBoardPiaRemark(
							req.getEntitlementResponsibilitiesBoardPiaRemark());

					obj.setBasicInformationBoardQid(req.getBasicInformationBoardQid());
					obj.setBasicInformationBoard(req.getBasicInformationBoard());
					obj.setBasicInformationBoardRemark(req.getBasicInformationBoardRemark());
					obj.setBasicInformationBoardPiaRemark(req.getBasicInformationBoardPiaRemark());

					obj.setBiometricAttendanceQid(req.getBiometricAttendanceQid());
					obj.setBiometricAttendance(req.getBiometricAttendance());
					obj.setBiometricAttendanceRemark(req.getBiometricAttendanceRemark());
					obj.setBiometricAttendancePiaRemark(req.getBiometricAttendancePiaRemark());

					obj.setPickupDropFacilityQid(req.getPickupDropFacilityQid());
					obj.setPickupDropFacility(req.getPickupDropFacility());
					obj.setPickupDropFacilityRemark(req.getPickupDropFacilityRemark());
					obj.setPickupDropFacilityPiaRemark(req.getPickupDropFacilityPiaRemark());

					obj.setGrievanceRegisterQid(req.getGrievanceRegisterQid());
					obj.setGrievanceRegister(req.getGrievanceRegister());
					obj.setGrievanceRegisterRemark(req.getGrievanceRegisterRemark());
					obj.setGrievanceRegisterPiaRemark(req.getGrievanceRegisterPiaRemark());

					obj.setIndividualBedQid(req.getIndividualBedQid());
					obj.setIndividualBed(req.getIndividualBed());
					obj.setIndividualBedRemark(req.getIndividualBedRemark());
					obj.setIndividualBedPiaRemark(req.getIndividualBedPiaRemark());

					obj.setKitchenDiningHygienicQid(req.getKitchenDiningHygienicQid());
					obj.setKitchenDiningHygienic(req.getKitchenDiningHygienic());
					obj.setKitchenDiningHygienicRemark(req.getKitchenDiningHygienicRemark());
					obj.setKitchenDiningHygienicPiaRemark(req.getKitchenDiningHygienicPiaRemark());

					obj.setDiningRecreationSpaceQid(req.getDiningRecreationSpaceQid());
					obj.setDiningRecreationSpace(req.getDiningRecreationSpace());
					obj.setDiningRecreationSpaceRemark(req.getDiningRecreationSpaceRemark());
					obj.setDiningRecreationSpacePiaRemark(req.getDiningRecreationSpacePiaRemark());

					obj.setNumberOfWashbasinsQid(req.getNumberOfWashbasinsQid());
					obj.setNumberOfWashbasins(req.getNumberOfWashbasins());
					obj.setNumberOfWashbasinsRemark(req.getNumberOfWashbasinsRemark());
					obj.setNumberOfWashbasinsPiaRemark(req.getNumberOfWashbasinsPiaRemark());

					obj.setToiletSignageQid(req.getToiletSignageQid());
					obj.setToiletSignage(req.getToiletSignage());
					obj.setToiletSignageRemark(req.getToiletSignageRemark());
					obj.setToiletSignagePiaRemark(req.getToiletSignagePiaRemark());

					obj.setFoodQualityHygieneQid(req.getFoodQualityHygieneQid());
					obj.setFoodQualityHygiene(req.getFoodQualityHygiene());
					obj.setFoodQualityHygieneRemark(req.getFoodQualityHygieneRemark());
					obj.setFoodQualityHygienePiaRemark(req.getFoodQualityHygienePiaRemark());

					obj.setFoodCommitteeFormedQid(req.getFoodCommitteeFormedQid());
					obj.setFoodCommitteeFormed(req.getFoodCommitteeFormed());
					obj.setFoodCommitteeFormedRemark(req.getFoodCommitteeFormedRemark());
					obj.setFoodCommitteeFormedPiaRemark(req.getFoodCommitteeFormedPiaRemark());

					obj.setFoodAsPerMenuQid(req.getFoodAsPerMenuQid());
					obj.setFoodAsPerMenu(req.getFoodAsPerMenu());
					obj.setFoodAsPerMenuRemark(req.getFoodAsPerMenuRemark());
					obj.setFoodAsPerMenuPiaRemark(req.getFoodAsPerMenuPiaRemark());

					obj.setDrinkingWaterAvailableQid(req.getDrinkingWaterAvailableQid());
					obj.setDrinkingWaterAvailable(req.getDrinkingWaterAvailable());
					obj.setDrinkingWaterAvailableRemark(req.getDrinkingWaterAvailableRemark());
					obj.setDrinkingWaterAvailablePiaRemark(req.getDrinkingWaterAvailablePiaRemark());

					obj.setToiletHygieneMaintainedQid(req.getToiletHygieneMaintainedQid());
					obj.setToiletHygieneMaintained(req.getToiletHygieneMaintained());
					obj.setToiletHygieneMaintainedRemark(req.getToiletHygieneMaintainedRemark());
					obj.setToiletHygieneMaintainedPiaRemark(req.getToiletHygieneMaintainedPiaRemark());

					obj.setOverheadTankCleanedQid(req.getOverheadTankCleanedQid());
					obj.setOverheadTankCleaned(req.getOverheadTankCleaned());
					obj.setOverheadTankCleanedRemark(req.getOverheadTankCleanedRemark());
					obj.setOverheadTankCleanedPiaRemark(req.getOverheadTankCleanedPiaRemark());

					obj.setQuarterlyHealthCheckupQid(req.getQuarterlyHealthCheckupQid());
					obj.setQuarterlyHealthCheckup(req.getQuarterlyHealthCheckup());
					obj.setQuarterlyHealthCheckupRemark(req.getQuarterlyHealthCheckupRemark());
					obj.setQuarterlyHealthCheckupPiaRemark(req.getQuarterlyHealthCheckupPiaRemark());

					obj.setFirstAidKitQid(req.getFirstAidKitQid());
					obj.setFirstAidKit(req.getFirstAidKit());
					obj.setFirstAidKitRemark(req.getFirstAidKitRemark());
					obj.setFirstAidKitPiaRemark(req.getFirstAidKitPiaRemark());

					obj.setDoctorOnCallQid(req.getDoctorOnCallQid());
					obj.setDoctorOnCall(req.getDoctorOnCall());
					obj.setDoctorOnCallRemark(req.getDoctorOnCallRemark());
					obj.setDoctorOnCallPiaRemark(req.getDoctorOnCallPiaRemark());

					obj.setSecurityWardenPresentQid(req.getSecurityWardenPresentQid());
					obj.setSecurityWardenPresent(req.getSecurityWardenPresent());
					obj.setSecurityWardenPresentRemark(req.getSecurityWardenPresentRemark());
					obj.setSecurityWardenPresentPiaRemark(req.getSecurityWardenPresentPiaRemark());

					obj.setGensetPowerCutQid(req.getGensetPowerCutQid());
					obj.setGensetPowerCut(req.getGensetPowerCut());
					obj.setGensetPowerCutRemark(req.getGensetPowerCutRemark());
					obj.setGensetPowerCutPiaRemark(req.getGensetPowerCutPiaRemark());

					obj.setTvCableAvailableQid(req.getTvCableAvailableQid());
					obj.setTvCableAvailable(req.getTvCableAvailable());
					obj.setTvCableAvailableRemark(req.getTvCableAvailableRemark());
					obj.setTvCableAvailablePiaRemark(req.getTvCableAvailablePiaRemark());

					obj.setIndoorGamesEquipmentQid(req.getIndoorGamesEquipmentQid());
					obj.setIndoorGamesEquipment(req.getIndoorGamesEquipment());
					obj.setIndoorGamesEquipmentRemark(req.getIndoorGamesEquipmentRemark());
					obj.setIndoorGamesEquipmentPiaRemark(req.getIndoorGamesEquipmentPiaRemark());

					obj.setWardenPoliceVerificationQid(req.getWardenPoliceVerificationQid());
					obj.setWardenPoliceVerification(req.getWardenPoliceVerification());
					obj.setWardenPoliceVerificationRemark(req.getWardenPoliceVerificationRemark());
					obj.setWardenPoliceVerificationPiaRemark(req.getWardenPoliceVerificationPiaRemark());

					obj.setGrievanceRegisterAccessibleQid(req.getGrievanceRegisterAccessibleQid());
					obj.setGrievanceRegisterAccessible(req.getGrievanceRegisterAccessible());
					obj.setGrievanceRegisterAccessibleRemark(req.getGrievanceRegisterAccessibleRemark());
					obj.setGrievanceRegisterAccessiblePiaRemark(req.getGrievanceRegisterAccessiblePiaRemark());

					obj.setGrievancesAddressedProperlyQid(req.getGrievancesAddressedProperlyQid());
					obj.setGrievancesAddressedProperly(req.getGrievancesAddressedProperly());
					obj.setGrievancesAddressedProperlyRemark(req.getGrievancesAddressedProperlyRemark());
					obj.setGrievancesAddressedProperlyPiaRemark(req.getGrievancesAddressedProperlyPiaRemark());

					obj.setHostelHygienicConditionsQid(req.getHostelHygienicConditionsQid());
					obj.setHostelHygienicConditions(req.getHostelHygienicConditions());
					obj.setHostelHygienicConditionsRemark(req.getHostelHygienicConditionsRemark());
					obj.setHostelHygienicConditionsPiaRemark(req.getHostelHygienicConditionsPiaRemark());
					obj.setOrgId(auth.getOrgId());
					obj.setHrId(Integer.parseInt(auth.getHrId()));
					obj.setEntityCode(auth.getEntityCode());
					obj.setLevelCd(auth.getLevelCd());

					obj.setStatus(1);
					obj.setCreatedBy(auth.getLoginId());
					obj.setCreatedOn(currentTimestamp);
					rfvRepo.save(obj);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;

				} else {

					instance.setSeparateHostelsQid(req.getSeparateHostelsQid());
					instance.setSeparateHostels(req.getSeparateHostels());
					instance.setSeparateHostelsRemark(req.getSeparateHostelsRemark());
					instance.setSeparateHostelsPiaRemark(req.getSeparateHostelsPiaRemark());

					instance.setHostelNameBoardAvailableQid(req.getHostelNameBoardAvailableQid());
					instance.setHostelNameBoardAvailable(req.getHostelNameBoardAvailable());
					instance.setHostelNameBoardAvailableRemark(req.getHostelNameBoardAvailableRemark());
					instance.setHostelNameBoardAvailablePiaRemark(req.getHostelNameBoardAvailablePiaRemark());

					instance.setContactDetailsBoardQid(req.getContactDetailsBoardQid());
					instance.setContactDetailsBoard(req.getContactDetailsBoard());
					instance.setContactDetailsBoardRemark(req.getContactDetailsBoardRemark());
					instance.setContactDetailsBoardPiaRemark(req.getContactDetailsBoardPiaRemark());

					instance.setEntitlementResponsibilitiesBoardQid(req.getEntitlementResponsibilitiesBoardQid());
					instance.setEntitlementResponsibilitiesBoard(req.getEntitlementResponsibilitiesBoard());
					instance.setEntitlementResponsibilitiesBoardRemark(req.getEntitlementResponsibilitiesBoardRemark());
					instance.setEntitlementResponsibilitiesBoardPiaRemark(
							req.getEntitlementResponsibilitiesBoardPiaRemark());

					instance.setBasicInformationBoardQid(req.getBasicInformationBoardQid());
					instance.setBasicInformationBoard(req.getBasicInformationBoard());
					instance.setBasicInformationBoardRemark(req.getBasicInformationBoardRemark());
					instance.setBasicInformationBoardPiaRemark(req.getBasicInformationBoardPiaRemark());

					instance.setBiometricAttendanceQid(req.getBiometricAttendanceQid());
					instance.setBiometricAttendance(req.getBiometricAttendance());
					instance.setBiometricAttendanceRemark(req.getBiometricAttendanceRemark());
					instance.setBiometricAttendancePiaRemark(req.getBiometricAttendancePiaRemark());

					instance.setPickupDropFacilityQid(req.getPickupDropFacilityQid());
					instance.setPickupDropFacility(req.getPickupDropFacility());
					instance.setPickupDropFacilityRemark(req.getPickupDropFacilityRemark());
					instance.setPickupDropFacilityPiaRemark(req.getPickupDropFacilityPiaRemark());

					instance.setGrievanceRegisterQid(req.getGrievanceRegisterQid());
					instance.setGrievanceRegister(req.getGrievanceRegister());
					instance.setGrievanceRegisterRemark(req.getGrievanceRegisterRemark());
					instance.setGrievanceRegisterPiaRemark(req.getGrievanceRegisterPiaRemark());

					instance.setIndividualBedQid(req.getIndividualBedQid());
					instance.setIndividualBed(req.getIndividualBed());
					instance.setIndividualBedRemark(req.getIndividualBedRemark());
					instance.setIndividualBedPiaRemark(req.getIndividualBedPiaRemark());

					instance.setKitchenDiningHygienicQid(req.getKitchenDiningHygienicQid());
					instance.setKitchenDiningHygienic(req.getKitchenDiningHygienic());
					instance.setKitchenDiningHygienicRemark(req.getKitchenDiningHygienicRemark());
					instance.setKitchenDiningHygienicPiaRemark(req.getKitchenDiningHygienicPiaRemark());

					instance.setDiningRecreationSpaceQid(req.getDiningRecreationSpaceQid());
					instance.setDiningRecreationSpace(req.getDiningRecreationSpace());
					instance.setDiningRecreationSpaceRemark(req.getDiningRecreationSpaceRemark());
					instance.setDiningRecreationSpacePiaRemark(req.getDiningRecreationSpacePiaRemark());

					instance.setNumberOfWashbasinsQid(req.getNumberOfWashbasinsQid());
					instance.setNumberOfWashbasins(req.getNumberOfWashbasins());
					instance.setNumberOfWashbasinsRemark(req.getNumberOfWashbasinsRemark());
					instance.setNumberOfWashbasinsPiaRemark(req.getNumberOfWashbasinsPiaRemark());

					instance.setToiletSignageQid(req.getToiletSignageQid());
					instance.setToiletSignage(req.getToiletSignage());
					instance.setToiletSignageRemark(req.getToiletSignageRemark());
					instance.setToiletSignagePiaRemark(req.getToiletSignagePiaRemark());

					instance.setFoodQualityHygieneQid(req.getFoodQualityHygieneQid());
					instance.setFoodQualityHygiene(req.getFoodQualityHygiene());
					instance.setFoodQualityHygieneRemark(req.getFoodQualityHygieneRemark());
					instance.setFoodQualityHygienePiaRemark(req.getFoodQualityHygienePiaRemark());

					instance.setFoodCommitteeFormedQid(req.getFoodCommitteeFormedQid());
					instance.setFoodCommitteeFormed(req.getFoodCommitteeFormed());
					instance.setFoodCommitteeFormedRemark(req.getFoodCommitteeFormedRemark());
					instance.setFoodCommitteeFormedPiaRemark(req.getFoodCommitteeFormedPiaRemark());

					instance.setFoodAsPerMenuQid(req.getFoodAsPerMenuQid());
					instance.setFoodAsPerMenu(req.getFoodAsPerMenu());
					instance.setFoodAsPerMenuRemark(req.getFoodAsPerMenuRemark());
					instance.setFoodAsPerMenuPiaRemark(req.getFoodAsPerMenuPiaRemark());

					instance.setDrinkingWaterAvailableQid(req.getDrinkingWaterAvailableQid());
					instance.setDrinkingWaterAvailable(req.getDrinkingWaterAvailable());
					instance.setDrinkingWaterAvailableRemark(req.getDrinkingWaterAvailableRemark());
					instance.setDrinkingWaterAvailablePiaRemark(req.getDrinkingWaterAvailablePiaRemark());

					instance.setToiletHygieneMaintainedQid(req.getToiletHygieneMaintainedQid());
					instance.setToiletHygieneMaintained(req.getToiletHygieneMaintained());
					instance.setToiletHygieneMaintainedRemark(req.getToiletHygieneMaintainedRemark());
					instance.setToiletHygieneMaintainedPiaRemark(req.getToiletHygieneMaintainedPiaRemark());

					instance.setOverheadTankCleanedQid(req.getOverheadTankCleanedQid());
					instance.setOverheadTankCleaned(req.getOverheadTankCleaned());
					instance.setOverheadTankCleanedRemark(req.getOverheadTankCleanedRemark());
					instance.setOverheadTankCleanedPiaRemark(req.getOverheadTankCleanedPiaRemark());

					instance.setQuarterlyHealthCheckupQid(req.getQuarterlyHealthCheckupQid());
					instance.setQuarterlyHealthCheckup(req.getQuarterlyHealthCheckup());
					instance.setQuarterlyHealthCheckupRemark(req.getQuarterlyHealthCheckupRemark());
					instance.setQuarterlyHealthCheckupPiaRemark(req.getQuarterlyHealthCheckupPiaRemark());

					instance.setFirstAidKitQid(req.getFirstAidKitQid());
					instance.setFirstAidKit(req.getFirstAidKit());
					instance.setFirstAidKitRemark(req.getFirstAidKitRemark());
					instance.setFirstAidKitPiaRemark(req.getFirstAidKitPiaRemark());

					instance.setDoctorOnCallQid(req.getDoctorOnCallQid());
					instance.setDoctorOnCall(req.getDoctorOnCall());
					instance.setDoctorOnCallRemark(req.getDoctorOnCallRemark());
					instance.setDoctorOnCallPiaRemark(req.getDoctorOnCallPiaRemark());

					instance.setSecurityWardenPresentQid(req.getSecurityWardenPresentQid());
					instance.setSecurityWardenPresent(req.getSecurityWardenPresent());
					instance.setSecurityWardenPresentRemark(req.getSecurityWardenPresentRemark());
					instance.setSecurityWardenPresentPiaRemark(req.getSecurityWardenPresentPiaRemark());

					instance.setGensetPowerCutQid(req.getGensetPowerCutQid());
					instance.setGensetPowerCut(req.getGensetPowerCut());
					instance.setGensetPowerCutRemark(req.getGensetPowerCutRemark());
					instance.setGensetPowerCutPiaRemark(req.getGensetPowerCutPiaRemark());

					instance.setTvCableAvailableQid(req.getTvCableAvailableQid());
					instance.setTvCableAvailable(req.getTvCableAvailable());
					instance.setTvCableAvailableRemark(req.getTvCableAvailableRemark());
					instance.setTvCableAvailablePiaRemark(req.getTvCableAvailablePiaRemark());

					instance.setIndoorGamesEquipmentQid(req.getIndoorGamesEquipmentQid());
					instance.setIndoorGamesEquipment(req.getIndoorGamesEquipment());
					instance.setIndoorGamesEquipmentRemark(req.getIndoorGamesEquipmentRemark());
					instance.setIndoorGamesEquipmentPiaRemark(req.getIndoorGamesEquipmentPiaRemark());

					instance.setWardenPoliceVerificationQid(req.getWardenPoliceVerificationQid());
					instance.setWardenPoliceVerification(req.getWardenPoliceVerification());
					instance.setWardenPoliceVerificationRemark(req.getWardenPoliceVerificationRemark());
					instance.setWardenPoliceVerificationPiaRemark(req.getWardenPoliceVerificationPiaRemark());

					instance.setGrievanceRegisterAccessibleQid(req.getGrievanceRegisterAccessibleQid());
					instance.setGrievanceRegisterAccessible(req.getGrievanceRegisterAccessible());
					instance.setGrievanceRegisterAccessibleRemark(req.getGrievanceRegisterAccessibleRemark());
					instance.setGrievanceRegisterAccessiblePiaRemark(req.getGrievanceRegisterAccessiblePiaRemark());

					instance.setGrievancesAddressedProperlyQid(req.getGrievancesAddressedProperlyQid());
					instance.setGrievancesAddressedProperly(req.getGrievancesAddressedProperly());
					instance.setGrievancesAddressedProperlyRemark(req.getGrievancesAddressedProperlyRemark());
					instance.setGrievancesAddressedProperlyPiaRemark(req.getGrievancesAddressedProperlyPiaRemark());

					instance.setHostelHygienicConditionsQid(req.getHostelHygienicConditionsQid());
					instance.setHostelHygienicConditions(req.getHostelHygienicConditions());
					instance.setHostelHygienicConditionsRemark(req.getHostelHygienicConditionsRemark());
					instance.setHostelHygienicConditionsPiaRemark(req.getHostelHygienicConditionsPiaRemark());

					instance.setUpdatedBy(auth.getLoginId());
					instance.setUpdatedOn(currentTimestamp);
					rfvRepo.save(instance);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getResidentialFacilityVerification(Request req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		List<Object[]> list = null;

		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = rfvRepo.getResidentialFacilityVerificationDetailsList(req.getInspectionId(), req.getBatchId(),
						req.getCandidateId(), auth.getOrgId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();

						map.put("inspectionId", obj[0]);
						map.put("batchId", obj[1]);
						map.put("candidateId", obj[2]);

						map.put("separateHostelsQid", obj[3]);
						map.put("separateHostels", obj[4]);
						map.put("separateHostelsRemark", obj[5]);

						map.put("hostelNameBoardAvailableQid", obj[6]);
						map.put("hostelNameBoardAvailable", obj[7]);
						map.put("hostelNameBoardAvailableRemark", obj[8]);

						map.put("contactDetailsBoardQid", obj[9]);
						map.put("contactDetailsBoard", obj[10]);
						map.put("contactDetailsBoardRemark", obj[11]);

						map.put("entitlementResponsibilitiesBoardQid", obj[12]);
						map.put("entitlementResponsibilitiesBoard", obj[13]);
						map.put("entitlementResponsibilitiesBoardRemark", obj[14]);

						map.put("basicInformationBoardQid", obj[15]);
						map.put("basicInformationBoard", obj[16]);
						map.put("basicInformationBoardRemark", obj[17]);

						map.put("biometricAttendanceQid", obj[18]);
						map.put("biometricAttendance", obj[19]);
						map.put("biometricAttendanceRemark", obj[20]);

						map.put("pickupDropFacilityQid", obj[21]);
						map.put("pickupDropFacility", obj[22]);
						map.put("pickupDropFacilityRemark", obj[23]);

						map.put("grievanceRegisterQid", obj[24]);
						map.put("grievanceRegister", obj[25]);
						map.put("grievanceRegisterRemark", obj[26]);

						map.put("individualBedQid", obj[27]);
						map.put("individualBed", obj[28]);
						map.put("individualBedRemark", obj[29]);

						map.put("kitchenDiningHygienicQid", obj[30]);
						map.put("kitchenDiningHygienic", obj[31]);
						map.put("kitchenDiningHygienicRemark", obj[32]);

						map.put("diningRecreationSpaceQid", obj[33]);
						map.put("diningRecreationSpace", obj[34]);
						map.put("diningRecreationSpaceRemark", obj[35]);

						map.put("numberOfWashbasinsQid", obj[36]);
						map.put("numberOfWashbasins", obj[37]);
						map.put("numberOfWashbasinsRemark", obj[38]);

						map.put("toiletSignageQid", obj[39]);
						map.put("toiletSignage", obj[40]);
						map.put("toiletSignageRemark", obj[41]);

						map.put("foodQualityHygieneQid", obj[42]);
						map.put("foodQualityHygiene", obj[43]);
						map.put("foodQualityHygieneRemark", obj[44]);

						map.put("foodCommitteeFormedQid", obj[45]);
						map.put("foodCommitteeFormed", obj[46]);
						map.put("foodCommitteeFormedRemark", obj[47]);

						map.put("foodAsPerMenuQid", obj[48]);
						map.put("foodAsPerMenu", obj[49]);
						map.put("foodAsPerMenuRemark", obj[50]);

						map.put("drinkingWaterAvailableQid", obj[51]);
						map.put("drinkingWaterAvailable", obj[52]);
						map.put("drinkingWaterAvailableRemark", obj[53]);

						map.put("toiletHygieneMaintainedQid", obj[54]);
						map.put("toiletHygieneMaintained", obj[55]);
						map.put("toiletHygieneMaintainedRemark", obj[56]);

						map.put("overheadTankCleanedQid", obj[57]);
						map.put("overheadTankCleaned", obj[58]);
						map.put("overheadTankCleanedRemark", obj[59]);

						map.put("quarterlyHealthCheckupQid", obj[60]);
						map.put("quarterlyHealthCheckup", obj[61]);
						map.put("quarterlyHealthCheckupRemark", obj[62]);

						map.put("firstAidKitQid", obj[63]);
						map.put("firstAidKit", obj[64]);
						map.put("firstAidKitRemark", obj[65]);

						map.put("doctorOnCallQid", obj[66]);
						map.put("doctorOnCall", obj[67]);
						map.put("doctorOnCallRemark", obj[68]);

						map.put("securityWardenPresentQid", obj[69]);
						map.put("securityWardenPresent", obj[70]);
						map.put("securityWardenPresentRemark", obj[71]);

						map.put("gensetPowerCutQid", obj[72]);
						map.put("gensetPowerCut", obj[73]);
						map.put("gensetPowerCutRemark", obj[74]);

						map.put("tvCableAvailableQid", obj[75]);
						map.put("tvCableAvailable", obj[76]);
						map.put("tvCableAvailableRemark", obj[77]);

						map.put("indoorGamesEquipmentQid", obj[78]);
						map.put("indoorGamesEquipment", obj[79]);
						map.put("indoorGamesEquipmentRemark", obj[80]);

						map.put("wardenPoliceVerificationQid", obj[81]);
						map.put("wardenPoliceVerification", obj[82]);
						map.put("wardenPoliceVerificationRemark", obj[83]);

						map.put("grievanceRegisterAccessibleQid", obj[84]);
						map.put("grievanceRegisterAccessible", obj[85]);
						map.put("grievanceRegisterAccessibleRemark", obj[86]);

						map.put("grievancesAddressedProperlyQid", obj[87]);
						map.put("grievancesAddressedProperly", obj[88]);
						map.put("grievancesAddressedProperlyRemark", obj[89]);

						map.put("hostelHygienicConditionsQid", obj[90]);
						map.put("hostelHygienicConditions", obj[91]);
						map.put("hostelHygienicConditionsRemark", obj[92]);

						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getTrainersDetailsForInspection(Request req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		List<Object[]> list = null;

		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = inspectRepo.getTrainersDetailsForInspectionList(req.getTrainingCenterId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();

						map.put("trainerCode", obj[0]);
						map.put("trainerName", obj[1]);
						map.put("trainerId", obj[2]);
						map.put("trainerDesignation", obj[3]);
						map.put("contactNumber", obj[4]);
						map.put("trainerWithSubject", obj[5]);

						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> insertTrainerAttendanceInspectionDetails(TrainerAttendanceInspectionBean req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				TrainerAttendanceInspection instance = trainerRepo.getInstanceById(req.getInspectionId(),
						req.getTrainerCode());
				if (instance == null) {
					TrainerAttendanceInspection obj = new TrainerAttendanceInspection();
					obj.setInspectionId(req.getInspectionId());
					obj.setTrainerCode(req.getTrainerCode());

					obj.setTrainerAttendanceMatchQid(req.getTrainerAttendanceMatchQid());
					obj.setTrainerAttendanceMatch(req.getTrainerAttendanceMatch());
					obj.setTrainerAttendanceMatchRemark(req.getTrainerAttendanceMatchRemark());
					obj.setTrainerAttendanceMatchPiaRemark(req.getTrainerAttendanceMatchPiaRemark());

					obj.setTrainerCounsellingArrangedQid(req.getTrainerCounsellingArrangedQid());
					obj.setTrainerCounsellingArranged(req.getTrainerCounsellingArranged());
					obj.setTrainerCounsellingArrangedRemark(req.getTrainerCounsellingArrangedRemark());
					obj.setTrainerCounsellingArrangedPiaRemark(req.getTrainerCounsellingArrangedPiaRemark());

					obj.setTrainerEntryExitAclpQid(req.getTrainerEntryExitAclpQid());
					obj.setTrainerEntryExitAclp(req.getTrainerEntryExitAclp());
					obj.setTrainerEntryExitAclpRemark(req.getTrainerEntryExitAclpRemark());
					obj.setTrainerEntryExitAclpPiaRemark(req.getTrainerEntryExitAclpPiaRemark());
					
					obj.setReplacementArrangementQid(req.getReplacementArrangementQid());
					obj.setReplacementArrangement(req.getReplacementArrangement());
					obj.setReplacementArrangementRemark(req.getReplacementArrangementRemark());
					obj.setReplacementArrangementPiaRemark(req.getReplacementArrangementPiaRemark());
					
					obj.setOrgId(auth.getOrgId());
					obj.setHrId(Integer.parseInt(auth.getHrId()));
					obj.setEntityCode(auth.getEntityCode());
					obj.setLevelCd(auth.getLevelCd());

					obj.setStatus(1);
					obj.setCreatedBy(auth.getLoginId());
					obj.setCreatedOn(currentTimestamp);
					trainerRepo.save(obj);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;

				} else {

					instance.setTrainerAttendanceMatchQid(req.getTrainerAttendanceMatchQid());
					instance.setTrainerAttendanceMatch(req.getTrainerAttendanceMatch());
					instance.setTrainerAttendanceMatchRemark(req.getTrainerAttendanceMatchRemark());
					instance.setTrainerAttendanceMatchPiaRemark(req.getTrainerAttendanceMatchPiaRemark());

					instance.setTrainerCounsellingArrangedQid(req.getTrainerCounsellingArrangedQid());
					instance.setTrainerCounsellingArranged(req.getTrainerCounsellingArranged());
					instance.setTrainerCounsellingArrangedRemark(req.getTrainerCounsellingArrangedRemark());
					instance.setTrainerCounsellingArrangedPiaRemark(req.getTrainerCounsellingArrangedPiaRemark());

					instance.setTrainerEntryExitAclpQid(req.getTrainerEntryExitAclpQid());
					instance.setTrainerEntryExitAclp(req.getTrainerEntryExitAclp());
					instance.setTrainerEntryExitAclpRemark(req.getTrainerEntryExitAclpRemark());
					instance.setTrainerEntryExitAclpPiaRemark(req.getTrainerEntryExitAclpPiaRemark());
					
					instance.setReplacementArrangementQid(req.getReplacementArrangementQid());
					instance.setReplacementArrangement(req.getReplacementArrangement());
					instance.setReplacementArrangementRemark(req.getReplacementArrangementRemark());
					instance.setReplacementArrangementPiaRemark(req.getReplacementArrangementPiaRemark());

					instance.setUpdatedBy(auth.getLoginId());
					instance.setUpdatedOn(currentTimestamp);
					trainerRepo.save(instance);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getTrainerAttendanceInspectionDetails(Request req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		List<Object[]> list = null;

		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = trainerRepo.getTrainerAttendanceInspectionDetailsList(req.getInspectionId(),
						req.getTrainerCode(), auth.getOrgId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();

						map.put("inspectionId", obj[0]);
						map.put("trainerCode;", obj[1]);
						map.put("trainerAttendanceMatchQid", obj[2]);
						map.put("trainerAttendanceMatch", obj[3]);
						map.put("trainerAttendanceMatchRemark", obj[4]);
						map.put("trainerCounsellingArrangedQid", obj[5]);
						map.put("trainerCounsellingArranged", obj[6]);
						map.put("trainerCounsellingArrangedRemark", obj[7]);
						map.put("trainerEntryExitAclpQid", obj[8]);
						map.put("trainerEntryExitAclp", obj[9]);
						map.put("trainerEntryExitAclpRemark", obj[10]);
						map.put("replacementArrangementQid", obj[11]);
						map.put("replacementArrangement", obj[12]);
						map.put("replacementArrangementRemark", obj[13]);

						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> insertTrainerClassObservationInspectionDetails(
			TrainerClassObservationInspectionBean req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				TrainerClassObservationInspection obj = classRepo.getInstanceById(req.getInspectionId(),
						req.getTrainerCode());
				if (obj == null) {
					obj = new TrainerClassObservationInspection();
					obj.setInspectionId(req.getInspectionId());
					obj.setTrainerCode(req.getTrainerCode());
					;

					obj.setTrainerFacingClassQid(req.getTrainerFacingClassQid());
					obj.setTrainerFacingClass(req.getTrainerFacingClass());
					obj.setTrainerFacingClassRemark(req.getTrainerFacingClassRemark());
					obj.setTrainerFacingClassPiaRemark(req.getTrainerFacingClassPiaRemark());

					obj.setTrainerAddressingCandidatesQid(req.getTrainerAddressingCandidatesQid());
					obj.setTrainerAddressingCandidates(req.getTrainerAddressingCandidates());
					obj.setTrainerAddressingCandidatesRemark(req.getTrainerAddressingCandidatesRemark());
					obj.setTrainerAddressingCandidatesPiaRemark(req.getTrainerAddressingCandidatesPiaRemark());

					obj.setSessionAsPerLessonPlanQid(req.getSessionAsPerLessonPlanQid());
					obj.setSessionAsPerLessonPlan(req.getSessionAsPerLessonPlan());
					obj.setSessionAsPerLessonPlanRemark(req.getSessionAsPerLessonPlanRemark());
					obj.setSessionAsPerLessonPlanPiaRemark(req.getSessionAsPerLessonPlanPiaRemark());

					obj.setMaintainsClassDisciplineQid(req.getMaintainsClassDisciplineQid());
					obj.setMaintainsClassDiscipline(req.getMaintainsClassDiscipline());
					obj.setMaintainsClassDisciplineRemark(req.getMaintainsClassDisciplineRemark());
					obj.setMaintainsClassDisciplinePiaRemark(req.getMaintainsClassDisciplinePiaRemark());

					obj.setTrainerConfidentCommunicationQid(req.getTrainerConfidentCommunicationQid());
					obj.setTrainerConfidentCommunication(req.getTrainerConfidentCommunication());
					obj.setTrainerConfidentCommunicationRemark(req.getTrainerConfidentCommunicationRemark());
					obj.setTrainerConfidentCommunicationPiaRemark(req.getTrainerConfidentCommunicationPiaRemark());

					obj.setTrainerWithoutMaterialRefQid(req.getTrainerWithoutMaterialRefQid());
					obj.setTrainerWithoutMaterialRef(req.getTrainerWithoutMaterialRef());
					obj.setTrainerWithoutMaterialRefRemark(req.getTrainerWithoutMaterialRefRemark());
					obj.setTrainerWithoutMaterialRefPiaRemark(req.getTrainerWithoutMaterialRefPiaRemark());

					obj.setUsesAudiovisualAidsQid(req.getUsesAudiovisualAidsQid());
					obj.setUsesAudiovisualAids(req.getUsesAudiovisualAids());
					obj.setUsesAudiovisualAidsRemark(req.getUsesAudiovisualAidsRemark());
					obj.setUsesAudiovisualAidsPiaRemark(req.getUsesAudiovisualAidsPiaRemark());

					obj.setSessionInteractiveQid(req.getSessionInteractiveQid());
					obj.setSessionInteractive(req.getSessionInteractive());
					obj.setSessionInteractiveRemark(req.getSessionInteractiveRemark());
					obj.setSessionInteractivePiaRemark(req.getSessionInteractivePiaRemark());

					obj.setEncouragesCandidateQuestionsQid(req.getEncouragesCandidateQuestionsQid());
					obj.setEncouragesCandidateQuestions(req.getEncouragesCandidateQuestions());
					obj.setEncouragesCandidateQuestionsRemark(req.getEncouragesCandidateQuestionsRemark());
					obj.setEncouragesCandidateQuestionsPiaRemark(req.getEncouragesCandidateQuestionsPiaRemark());

					obj.setAnswersQueriesClearlyQid(req.getAnswersQueriesClearlyQid());
					obj.setAnswersQueriesClearly(req.getAnswersQueriesClearly());
					obj.setAnswersQueriesClearlyRemark(req.getAnswersQueriesClearlyRemark());
					obj.setAnswersQueriesClearlyPiaRemark(req.getAnswersQueriesClearlyPiaRemark());

					obj.setUsesExamplesMethodsQid(req.getUsesExamplesMethodsQid());
					obj.setUsesExamplesMethods(req.getUsesExamplesMethods());
					obj.setUsesExamplesMethodsRemark(req.getUsesExamplesMethodsRemark());
					obj.setUsesExamplesMethodsPiaRemark(req.getUsesExamplesMethodsPiaRemark());

					obj.setInternalAssessmentOnScheduleQid(req.getInternalAssessmentOnScheduleQid());
					obj.setInternalAssessmentOnSchedule(req.getInternalAssessmentOnSchedule());
					obj.setInternalAssessmentOnScheduleRemark(req.getInternalAssessmentOnScheduleRemark());
					obj.setInternalAssessmentOnSchedulePiaRemark(req.getInternalAssessmentOnSchedulePiaRemark());

					obj.setEvaluatesPerformanceFeedbackQid(req.getEvaluatesPerformanceFeedbackQid());
					obj.setEvaluatesPerformanceFeedback(req.getEvaluatesPerformanceFeedback());
					obj.setEvaluatesPerformanceFeedbackRemark(req.getEvaluatesPerformanceFeedbackRemark());
					obj.setEvaluatesPerformanceFeedbackPiaRemark(req.getEvaluatesPerformanceFeedbackPiaRemark());

					obj.setGuidesJobReadinessQid(req.getGuidesJobReadinessQid());
					obj.setGuidesJobReadiness(req.getGuidesJobReadiness());
					obj.setGuidesJobReadinessRemark(req.getGuidesJobReadinessRemark());
					obj.setGuidesJobReadinessPiaRemark(req.getGuidesJobReadinessPiaRemark());
					obj.setOrgId(auth.getOrgId());
					obj.setHrId(Integer.parseInt(auth.getHrId()));
					obj.setEntityCode(auth.getEntityCode());
					obj.setLevelCd(auth.getLevelCd());

					obj.setStatus(1);
					obj.setCreatedBy(auth.getLoginId());
					obj.setCreatedOn(currentTimestamp);
					classRepo.save(obj);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(HttpStatus.ALREADY_REPORTED.value());
					response.setResponseDesc("Data for the trainer already submitted.");
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getTrainerClassObservationList(Request req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		List<Object[]> list = null;

		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = classRepo.getTrainerClassObservationSubjectList(req.getInspectionId(), auth.getOrgId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();

						map.put("subjectId", obj[0]);
						map.put("trainerName", obj[1]);
						map.put("subject", obj[2]);

						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> deleteTrainerClassObservationSubject(Request req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();

		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				int deleteCount = classRepo.deleteTrainerClassObservationSubject(req.getSubjectId());

				if (deleteCount > 0) {
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc("Record deleted successfully.");
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

//===================================================Download Candiddate Details=====================

	@Transactional(readOnly = true)
	public void writeCsv(HttpServletResponse response) throws Exception {

		response.setContentType("text/csv");
		response.setHeader("Content-Disposition", "attachment; filename=candidate_data.csv");

		PrintWriter writer = response.getWriter();

		writer.println("CandidateId,AdhaarNumber,CandidateName");

		Stream<Object[]> stream = classRepo.streamCandidateSubjectData();

		stream.forEach(obj -> {
			try {
				String candidateId = obj[0] != null ? obj[0].toString() : "";
				String subject = obj[1] != null ? obj[1].toString() : "";
				String candidateName = obj[2] != null ? obj[2].toString() : "";

				String decrypted = "";
				try {
					decrypted = enc.decryptNew(subject);
				} catch (Exception e) {
					decrypted = subject;
				}

				writer.println(candidateId + "," + decrypted + "," + candidateName);

			} catch (Exception e) {
				e.printStackTrace();
			}
		});

		stream.close(); // IMPORTANT

		writer.flush();
		writer.close();
	}

	private String getSafeValue(Map<String, Object> map, String key) {
		Object value = map.get(key);
		return (value == null) ? "" : value.toString().trim();
	}

	public Response<Map<String, Object>> insertInspectionStandardFormDetails(InspectionStandardFormBean req) {

		Response<Map<String, Object>> response = new Response<>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());

			if (!appStatusFlag) {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
				return response;
			}

			List<Map<String, Object>> questions = req.getQuestionsDetails();

			if (questions == null || questions.isEmpty()) {
				response.setResponseCode(HttpStatus.BAD_REQUEST.value());
				response.setResponseDesc("Questions data missing");
				return response;
			}

			for (Map<String, Object> sf : questions) {

				String questionIdStr = getSafeValue(sf, "questionId");
				String answer = getSafeValue(sf, "answer");
				String remark = getSafeValue(sf, "remark");
				String piaRemark = getSafeValue(sf, "piaRemark");

				if (questionIdStr == null || questionIdStr.isEmpty()) {
					continue;
				}

				int questionId = Integer.parseInt(questionIdStr);

				InspectionStandardForm instance = sfRepo.getInstanceById(req.getInspectionId(), questionId);

				if (instance == null) {

					InspectionStandardForm obj = new InspectionStandardForm();

					obj.setInspectionId(req.getInspectionId());
					obj.setQuestionId(questionId);
					obj.setAnswer(answer);
					obj.setRemark(remark);
					obj.setPiaRemark(piaRemark);
					obj.setOrgId(auth.getOrgId());
					obj.setHrId(Integer.parseInt(auth.getHrId()));
					obj.setEntityCode(auth.getEntityCode());
					obj.setLevelCd(auth.getLevelCd());
					obj.setStatus(1);
					obj.setCreatedBy(auth.getLoginId());
					obj.setCreatedOn(currentTimestamp);

					sfRepo.save(obj);

				} else {

					instance.setAnswer(answer);
					instance.setRemark(remark);
					instance.setPiaRemark(piaRemark);
					instance.setUpdatedBy(auth.getLoginId());
					instance.setUpdatedOn(currentTimestamp);

					sfRepo.save(instance);
				}
			}

			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc("Inspection standard form saved successfully");

		} catch (Exception e) {

			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");

		}

		return response;
	}

	public Response<Map<String, Object>> getInspectionStandardFormDetails(InspectionStandardFormBean req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		List<Object[]> list = null;

		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = sfRepo.getInspectionStandardFormList(req.getInspectionId(), auth.getOrgId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();

						map.put("inspectionId", obj[0]);
						map.put("questionId", obj[1]);
						map.put("answer", obj[2]);
						map.put("remark", obj[3]);

						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getPreviousDueDiligenceObservation(Request req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		List<Object[]> list = null;

		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = duediliRepo.getPreviousDueDiligenceObservationList(req.getTrainingCenterId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();

						map.put("questionId", obj[1]);
						map.put("dueDiligenceRemark", obj[2]);
						map.put("dueDiligenceBy", obj[3]);

						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> insertPreviousDueDiligenceVerification(InspectionStandardFormBean req) {

		Response<Map<String, Object>> response = new Response<>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());

			if (!appStatusFlag) {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
				return response;
			}

			PreviousDueDiligenceInspection instance = duediliRepo.getInstanceById(req.getInspectionId(),
					req.getQuestionId(), req.getTrainingCenterId(), auth.getOrgId());

			if (instance == null) {
				instance = new PreviousDueDiligenceInspection();
				instance.setInspectionId(req.getInspectionId());
				instance.setTrainingCenterId(req.getTrainingCenterId());
				instance.setOrgId(auth.getOrgId());
				instance.setHrId(Integer.parseInt(auth.getHrId()));
				instance.setEntityCode(auth.getEntityCode());
				instance.setLevelCd(auth.getLevelCd());
				instance.setCreatedBy(auth.getLoginId());
				instance.setCreatedOn(currentTimestamp);

			} else {
				instance.setUpdatedBy(auth.getLoginId());
				instance.setUpdatedOn(currentTimestamp);

			}

			instance.setQuestionId(req.getQuestionId());
			instance.setRemark(req.getRemark());
			instance.setAnswer(req.getAnswer());
			instance.setPiaRemark(req.getPiaRemark());
			duediliRepo.save(instance);

			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc("Previous due diligence verification saved successfully");

		} catch (Exception e) {

			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");

		}

		return response;
	}

	public Response<Map<String, Object>> getPreviousDueDiligenceVerification(InspectionStandardFormBean req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<Object[]> list = null;

		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list = duediliRepo.getPreviousDueDiligenceVerificationList(req.getInspectionId(), req.getQuestionId(),
						req.getTrainingCenterId(), auth.getOrgId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();

						map.put("questionId", obj[0]);
						map.put("inspectorAnswer", obj[1]);
						map.put("inspectorRemark", obj[2]);

						return map;

					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
					return response;
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
					return response;
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getPreviousInspectionObservation(Request req) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		List<Map<String, Object>> PreviousBatchDataVerificationList = new ArrayList<>();
		List<Map<String, Object>> DocumentsStandardFormsAvailabilityList = new ArrayList<>();
		List<Map<String, Object>> ValidateTrainerAttendanceList = new ArrayList<>();
		List<Map<String, Object>> TrainingQualityList = new ArrayList<>();
		List<Map<String, Object>> OngoingBatchCandidateList = new ArrayList<>();
		Map<String, Object> map1 = new HashMap<>();
		List<Object[]> list1 = null;
		List<Object[]> list2 = null;
		List<Object[]> list3 = null;
		List<Object[]> list4 = null;
		List<Object[]> list5 = null;

		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				list1 = inspectRepo.getPreviousBatchDataVerificationList(req.getPreviousInspectionId());
				list2 = inspectRepo.getDocumentsStandardFormsAvailabilityList(req.getPreviousInspectionId());
				list3 = inspectRepo.getValidateTrainerAttendanceList(req.getPreviousInspectionId());
				list4 = inspectRepo.getTrainingQualityList(req.getPreviousInspectionId());
				list5 = inspectRepo.getOngoingBatchCandidateList(req.getPreviousInspectionId());

				if (list1 != null && !list1.isEmpty()) {
					PreviousBatchDataVerificationList = list1.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();

						map.put("sactionName", obj[0]);
						map.put("candidateId", obj[1]);
						map.put("candidateName", obj[2]);
						map.put("batchId", obj[3]);
						map.put("previousInspectionId", obj[4]);
						map.put("questionId", obj[5]);
						map.put("question", obj[6]);
						map.put("remark", obj[7]);

						return map;
					}).collect(Collectors.toList());
				}

				if (list2 != null && !list2.isEmpty()) {
					DocumentsStandardFormsAvailabilityList = list2.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();

						map.put("sactionName", obj[0]);
						map.put("previousInspectionId", obj[1]);
						map.put("questionId", obj[2]);
						map.put("question", obj[3]);
						map.put("remark", obj[4]);

						return map;
					}).collect(Collectors.toList());
				}

				if (list3 != null && !list3.isEmpty()) {
					ValidateTrainerAttendanceList = list3.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();

						map.put("sactionName", obj[0]);
						map.put("previousInspectionId", obj[1]);
						map.put("trainerCode", obj[2]);
						map.put("questionId", obj[3]);
						map.put("question", obj[4]);
						map.put("remark", obj[5]);
						map.put("trainerName", obj[6]);

						return map;
					}).collect(Collectors.toList());
				}

				if (list4 != null && !list4.isEmpty()) {
					TrainingQualityList = list4.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();

						map.put("sactionName", obj[0]);
						map.put("previousInspectionId", obj[1]);
						map.put("subjectType", obj[2]);
						map.put("questionId", obj[3]);
						map.put("question", obj[4]);
						map.put("remark", obj[5]);

						return map;
					}).collect(Collectors.toList());
				}

				if (list5 != null && !list5.isEmpty()) {
					OngoingBatchCandidateList = list5.stream().map(obj -> {

						Map<String, Object> map = new LinkedHashMap<String, Object>();

						map.put("sactionName", obj[0]);
						map.put("sactionType", obj[1]);
						map.put("candidateId", obj[2]);
						map.put("candidateName", obj[3]);
						map.put("batchId", obj[4]);
						map.put("previousInspectionId", obj[5]);
						map.put("questionId", obj[6]);
						map.put("question", obj[7]);
						map.put("remark", obj[8]);

						return map;
					}).collect(Collectors.toList());
				}

				map1.put("PreviousBatchDataVerificationSaction", PreviousBatchDataVerificationList);
				map1.put("DocumentsStandardFormsAvailabilitySaction", DocumentsStandardFormsAvailabilityList);
				map1.put("ValidateTrainerAttendanceSaction", ValidateTrainerAttendanceList);
				map1.put("TrainingQualitySection", TrainingQualityList);
				map1.put("OngoingBatchCandidateSection", OngoingBatchCandidateList);

				wrappedList.add(map1);

				response.setWrappedList(wrappedList);
				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc(HttpStatus.OK.name());
				return response;

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> insertPreviousInspectionObservation(PreviousInspectionAdvisorySubmission req) {

		Response<Map<String, Object>> response = new Response<>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());

			if (!appStatusFlag) {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
				return response;
			}

			String levelCd = auth.getLevelCd();
			String reqLevel = levelCd != null ? levelCd.trim() : "";
			int inspectionId = req.getPreviousInspectionId();
			int batchId = req.getBatchId();
			String candidateId = req.getCandidateId();
			int questionId = req.getQuestionId();
			int trainerCode = req.getTrainerCode();
			String answer = req.getAnswer();
			String remark = req.getRemark();

			/* ==========================Section First============================= */

			if (req.getSactionName().trim().equals("PreviousBatchDataVerification")) {

				CandidatePreviousBatchDataInspection instance = batchInspectionRepo
						.getInstanceById(req.getPreviousInspectionId(), req.getBatchId(), req.getCandidateId());

				String instLevel = instance.getLevelCd() != null ? instance.getLevelCd().trim() : "";

				if ("2".equals(reqLevel) || instLevel.equals(reqLevel)) {

					if (instance.getLevelCd().trim().equals(levelCd) || levelCd.trim().equals("2"))

						if (req.getQuestionId() == 1) {
							instance.setExternalAssessment(answer);
							instance.setExternalAssessmentRemark(remark);
						}
					if (req.getQuestionId() == 2) {
						instance.setPassedFailed(answer);
						instance.setPassedFailedRemark(remark);
					}
					if (req.getQuestionId() == 3) {
						instance.setReceivedCertificate(answer);
						instance.setReceivedCertificateRemark(remark);
					}
					if (req.getQuestionId() == 4) {
						instance.setOjtJoined(answer);
						instance.setOjtJoinedRemark(remark);
					}
					if (req.getQuestionId() == 5) {
						instance.setOjtCertificateReceived(answer);
						instance.setOjtCertificateReceivedRemark(remark);
					}
					if (req.getQuestionId() == 6) {
						instance.setOjtEntitlementReceived(answer);
						instance.setOjtEntitlementReceivedRemark(remark);
					}

					if (req.getQuestionId() == 7) {
						instance.setOjtVerification(answer);
						instance.setOjtVerificationRemark(remark);
					}

					if (req.getQuestionId() == 8) {
						instance.setPerformanceEvaluationPlan(answer);
						instance.setPerformanceEvaluationPlanRemark(remark);
					}

					if (req.getQuestionId() == 9) {
						instance.setGotOfferLetter(answer);
						instance.setGotOfferLetterRemark(remark);
					}

					if (req.getQuestionId() == 10) {
						instance.setJobJoined(answer);
						instance.setJobJoinedRemark(remark);
					}

					if (req.getQuestionId() == 12) {
						instance.setMatchWithMinimumWagesOfTheState(answer);
						instance.setMatchWithMinimumWagesOfTheStateRemark(remark);
					}

					if (req.getQuestionId() == 13) {
						instance.setCandidateCurrentStatus(answer);
						instance.setCandidateCurrentStatusRemark(remark);
					}

					if (req.getQuestionId() == 14) {
						instance.setPssAmountDisbursedToTheCandidate(answer);
						instance.setPssAmountDisbursedToTheCandidateRemark(remark);
					}
					instance.setUpdatedBy(auth.getLoginId());
					instance.setUpdatedOn(currentTimestamp);

					PreviousBatchCandidateDataInspectionLog instanceLog = batchInspectionLogRepo
							.getInstanceByIds(inspectionId, batchId, candidateId, questionId);

					instanceLog.setQuestionId(questionId);
					instanceLog.setAnswer(answer);
					instanceLog.setRemark(remark);
					instanceLog.setUpdatedOn(currentTimestamp);
					instanceLog.setUpdatedBy(auth.getLoginId());
					if ("13".equals(reqLevel)){
						instanceLog.setQteamClosedBy(auth.getLoginId());
					}else {
						instanceLog.setSrlmClosedBy(auth.getLoginId());
					}
					if (answer.trim().equals("No")) {
						instanceLog.setInspectionStatus("OP");
					} else {
						instanceLog.setInspectionStatus("SS");
						instanceLog.setAdvisoryClosedFrom("Mobile");
					}

					instanceLog.setSubmittedFrom("Mobile Application");

					batchInspectionLogRepo.save(instanceLog);

					batchInspectionRepo.save(instance);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc("Previous batch candidate observation saved successfully");
				} else {
					response.setResponseCode(HttpStatus.FORBIDDEN.value());
					response.setResponseDesc(auth.getLoginId() + " can not submit the previous inspection.");
					return response;
				}
			}

			/* ==========================Section Second============================= */

			if (req.getSactionName().trim().equals("OngoingBatchCandidateVerification")) {

				if (req.getSactionType().trim().equals("CandidateRecordVerification")) {

					CandidateRecordVerification instance = recordRepo.getInstanceById(req.getPreviousInspectionId(),
							req.getBatchId(), req.getCandidateId());
					String instLevel = instance.getLevelCd() != null ? instance.getLevelCd().trim() : "";

					if ("2".equals(reqLevel) || instLevel.equals(reqLevel)) {

						if (req.getQuestionId() == 1) {
							instance.setPovertyProof(answer);
							instance.setPovertyProofRemark(remark);
						}
						if (req.getQuestionId() == 2) {
							instance.setCategoryProof(answer);
							instance.setCategoryProofRemark(remark);
						}
						if (req.getQuestionId() == 3) {
							instance.setMinorityProof(answer);
							instance.setMinorityProofRemark(remark);
						}
						if (req.getQuestionId() == 4) {
							instance.setEducationProof(answer);
							instance.setEducationProofRemark(remark);
						}
						if (req.getQuestionId() == 5) {
							instance.setPwdProof(answer);
							instance.setPwdProofRemark(remark);
						}
						instance.setUpdatedBy(auth.getLoginId());
						instance.setUpdatedOn(currentTimestamp);
						recordRepo.save(instance);

						CandidateRecordVerificationLog instanceLog = recordLogRepo.getInstanceByIds(inspectionId,
								batchId, candidateId, questionId);

						instanceLog.setQuestionId(questionId);
						instanceLog.setAnswer(answer);
						instanceLog.setRemark(remark);
						instanceLog.setUpdatedOn(currentTimestamp);
						instanceLog.setUpdatedBy(auth.getLoginId());
						
						if ("13".equals(reqLevel)){
							instanceLog.setQteamClosedBy(auth.getLoginId());
						}else {
							instanceLog.setSrlmClosedBy(auth.getLoginId());
						}
						
						if (answer.trim().equals("No")) {
							instanceLog.setInspectionStatus("OP");
						} else {
							instanceLog.setInspectionStatus("SS");
							instanceLog.setAdvisoryClosedFrom("Mobile");
						}

						instanceLog.setSubmittedFrom("Mobile Application");

						recordLogRepo.save(instanceLog);

						response.setResponseCode(HttpStatus.OK.value());
						response.setResponseDesc(
								"Previous inspection Candidate Record Verification observation saved successfully");

					} else {
						response.setResponseCode(HttpStatus.FORBIDDEN.value());
						response.setResponseDesc(auth.getLoginId() + " can not submit the previous inspection.");
						return response;
					}
				}

				if (req.getSactionType().trim().equals("CandidateAssessmentVerification")) {

					CandidateAssessmentInspection instance = assessRepo.getInstanceById(req.getPreviousInspectionId(),
							req.getBatchId(), req.getCandidateId());

					String instLevel = instance.getLevelCd() != null ? instance.getLevelCd().trim() : "";

					if ("2".equals(reqLevel) || instLevel.equals(reqLevel)) {

						if (req.getQuestionId() == 1) {
							instance.setPresentAssessment(answer);
							instance.setPresentAssessmentRemark(remark);
						}
						if (req.getQuestionId() == 2) {
							instance.setCameraVerified(answer);
							instance.setCameraVerifiedRemark(remark);
						}
						if (req.getQuestionId() == 3) {
							instance.setSeriousness(answer);
							instance.setSeriousnessRemark(remark);
						}
						if (req.getQuestionId() == 4) {
							instance.setMalpracticesObserved(answer);
							instance.setMalpracticesObservedRemark(remark);
						}
						if (req.getQuestionId() == 5) {
							instance.setActualAndRevaluationMarks(answer);
							instance.setActualAndRevaluationMarksRemark(remark);
						}
						if (req.getQuestionId() == 6) {
							instance.setRetestMarksDifference(answer);
							instance.setRetestMarksDifferenceRemark(remark);
						}
						instance.setUpdatedBy(auth.getLoginId());
						instance.setUpdatedOn(currentTimestamp);
						assessRepo.save(instance);

						BatchCandidateAssessmentVerificationLog instanceLog = assessLogRepo
								.getInstanceByIds(inspectionId, batchId, candidateId, questionId);
						instanceLog.setQuestionId(questionId);
						instanceLog.setAnswer(answer);
						instanceLog.setRemark(remark);
						instanceLog.setUpdatedOn(currentTimestamp);
						instanceLog.setUpdatedBy(auth.getLoginId());
						
						if ("13".equals(reqLevel)){
							instanceLog.setQteamClosedBy(auth.getLoginId());
						}else {
							instanceLog.setSrlmClosedBy(auth.getLoginId());
						}
						
						if (answer.trim().equals("No")) {
							instanceLog.setInspectionStatus("OP");
						} else {
							instanceLog.setInspectionStatus("SS");
							instanceLog.setAdvisoryClosedFrom("Mobile");
						}

						instanceLog.setSubmittedFrom("Mobile Application");

						assessLogRepo.save(instanceLog);

						response.setResponseCode(HttpStatus.OK.value());
						response.setResponseDesc(
								"Previous inspection Candidate Assessment Verification observation saved successfully");
					} else {
						response.setResponseCode(HttpStatus.FORBIDDEN.value());
						response.setResponseDesc(auth.getLoginId() + " can not submit the previous inspection.");
						return response;
					}
				}

				if (req.getSactionType().trim().equals("CandidateAttendanceVerification")) {

					CandidateAttendanceVerification instance = attendRepo.getInstanceById(req.getPreviousInspectionId(),
							req.getBatchId(), req.getCandidateId());

					String instLevel = instance.getLevelCd() != null ? instance.getLevelCd().trim() : "";

					if ("2".equals(reqLevel) || instLevel.equals(reqLevel)) {

						if (req.getQuestionId() == 1) {
							instance.setBiomatricAttendance(answer);
							instance.setBiomatricAttendanceRemark(remark);
						}
						if (req.getQuestionId() == 2) {
							instance.setAttendanceCounselling(answer);
							instance.setAttendanceCounsellingRemark(remark);
						}
						if (req.getQuestionId() == 3) {
							instance.setRegularlyAttend(answer);
							instance.setRegularlyAttendRemark(remark);
						}

						instance.setUpdatedBy(auth.getLoginId());
						instance.setUpdatedOn(currentTimestamp);
						attendRepo.save(instance);

						BatchCandidateAttendanceVerificationLog instanceLog = attendLogRepo
								.getInstanceByIds(inspectionId, batchId, candidateId, questionId);
						instanceLog.setQuestionId(questionId);
						instanceLog.setAnswer(answer);
						instanceLog.setRemark(remark);
						instanceLog.setUpdatedOn(currentTimestamp);
						instanceLog.setUpdatedBy(auth.getLoginId());
						
						if ("13".equals(reqLevel)){
							instanceLog.setQteamClosedBy(auth.getLoginId());
						}else {
							instanceLog.setSrlmClosedBy(auth.getLoginId());
						}
						
						if (answer.trim().equals("No")) {
							instanceLog.setInspectionStatus("OP");
						} else {
							instanceLog.setInspectionStatus("SS");
							instanceLog.setAdvisoryClosedFrom("Mobile");
						}

						instanceLog.setSubmittedFrom("Mobile Application");

						attendLogRepo.save(instanceLog);

						response.setResponseCode(HttpStatus.OK.value());
						response.setResponseDesc(
								"Previous inspection Candidate Attendance Verification observation saved successfully");
					} else {
						response.setResponseCode(HttpStatus.FORBIDDEN.value());
						response.setResponseDesc(auth.getLoginId() + " can not submit the previous inspection.");
						return response;
					}
				}

				if (req.getSactionType().trim().equals("ResidentialFacilityVerification")) {

					ResidentialFacilityVerification instance = rfvRepo.getInstanceById(req.getPreviousInspectionId(),
							req.getBatchId(), req.getCandidateId());

					String instLevel = instance.getLevelCd() != null ? instance.getLevelCd().trim() : "";

					if ("2".equals(reqLevel) || instLevel.equals(reqLevel)) {

						if (req.getQuestionId() == 1) {
							instance.setSeparateHostels(answer);
							instance.setSeparateHostelsRemark(remark);
						}
						if (req.getQuestionId() == 2) {
							instance.setHostelNameBoardAvailable(answer);
							instance.setHostelNameBoardAvailableRemark(remark);
						}
						if (req.getQuestionId() == 3) {
							instance.setContactDetailsBoard(answer);
							instance.setContactDetailsBoardRemark(remark);
						}
						if (req.getQuestionId() == 4) {
							instance.setEntitlementResponsibilitiesBoard(answer);
							instance.setEntitlementResponsibilitiesBoardRemark(remark);
						}
						if (req.getQuestionId() == 5) {
							instance.setBasicInformationBoard(answer);
							instance.setBasicInformationBoardRemark(remark);
						}
						if (req.getQuestionId() == 6) {
							instance.setBiometricAttendance(answer);
							instance.setBiometricAttendanceRemark(remark);
						}
						if (req.getQuestionId() == 7) {
							instance.setPickupDropFacility(answer);
							instance.setPickupDropFacilityRemark(remark);
						}
						if (req.getQuestionId() == 8) {
							instance.setGrievanceRegister(answer);
							instance.setGrievanceRegisterRemark(remark);
						}
						if (req.getQuestionId() == 9) {
							instance.setIndividualBed(answer);
							instance.setIndividualBedRemark(remark);
						}
						if (req.getQuestionId() == 10) {
							instance.setKitchenDiningHygienic(answer);
							instance.setKitchenDiningHygienicRemark(remark);
						}
						if (req.getQuestionId() == 11) {
							instance.setDiningRecreationSpace(answer);
							instance.setDiningRecreationSpaceRemark(remark);
						}
						if (req.getQuestionId() == 12) {
							instance.setNumberOfWashbasins(answer);
							instance.setNumberOfWashbasinsRemark(remark);
						}
						if (req.getQuestionId() == 13) {
							instance.setToiletSignage(answer);
							instance.setToiletSignageRemark(remark);
						}
						if (req.getQuestionId() == 14) {
							instance.setFoodQualityHygiene(answer);
							instance.setFoodQualityHygieneRemark(remark);
						}
						if (req.getQuestionId() == 15) {
							instance.setFoodCommitteeFormed(answer);
							instance.setFoodCommitteeFormedRemark(remark);
						}
						if (req.getQuestionId() == 16) {
							instance.setFoodAsPerMenu(answer);
							instance.setFoodAsPerMenuRemark(remark);
						}
						if (req.getQuestionId() == 17) {
							instance.setDrinkingWaterAvailable(answer);
							instance.setDrinkingWaterAvailableRemark(remark);
						}
						if (req.getQuestionId() == 18) {
							instance.setToiletHygieneMaintained(answer);
							instance.setToiletHygieneMaintainedRemark(remark);
						}
						if (req.getQuestionId() == 19) {
							instance.setOverheadTankCleaned(answer);
							instance.setOverheadTankCleanedRemark(remark);
						}
						if (req.getQuestionId() == 20) {
							instance.setQuarterlyHealthCheckup(answer);
							instance.setQuarterlyHealthCheckupRemark(remark);
						}
						if (req.getQuestionId() == 21) {
							instance.setFirstAidKit(answer);
							instance.setFirstAidKitRemark(remark);
						}
						if (req.getQuestionId() == 22) {
							instance.setDoctorOnCall(answer);
							instance.setDoctorOnCallRemark(remark);
						}
						if (req.getQuestionId() == 23) {
							instance.setSecurityWardenPresent(answer);
							instance.setSecurityWardenPresentRemark(remark);
						}
						if (req.getQuestionId() == 24) {
							instance.setGensetPowerCut(answer);
							instance.setGensetPowerCutRemark(remark);
						}
						if (req.getQuestionId() == 25) {
							instance.setTvCableAvailable(answer);
							instance.setTvCableAvailableRemark(remark);
						}
						if (req.getQuestionId() == 26) {
							instance.setIndoorGamesEquipment(answer);
							instance.setIndoorGamesEquipmentRemark(remark);
						}
						if (req.getQuestionId() == 27) {
							instance.setWardenPoliceVerification(answer);
							instance.setWardenPoliceVerificationRemark(remark);
						}
						if (req.getQuestionId() == 28) {
							instance.setGrievanceRegisterAccessible(answer);
							instance.setGrievanceRegisterAccessibleRemark(remark);
						}
						if (req.getQuestionId() == 29) {
							instance.setGrievancesAddressedProperly(answer);
							instance.setGrievancesAddressedProperlyRemark(remark);
						}
						if (req.getQuestionId() == 30) {
							instance.setHostelHygienicConditions(answer);
							instance.setHostelHygienicConditionsRemark(remark);
						}

						instance.setUpdatedBy(auth.getLoginId());
						instance.setUpdatedOn(currentTimestamp);

						rfvRepo.save(instance);

						ResidentialFacilityVerificationLog instanceLog = rfvLogRepo.getInstanceByIds(inspectionId,
								batchId, candidateId, questionId);
						instanceLog.setQuestionId(questionId);
						instanceLog.setAnswer(answer);
						instanceLog.setRemark(remark);
						instanceLog.setUpdatedOn(currentTimestamp);
						instanceLog.setUpdatedBy(auth.getLoginId());
						
						if ("13".equals(reqLevel)){
							instanceLog.setQteamClosedBy(auth.getLoginId());
						}else {
							instanceLog.setSrlmClosedBy(auth.getLoginId());
						}
						
						if (answer.trim().equals("No")) {
							instanceLog.setInspectionStatus("OP");
						} else {
							instanceLog.setInspectionStatus("SS");
							instanceLog.setAdvisoryClosedFrom("Mobile");
						}

						instanceLog.setSubmittedFrom("Mobile Application");

						rfvLogRepo.save(instanceLog);

						response.setResponseCode(HttpStatus.OK.value());
						response.setResponseDesc("Residential Facility Verification observation saved successfully");

					} else {
						response.setResponseCode(HttpStatus.FORBIDDEN.value());
						response.setResponseDesc(auth.getLoginId() + " can not submit the previous inspection.");
						return response;
					}
				}

				if (req.getSactionType().trim().equals("LearningMaterialVerification")) {

					DistributedTeachingLearningMaterialInspectionEntity instance = materialRepo
							.getInstanceById(req.getPreviousInspectionId(), req.getBatchId(), req.getCandidateId());

					String instLevel = instance.getLevelCd() != null ? instance.getLevelCd().trim() : "";

					if ("2".equals(reqLevel) || instLevel.equals(reqLevel)) {

						String attachment = req.getAttachment();

						if (req.getQuestionId() == 1) {
							instance.setDomainCurriculum(answer);
							instance.setDomainCurriculumRemark(remark);

							if (attachment != null) {
								instance.setDomainCurriculumAttachment("_DomainCurriculum");
								byte[] bytes = Base64.getDecoder().decode(attachment);
								String fileType = MyConstants.detectFileType(bytes);
								if (fileType.equals("4044")) {
									response.setResponseCode(MyConstants.fileFormatCodeErr);
									response.setResponseDesc(MyConstants.fileFormatNameErr);
									return response;
								}
								MultipartFile file = MyConstants.convertToMultipartFile(bytes, fileType);
								upLoadFileOnServer("DomainCurriculum", file, instance.getId());
							}
						}

						if (req.getQuestionId() == 2) {
							instance.setBilingualTlmItSkills(answer);
							instance.setBilingualTlmItSkillsRemark(remark);

							if (attachment != null) {
								instance.setBilingualTlmItSkillsAttachment("_BilingualTlmItSkills");
								byte[] bytes = Base64.getDecoder().decode(attachment);
								String fileType = MyConstants.detectFileType(bytes);
								if (fileType.equals("4044")) {
									response.setResponseCode(MyConstants.fileFormatCodeErr);
									response.setResponseDesc(MyConstants.fileFormatNameErr);
									return response;
								}
								MultipartFile file = MyConstants.convertToMultipartFile(bytes, fileType);
								upLoadFileOnServer("BilingualTlmItSkills", file, instance.getId());
							}
						}

						if (req.getQuestionId() == 3) {
							instance.setBilingualTlmSoftSkills(answer);
							instance.setBilingualTlmSoftSkillsRemark(remark);

							if (attachment != null) {
								instance.setBilingualTlmSoftSkillsAttachment("_BilingualTlmSoftSkills");
								byte[] bytes = Base64.getDecoder().decode(attachment);
								String fileType = MyConstants.detectFileType(bytes);
								if (fileType.equals("4044")) {
									response.setResponseCode(MyConstants.fileFormatCodeErr);
									response.setResponseDesc(MyConstants.fileFormatNameErr);
									return response;
								}
								MultipartFile file = MyConstants.convertToMultipartFile(bytes, fileType);
								upLoadFileOnServer("BilingualTlmSoftSkills", file, instance.getId());
							}
						}

						if (req.getQuestionId() == 4) {
							instance.setBilingualTlmEnglishSkills(answer);
							instance.setBilingualTlmEnglishSkillsRemark(remark);

							if (attachment != null) {
								instance.setBilingualTlmEnglishSkillsAttachment("_BilingualTlmEnglishSkills");
								byte[] bytes = Base64.getDecoder().decode(attachment);
								String fileType = MyConstants.detectFileType(bytes);
								if (fileType.equals("4044")) {
									response.setResponseCode(MyConstants.fileFormatCodeErr);
									response.setResponseDesc(MyConstants.fileFormatNameErr);
									return response;
								}
								MultipartFile file = MyConstants.convertToMultipartFile(bytes, fileType);
								upLoadFileOnServer("BilingualTlmEnglishSkills", file, instance.getId());
							}
						}

						if (req.getQuestionId() == 5) {
							instance.setTrainingKit(answer);
							instance.setTrainingKitRemark(remark);

							if (attachment != null) {
								instance.setTrainingKitAttachment("_TrainingKit");
								byte[] bytes = Base64.getDecoder().decode(attachment);
								String fileType = MyConstants.detectFileType(bytes);
								if (fileType.equals("4044")) {
									response.setResponseCode(MyConstants.fileFormatCodeErr);
									response.setResponseDesc(MyConstants.fileFormatNameErr);
									return response;
								}
								MultipartFile file = MyConstants.convertToMultipartFile(bytes, fileType);
								upLoadFileOnServer("TrainingKit", file, instance.getId());
							}
						}

						if (req.getQuestionId() == 6) {
							instance.setBilingualIDCard(answer);
							instance.setBilingualIDCardRemark(remark);

							if (attachment != null) {
								instance.setBilingualIDCardAttachment("_BilingualIDCard");
								byte[] bytes = Base64.getDecoder().decode(attachment);
								String fileType = MyConstants.detectFileType(bytes);
								if (fileType.equals("4044")) {
									response.setResponseCode(MyConstants.fileFormatCodeErr);
									response.setResponseDesc(MyConstants.fileFormatNameErr);
									return response;
								}
								MultipartFile file = MyConstants.convertToMultipartFile(bytes, fileType);
								upLoadFileOnServer("BilingualIDCard", file, instance.getId());
							}
						}

						if (req.getQuestionId() == 7) {
							instance.setPracticalLearningProvided(answer);
							instance.setPracticalLearningProvidedRemark(remark);

							if (attachment != null) {
								instance.setPracticalLearningProvidedAttachment("_PracticalLearningProvided");
								byte[] bytes = Base64.getDecoder().decode(attachment);
								String fileType = MyConstants.detectFileType(bytes);
								if (fileType.equals("4044")) {
									response.setResponseCode(MyConstants.fileFormatCodeErr);
									response.setResponseDesc(MyConstants.fileFormatNameErr);
									return response;
								}
								MultipartFile file = MyConstants.convertToMultipartFile(bytes, fileType);
								upLoadFileOnServer("PracticalLearningProvided", file, instance.getId());
							}
						}

						if (req.getQuestionId() == 8) {
							instance.setUsageLabEquipment(answer);
							instance.setUsageLabEquipmentRemark(remark);

							if (attachment != null) {
								instance.setUsageLabEquipmentAttachment("_UsageLabEquipment");
								byte[] bytes = Base64.getDecoder().decode(attachment);
								String fileType = MyConstants.detectFileType(bytes);
								if (fileType.equals("4044")) {
									response.setResponseCode(MyConstants.fileFormatCodeErr);
									response.setResponseDesc(MyConstants.fileFormatNameErr);
									return response;
								}
								MultipartFile file = MyConstants.convertToMultipartFile(bytes, fileType);
								upLoadFileOnServer("UsageLabEquipment", file, instance.getId());
							}
						}

						if (req.getQuestionId() == 9) {
							instance.setTabletsUploaded(answer);
							instance.setTabletsUploadedRemark(remark);

							if (attachment != null) {
								instance.setTabletsUploadedAttachment("_TabletsUploaded");
								byte[] bytes = Base64.getDecoder().decode(attachment);
								String fileType = MyConstants.detectFileType(bytes);
								if (fileType.equals("4044")) {
									response.setResponseCode(MyConstants.fileFormatCodeErr);
									response.setResponseDesc(MyConstants.fileFormatNameErr);
									return response;
								}
								MultipartFile file = MyConstants.convertToMultipartFile(bytes, fileType);
								upLoadFileOnServer("TabletsUploaded", file, instance.getId());
							}
						}

						if (req.getQuestionId() == 10) {
							instance.setIpEnabledCameraFootageAssessments(answer);
							instance.setIpEnabledCameraFootageAssessmentsRemark(remark);

							if (attachment != null) {
								instance.setIpEnabledCameraFootageAssessmentsAttachment(
										"_IpEnabledCameraFootageAssessments");
								byte[] bytes = Base64.getDecoder().decode(attachment);
								String fileType = MyConstants.detectFileType(bytes);
								if (fileType.equals("4044")) {
									response.setResponseCode(MyConstants.fileFormatCodeErr);
									response.setResponseDesc(MyConstants.fileFormatNameErr);
									return response;
								}
								MultipartFile file = MyConstants.convertToMultipartFile(bytes, fileType);
								upLoadFileOnServer("IpEnabledCameraFootageAssessments", file, instance.getId());
							}
						}

						instance.setUpdatedBy(auth.getLoginId());
						instance.setUpdatedOn(currentTimestamp);

						materialRepo.save(instance);

						LearningMaterialVerificationLog instanceLog = materialLogRepo.getInstanceByIds(inspectionId,
								batchId, candidateId, questionId);
						instanceLog.setQuestionId(questionId);
						instanceLog.setAnswer(answer);
						instanceLog.setRemark(remark);
						instanceLog.setUpdatedOn(currentTimestamp);
						instanceLog.setUpdatedBy(auth.getLoginId());
						
						if ("13".equals(reqLevel)){
							instanceLog.setQteamClosedBy(auth.getLoginId());
						}else {
							instanceLog.setSrlmClosedBy(auth.getLoginId());
						}
						
						if (answer.trim().equals("No")) {
							instanceLog.setInspectionStatus("OP");
						} else {
							instanceLog.setInspectionStatus("SS");
							instanceLog.setAdvisoryClosedFrom("Mobile");
						}

						instanceLog.setSubmittedFrom("Mobile Application");

						materialLogRepo.save(instanceLog);

						response.setResponseCode(HttpStatus.OK.value());
						response.setResponseDesc(
								"Previous inspection Learning Material Verification observation saved successfully");

					} else {
						response.setResponseCode(HttpStatus.FORBIDDEN.value());
						response.setResponseDesc(auth.getLoginId() + " can not submit the previous inspection.");
						return response;
					}
				}

				if (req.getSactionType().trim().equals("CandidateEntitlementsDistribution")) {

					CandidateEntitlementsDistributionInspection instance = entitleRepo
							.getInstanceById(req.getPreviousInspectionId(), req.getBatchId(), req.getCandidateId());

					String instLevel = instance.getLevelCd() != null ? instance.getLevelCd().trim() : "";

					if ("2".equals(reqLevel) || instLevel.equals(reqLevel)) {

						if (req.getQuestionId() == 1) {
							instance.setTrainingFree(answer);
							instance.setTrainingFreeRemark(remark);
						}
						if (req.getQuestionId() == 2) {
							instance.setBankAccountOpened(answer);
							instance.setBankAccountOpenedRemark(remark);
						}
						if (req.getQuestionId() == 3) {
							instance.setEntitlementsPaid(answer);
							instance.setEntitlementsPaidRemark(remark);
						}
						if (req.getQuestionId() == 4) {
							instance.setReceivedFreeTrainingMaterial(answer);
							instance.setReceivedFreeTrainingMaterialRemark(remark);
						}
						if (req.getQuestionId() == 5) {
							instance.setUniformProvidedinFirstMonth(answer);
							instance.setUniformProvidedinFirstMonthRemark(remark);
						}
						if (req.getQuestionId() == 6) {
							instance.setPadsMasksProvided(answer);
							instance.setPadsMasksProvidedRemark(remark);
						}
						if (req.getQuestionId() == 7) {
							instance.setMedicineProvided(answer);
							instance.setMedicineProvidedRemark(remark);
						}
						if (req.getQuestionId() == 8) {
							instance.setInsuranceBenefitsProvided(answer);
							instance.setInsuranceBenefitsProvidedRemark(remark);
						}
						if (req.getQuestionId() == 9) {
							instance.setToFroEntitlementPaid(answer);
							instance.setToFroEntitlementPaidRemark(remark);
						}

						instance.setUpdatedBy(auth.getLoginId());
						instance.setUpdatedOn(currentTimestamp);

						entitleRepo.save(instance);

						CandidateEntitlementsDistributionLog instanceLog = entitleLogRepo.getInstanceByIds(inspectionId,
								batchId, candidateId, questionId);
						instanceLog.setQuestionId(questionId);
						instanceLog.setAnswer(answer);
						instanceLog.setRemark(remark);
						instanceLog.setUpdatedOn(currentTimestamp);
						instanceLog.setUpdatedBy(auth.getLoginId());
						
						if ("13".equals(reqLevel)){
							instanceLog.setQteamClosedBy(auth.getLoginId());
						}else {
							instanceLog.setSrlmClosedBy(auth.getLoginId());
						}
						
						if (answer.trim().equals("No")) {
							instanceLog.setInspectionStatus("OP");
						} else {
							instanceLog.setInspectionStatus("SS");
							instanceLog.setAdvisoryClosedFrom("Mobile");
						}

						instanceLog.setSubmittedFrom("Mobile Application");

						entitleLogRepo.save(instanceLog);

						response.setResponseCode(HttpStatus.OK.value());
						response.setResponseDesc(
								"Previous inspection Candidate Entitlements Distribution observation saved successfully");
					} else {
						response.setResponseCode(HttpStatus.FORBIDDEN.value());
						response.setResponseDesc(auth.getLoginId() + " can not submit the previous inspection.");
						return response;
					}
				}

			}

			/* ==========================Section Thired============================= */

			if (req.getSactionName().trim().equals("DocumentsStandardFormsAvailability")) {

				InspectionStandardForm instance = sfRepo.getInstanceById(req.getPreviousInspectionId(), req.getQuestionId());

				String instLevel = instance.getLevelCd() != null ? instance.getLevelCd().trim() : "";

				if ("2".equals(reqLevel) || instLevel.equals(reqLevel)) {

					instance.setAnswer(answer);
					instance.setRemark(remark);
					instance.setUpdatedBy(auth.getLoginId());
					instance.setUpdatedOn(currentTimestamp);

					sfRepo.save(instance);

					StandardFormLog instanceLog = sfLogRepo.getInstanceByIds(inspectionId, questionId);
					instanceLog.setQuestionId(questionId);
					instanceLog.setAnswer(answer);
					instanceLog.setRemark(remark);
					instanceLog.setUpdatedOn(currentTimestamp);
					instanceLog.setUpdatedBy(auth.getLoginId());
					
					if ("13".equals(reqLevel)){
						instanceLog.setQteamClosedBy(auth.getLoginId());
					}else {
						instanceLog.setSrlmClosedBy(auth.getLoginId());
					}
					
					if (answer.trim().equals("No")) {
						instanceLog.setInspectionStatus("OP");
					} else {
						instanceLog.setInspectionStatus("SS");
						instanceLog.setAdvisoryClosedFrom("Mobile");
					}

					instanceLog.setSubmittedFrom("Mobile Application");

					sfLogRepo.save(instanceLog);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(
							"Previous inspection Documents & Standard Forms Availability observation saved successfully");
				} else {
					response.setResponseCode(HttpStatus.FORBIDDEN.value());
					response.setResponseDesc(auth.getLoginId() + " can not submit the previous inspection.");
					return response;
				}
			}

			/* ==========================Section Fourth============================= */

			if (req.getSactionName().trim().equals("ValidateTrainerAttendance")) {

				TrainerAttendanceInspection instance = trainerRepo.getInstanceById(req.getPreviousInspectionId(),
						req.getTrainerCode());

				String instLevel = instance.getLevelCd() != null ? instance.getLevelCd().trim() : "";

				if ("2".equals(reqLevel) || instLevel.equals(reqLevel)) {

					if (req.getQuestionId() == 1) {
						instance.setTrainerAttendanceMatch(answer);
						instance.setTrainerAttendanceMatchRemark(remark);
					}
					if (req.getQuestionId() == 2) {
						instance.setTrainerCounsellingArranged(answer);
						instance.setTrainerCounsellingArrangedRemark(remark);
					}
					if (req.getQuestionId() == 3) {
						instance.setTrainerEntryExitAclp(answer);
						instance.setTrainerEntryExitAclpRemark(remark);
					}
					if (req.getQuestionId() == 4) {
						instance.setReplacementArrangement(answer);
						instance.setReplacementArrangementRemark(remark);
					}

					trainerRepo.save(instance);

					TrainerAttendanceLog instanceLog = trainerLogRepo.getInstanceByIds(inspectionId, trainerCode,
							questionId);
					instanceLog.setQuestionId(questionId);
					instanceLog.setAnswer(answer);
					instanceLog.setRemark(remark);
					instanceLog.setUpdatedOn(currentTimestamp);
					instanceLog.setUpdatedBy(auth.getLoginId());
					
					if ("13".equals(reqLevel)){
						instanceLog.setQteamClosedBy(auth.getLoginId());
					}else {
						instanceLog.setSrlmClosedBy(auth.getLoginId());
					}
					
					if (answer.trim().equals("No")) {
						instanceLog.setInspectionStatus("OP");
					} else {
						instanceLog.setInspectionStatus("SS");
						instanceLog.setAdvisoryClosedFrom("Mobile");
					}

					instanceLog.setSubmittedFrom("Mobile Application");

					trainerLogRepo.save(instanceLog);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(
							"Previous inspection Validate Trainer Attendance observation saved successfully");

				} else {
					response.setResponseCode(HttpStatus.FORBIDDEN.value());
					response.setResponseDesc(auth.getLoginId() + " can not submit the previous inspection.");
					return response;
				}
			}

			/* ==========================Section Fifth============================= */

			if (req.getSactionName().trim().equals("TrainingQuality")) {

				TrainerClassObservationInspection instance = classRepo.getInstanceById(req.getPreviousInspectionId(),
						req.getTrainerCode());

				String instLevel = instance.getLevelCd() != null ? instance.getLevelCd().trim() : "";

				if ("2".equals(reqLevel) || instLevel.equals(reqLevel)) {

					if (req.getQuestionId() == 1) {
						instance.setTrainerFacingClass(answer);
						instance.setTrainerFacingClassRemark(remark);
					}
					if (req.getQuestionId() == 2) {
						instance.setTrainerAddressingCandidates(answer);
						instance.setTrainerAddressingCandidatesRemark(remark);
					}
					if (req.getQuestionId() == 3) {
						instance.setSessionAsPerLessonPlan(answer);
						instance.setSessionAsPerLessonPlanRemark(remark);
					}
					if (req.getQuestionId() == 4) {
						instance.setMaintainsClassDiscipline(answer);
						instance.setMaintainsClassDisciplineRemark(remark);
					}
					if (req.getQuestionId() == 5) {
						instance.setTrainerConfidentCommunication(answer);
						instance.setTrainerConfidentCommunicationRemark(remark);
					}
					if (req.getQuestionId() == 6) {
						instance.setTrainerWithoutMaterialRef(answer);
						instance.setTrainerWithoutMaterialRefRemark(remark);
					}
					if (req.getQuestionId() == 7) {
						instance.setUsesAudiovisualAids(answer);
						instance.setUsesAudiovisualAidsRemark(remark);
					}
					if (req.getQuestionId() == 8) {
						instance.setSessionInteractive(answer);
						instance.setSessionInteractiveRemark(remark);
					}
					if (req.getQuestionId() == 9) {
						instance.setEncouragesCandidateQuestions(answer);
						instance.setEncouragesCandidateQuestionsRemark(remark);
					}
					if (req.getQuestionId() == 10) {
						instance.setAnswersQueriesClearly(answer);
						instance.setAnswersQueriesClearlyRemark(remark);
					}
					if (req.getQuestionId() == 11) {
						instance.setUsesExamplesMethods(answer);
						instance.setUsesExamplesMethodsRemark(remark);
					}
					if (req.getQuestionId() == 12) {
						instance.setInternalAssessmentOnSchedule(answer);
						instance.setInternalAssessmentOnScheduleRemark(remark);
					}
					if (req.getQuestionId() == 13) {
						instance.setEvaluatesPerformanceFeedback(answer);
						instance.setEvaluatesPerformanceFeedbackRemark(remark);
					}
					if (req.getQuestionId() == 14) {
						instance.setGuidesJobReadiness(answer);
						instance.setGuidesJobReadinessRemark(remark);
					}

					instance.setUpdatedBy(auth.getLoginId());
					instance.setUpdatedOn(currentTimestamp);

					classRepo.save(instance);

					TrainerClassObservationLog instanceLog = classLogRepo.getInstanceByIds(inspectionId, trainerCode,
							questionId);
					instanceLog.setQuestionId(questionId);
					instanceLog.setAnswer(answer);
					instanceLog.setRemark(remark);
					instanceLog.setUpdatedOn(currentTimestamp);
					instanceLog.setUpdatedBy(auth.getLoginId());
					
					if ("13".equals(reqLevel)){
						instanceLog.setQteamClosedBy(auth.getLoginId());
					}else {
						instanceLog.setSrlmClosedBy(auth.getLoginId());
					}
					
					if (answer.trim().equals("No")) {
						instanceLog.setInspectionStatus("OP");
					} else {
						instanceLog.setInspectionStatus("SS");
						instanceLog.setAdvisoryClosedFrom("Mobile");
					}

					instanceLog.setSubmittedFrom("Mobile Application");

					classLogRepo.save(instanceLog);

					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc("Previous inspection Training Quality observation saved successfully");
				} else {
					response.setResponseCode(HttpStatus.FORBIDDEN.value());
					response.setResponseDesc(auth.getLoginId() + " can not submit the previous inspection.");
					return response;
				}
			} else {
				response.setResponseCode(HttpStatus.NO_CONTENT.value());
				response.setResponseDesc("Previous inspection details not saved..");
			}

		} catch (Exception e) {

			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");

		}

		return response;
	}

	@Transactional
	public Response<Map<String, Object>> finalSubmitForInspection(Request req) {

		Response<Map<String, Object>> response = new Response<>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		LocalDate inspectiondate = LocalDate.now();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());

			if (!appStatusFlag) {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
				return response;
			}
			DueDiligenceUInspectionEntity entity = inspectRepo.getReferenceById((long) req.getInspectionId());

			if (entity != null) {

				int trainerCount = trainerRepo.getTrainerCount(req.getTrainingCenterId());

				// =============================================Previous Batch Data
				// Verification==============================

				boolean PreviousBatchDataInspection = batchInspectionRepo
						.checkPreviousBatchDataInspectionInstance(req.getInspectionId(), auth.getOrgId());

				if (!PreviousBatchDataInspection) {
					response.setResponseCode(HttpStatus.NO_CONTENT.value());
					response.setResponseDesc(
							"Please save all details for all candidates Of Previous Batch Data Verification");
					return response;
				} else {
					List<Object[]> PreviousBatchDataInspectionList = batchInspectionLogRepo
							.getPreviousBatchDataInspectionList(req.getInspectionId());
					if (PreviousBatchDataInspectionList != null && !PreviousBatchDataInspectionList.isEmpty()) {

						for (Object[] obj : PreviousBatchDataInspectionList) {

							int inspectionId = obj[1] != null ? ((Number) obj[1]).intValue() : null;
							int batchId = obj[2] != null ? ((Number) obj[2]).intValue() : null;
							String candidateId = obj[3] != null ? obj[3].toString() : null;
							String answer = (String) obj[5] != null ? obj[5].toString() : null;
							int questionId = obj[4] != null ? ((Number) obj[4]).intValue() : null;
							PreviousBatchCandidateDataInspectionLog instance = batchInspectionLogRepo
									.getInstanceByIds(inspectionId, batchId, candidateId, questionId);

							if (instance == null) {
								PreviousBatchCandidateDataInspectionLog object = new PreviousBatchCandidateDataInspectionLog();

								object.setPreviousBatchCandidateId(
										obj[0] != null ? ((Number) obj[0]).intValue() : null);
								object.setInspectionId(inspectionId);
								object.setBatchId(batchId);
								object.setCandidateId(candidateId);
								object.setQuestionId(questionId);
								object.setAnswer(answer);
								object.setRemark(obj[6] != null ? obj[6].toString() : null);
								object.setLevelCd(obj[7] != null ? obj[7].toString() : null);
								object.setOrgId(obj[8] != null ? obj[8].toString() : null);
								object.setHrId(obj[9] != null ? ((Number) obj[9]).intValue() : null);
								object.setEntityCode(obj[10] != null ? obj[10].toString() : null);
								object.setCreatedOn(currentTimestamp);
								object.setCreatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									object.setInspectionStatus("OP");
								} else {
									object.setInspectionStatus("SS");
								}

								object.setSubmittedFrom("Mobile Application");

								candidatelogRepo.save(object);

							} else {

								instance.setQuestionId(questionId);
								instance.setAnswer(answer);
								instance.setRemark(obj[6] != null ? obj[6].toString() : null);
								instance.setUpdatedOn(currentTimestamp);
								instance.setUpdatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									instance.setInspectionStatus("OP");
								} else {
									instance.setInspectionStatus("SS");
								}

								instance.setSubmittedFrom("Mobile Application");

								candidatelogRepo.save(instance);
							}

						}

					}
				}

				// =============================================Training
				// Quality==============================

				boolean TrainerClassObservation = classRepo.checkTrainerClassObservation(trainerCount,
						req.getInspectionId(), auth.getOrgId());

				if (!TrainerClassObservation) {
					response.setResponseCode(HttpStatus.NO_CONTENT.value());
					response.setResponseDesc("Please Save All Details Of Training Quality");
					return response;
				} else {
					List<Object[]> TrainerClassObservationList = classLogRepo
							.getTrainerClassObservationList(req.getInspectionId());

					if (TrainerClassObservationList != null && !TrainerClassObservationList.isEmpty()) {

						for (Object[] obj : TrainerClassObservationList) {

							String answer = (String) obj[4] != null ? obj[4].toString() : null;
							int inspectionId = obj[1] != null ? ((Number) obj[1]).intValue() : null;
							int trainerCode = obj[2] != null ? ((Number) obj[2]).intValue() : null;
							int questionId = obj[3] != null ? ((Number) obj[3]).intValue() : null;

							TrainerClassObservationLog instance = classLogRepo.getInstanceByIds(inspectionId,
									trainerCode, questionId);

							if (instance == null) {
								TrainerClassObservationLog object = new TrainerClassObservationLog();
								object.setTrainerClassObservationId(
										obj[0] != null ? ((Number) obj[0]).intValue() : null);
								object.setInspectionId(inspectionId);
								object.setTrainerCode(trainerCode);
								object.setQuestionId(questionId);
								object.setAnswer(answer);
								object.setRemark(obj[5] != null ? obj[5].toString() : null);
								object.setLevelCd(obj[6] != null ? obj[6].toString() : null);
								object.setOrgId(obj[7] != null ? obj[7].toString() : null);
								object.setHrId(obj[8] != null ? ((Number) obj[8]).intValue() : null);
								object.setEntityCode(obj[9] != null ? obj[9].toString() : null);
								object.setCreatedOn(currentTimestamp);
								object.setCreatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									object.setInspectionStatus("OP");
								} else {
									object.setInspectionStatus("SS");
								}

								object.setSubmittedFrom("Mobile Application");

								classLogRepo.save(object);
							} else {

								instance.setQuestionId(questionId);
								instance.setAnswer(answer);
								instance.setRemark(obj[5] != null ? obj[5].toString() : null);
								instance.setUpdatedOn(currentTimestamp);
								instance.setUpdatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									instance.setInspectionStatus("OP");
								} else {
									instance.setInspectionStatus("SS");
								}

								instance.setSubmittedFrom("Mobile Application");

								classLogRepo.save(instance);
							}

						}

					}
				}

				// =============================================Documents & Standard Forms
				// Availability==============================

				boolean DocumentsStandardFormsAvailability = sfRepo
						.checkDocumentsStandardFormsAvailability(req.getInspectionId(), auth.getOrgId());

				if (!DocumentsStandardFormsAvailability) {
					response.setResponseCode(HttpStatus.NO_CONTENT.value());
					response.setResponseDesc("Please Save All Details Of Documents & Standard Forms Availability");
					return response;
				} else {
					List<Object[]> StandardFormsAvailabilityList = sfLogRepo
							.getStandardFormsAvailabilityList(req.getInspectionId());

					if (StandardFormsAvailabilityList != null && !StandardFormsAvailabilityList.isEmpty()) {

						for (Object[] obj : StandardFormsAvailabilityList) {

							String answer = (String) obj[3] != null ? obj[3].toString() : null;
							int inspectionId = obj[1] != null ? ((Number) obj[1]).intValue() : null;
							int questionId = obj[2] != null ? ((Number) obj[2]).intValue() : null;
							StandardFormLog instance = sfLogRepo.getInstanceByIds(inspectionId, questionId);

							if (instance == null) {
								StandardFormLog object = new StandardFormLog();

								object.setStandardFormId(obj[0] != null ? ((Number) obj[0]).intValue() : null);
								object.setInspectionId(inspectionId);
								object.setQuestionId(questionId);
								object.setAnswer(answer);
								object.setRemark(obj[4] != null ? obj[4].toString() : null);
								object.setLevelCd(obj[5] != null ? obj[5].toString() : null);
								object.setOrgId(obj[6] != null ? obj[6].toString() : null);
								object.setHrId(obj[7] != null ? ((Number) obj[7]).intValue() : null);
								object.setEntityCode(obj[8] != null ? obj[8].toString() : null);
								object.setCreatedOn(currentTimestamp);
								object.setCreatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									object.setInspectionStatus("OP");
								} else {
									object.setInspectionStatus("SS");
								}

								object.setSubmittedFrom("Mobile Application");

								sfLogRepo.save(object);
							} else {

								instance.setQuestionId(questionId);
								instance.setAnswer(answer);
								instance.setRemark(obj[4] != null ? obj[4].toString() : null);
								instance.setUpdatedOn(currentTimestamp);
								instance.setUpdatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									instance.setInspectionStatus("OP");
								} else {
									instance.setInspectionStatus("SS");
								}

								instance.setSubmittedFrom("Mobile Application");

								sfLogRepo.save(instance);
							}

						}

					}
				}

				// =============================================Trainers Validate
				// Attendance==============================

				boolean TrainerAttendance = trainerRepo.checkTrainerAttendance(trainerCount, req.getInspectionId(),
						auth.getOrgId());
				if (!TrainerAttendance) {
					response.setResponseCode(HttpStatus.NO_CONTENT.value());
					response.setResponseDesc("Please Save All Details Of Trainers Validate Attendance");
					return response;
				} else {
					List<Object[]> TrainerAttendanceList = trainerLogRepo
							.getTrainerAttendanceList(req.getInspectionId());

					if (TrainerAttendanceList != null && !TrainerAttendanceList.isEmpty()) {

						for (Object[] obj : TrainerAttendanceList) {
							String answer = (String) obj[4] != null ? obj[4].toString() : null;
							int inspectionId = obj[1] != null ? ((Number) obj[1]).intValue() : null;
							int trainerCode = obj[2] != null ? ((Number) obj[2]).intValue() : null;
							int questionId = obj[3] != null ? ((Number) obj[3]).intValue() : null;

							TrainerAttendanceLog instance = trainerLogRepo.getInstanceByIds(inspectionId, trainerCode,
									questionId);

							if (instance == null) {
								TrainerAttendanceLog object = new TrainerAttendanceLog();

								object.setTrainerAttendanceId(obj[0] != null ? ((Number) obj[0]).intValue() : null);
								object.setInspectionId(inspectionId);
								object.setTrainerCode(trainerCode);
								object.setQuestionId(questionId);
								object.setAnswer(answer);
								object.setRemark(obj[5] != null ? obj[5].toString() : null);
								object.setLevelCd(obj[6] != null ? obj[6].toString() : null);
								object.setOrgId(obj[7] != null ? obj[7].toString() : null);
								object.setHrId(obj[8] != null ? ((Number) obj[8]).intValue() : null);
								object.setEntityCode(obj[9] != null ? obj[9].toString() : null);
								object.setCreatedOn(currentTimestamp);
								object.setCreatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									object.setInspectionStatus("OP");
								} else {
									object.setInspectionStatus("SS");
								}

								object.setSubmittedFrom("Mobile Application");

								trainerLogRepo.save(object);
							} else {
								instance.setQuestionId(questionId);
								instance.setAnswer(answer);
								instance.setRemark(obj[5] != null ? obj[5].toString() : null);
								instance.setUpdatedOn(currentTimestamp);
								instance.setUpdatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									instance.setInspectionStatus("OP");
								} else {
									instance.setInspectionStatus("SS");
								}

								instance.setSubmittedFrom("Mobile Application");

								trainerLogRepo.save(instance);
							}

						}

					}
				}

				// =============================================Basic Records
				// Verification==============================

				boolean CandidateRecordVerification = recordRepo.checkCandidateRecordVerification(req.getInspectionId(),
						auth.getOrgId());
				if (!CandidateRecordVerification) {
					response.setResponseCode(HttpStatus.NO_CONTENT.value());
					response.setResponseDesc(
							"Please save all details for all candidates Of Basic Records Verification");
					return response;
				} else {
					List<Object[]> CandidateRecordVerificationList = recordLogRepo
							.getCandidateRecordVerificationList(req.getInspectionId());

					if (CandidateRecordVerificationList != null && !CandidateRecordVerificationList.isEmpty()) {

						for (Object[] obj : CandidateRecordVerificationList) {

							int inspectionId = obj[1] != null ? ((Number) obj[1]).intValue() : null;
							int batchId = obj[2] != null ? ((Number) obj[2]).intValue() : null;
							String candidateId = obj[3] != null ? obj[3].toString() : null;
							String answer = (String) obj[5] != null ? obj[5].toString() : null;
							int questionId = obj[4] != null ? ((Number) obj[4]).intValue() : null;

							CandidateRecordVerificationLog instance = recordLogRepo.getInstanceByIds(inspectionId,
									batchId, candidateId, questionId);

							if (instance == null) {
								CandidateRecordVerificationLog object = new CandidateRecordVerificationLog();

								object.setCandidateRecordId(obj[0] != null ? ((Number) obj[0]).intValue() : null);
								object.setInspectionId(inspectionId);
								object.setBatchId(batchId);
								object.setCandidateId(candidateId);
								object.setQuestionId(questionId);
								object.setAnswer(answer);
								object.setRemark(obj[6] != null ? obj[6].toString() : null);
								object.setLevelCd(obj[7] != null ? obj[7].toString() : null);
								object.setOrgId(obj[8] != null ? obj[8].toString() : null);
								object.setHrId(obj[9] != null ? ((Number) obj[9]).intValue() : null);
								object.setEntityCode(obj[10] != null ? obj[10].toString() : null);
								object.setCreatedOn(currentTimestamp);
								object.setCreatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									object.setInspectionStatus("OP");
								} else {
									object.setInspectionStatus("SS");
								}

								object.setSubmittedFrom("Mobile Application");

								recordLogRepo.save(object);
							} else {
								instance.setQuestionId(questionId);
								instance.setAnswer(answer);
								instance.setRemark(obj[6] != null ? obj[6].toString() : null);
								instance.setUpdatedOn(currentTimestamp);
								instance.setUpdatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									instance.setInspectionStatus("OP");
								} else {
									instance.setInspectionStatus("SS");
								}

								instance.setSubmittedFrom("Mobile Application");

								recordLogRepo.save(instance);

							}

						}

					}

				}

				// =============================================Internal
				// Assessment==============================

				boolean CandidateAssessmentFlag = assessRepo.checkCandidateAssessmentFlag(req.getInspectionId(),
						auth.getOrgId());
				if (!CandidateAssessmentFlag) {
					response.setResponseCode(HttpStatus.NO_CONTENT.value());
					response.setResponseDesc("Please save all details for all candidates Of Assessment");
					return response;
				} else {
					List<Object[]> CandidateAssessmentList = assessLogRepo
							.getCandidateAssessmentList(req.getInspectionId());

					if (CandidateAssessmentList != null && !CandidateAssessmentList.isEmpty()) {

						for (Object[] obj : CandidateAssessmentList) {

							int inspectionId = obj[1] != null ? ((Number) obj[1]).intValue() : null;
							int batchId = obj[2] != null ? ((Number) obj[2]).intValue() : null;
							String candidateId = obj[3] != null ? obj[3].toString() : null;
							String answer = (String) obj[5] != null ? obj[5].toString() : null;
							int questionId = obj[4] != null ? ((Number) obj[4]).intValue() : null;

							BatchCandidateAssessmentVerificationLog instance = assessLogRepo
									.getInstanceByIds(inspectionId, batchId, candidateId, questionId);

							if (instance == null) {
								BatchCandidateAssessmentVerificationLog object = new BatchCandidateAssessmentVerificationLog();
								object.setCandidateAssessmentId(obj[0] != null ? ((Number) obj[0]).intValue() : null);
								object.setInspectionId(inspectionId);
								object.setBatchId(batchId);
								object.setCandidateId(candidateId);
								object.setQuestionId(questionId);
								object.setAnswer(answer);
								object.setRemark(obj[6] != null ? obj[6].toString() : null);
								object.setLevelCd(obj[7] != null ? obj[7].toString() : null);
								object.setOrgId(obj[8] != null ? obj[8].toString() : null);
								object.setHrId(obj[9] != null ? ((Number) obj[9]).intValue() : null);
								object.setEntityCode(obj[10] != null ? obj[10].toString() : null);
								object.setCreatedOn(currentTimestamp);
								object.setCreatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									object.setInspectionStatus("OP");
								} else {
									object.setInspectionStatus("SS");
								}

								object.setSubmittedFrom("Mobile Application");

								assessLogRepo.save(object);
							} else {
								instance.setQuestionId(questionId);
								instance.setAnswer(answer);
								instance.setRemark(obj[6] != null ? obj[6].toString() : null);
								instance.setUpdatedOn(currentTimestamp);
								instance.setUpdatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									instance.setInspectionStatus("OP");
								} else {
									instance.setInspectionStatus("SS");
								}

								instance.setSubmittedFrom("Mobile Application");

								assessLogRepo.save(instance);
							}

						}

					}

				}

				// =============================================Candidates Validate
				// Attendance==============================

				boolean CandidateAttendanceFlag = attendRepo.checkCandidateAttendanceFlag(req.getInspectionId(),
						auth.getOrgId());
				if (!CandidateAttendanceFlag) {
					response.setResponseCode(HttpStatus.NO_CONTENT.value());
					response.setResponseDesc("Please save all details for all Candidates Validate Attendance");
					return response;
				} else {
					List<Object[]> CandidateAttendanceList = attendLogRepo
							.getCandidateAttendanceList(req.getInspectionId());

					if (CandidateAttendanceList != null && !CandidateAttendanceList.isEmpty()) {

						for (Object[] obj : CandidateAttendanceList) {
							int inspectionId = obj[1] != null ? ((Number) obj[1]).intValue() : null;
							int batchId = obj[2] != null ? ((Number) obj[2]).intValue() : null;
							String candidateId = obj[3] != null ? obj[3].toString() : null;
							String answer = (String) obj[5] != null ? obj[5].toString() : null;
							int questionId = obj[4] != null ? ((Number) obj[4]).intValue() : null;

							BatchCandidateAttendanceVerificationLog instance = attendLogRepo
									.getInstanceByIds(inspectionId, batchId, candidateId, questionId);

							if (instance == null) {
								BatchCandidateAttendanceVerificationLog object = new BatchCandidateAttendanceVerificationLog();

								object.setCandidateAttendanceId(obj[0] != null ? ((Number) obj[0]).intValue() : null);
								object.setInspectionId(inspectionId);
								object.setBatchId(batchId);
								object.setCandidateId(candidateId);
								object.setQuestionId(questionId);
								object.setAnswer(answer);
								object.setRemark(obj[6] != null ? obj[6].toString() : null);
								object.setLevelCd(obj[7] != null ? obj[7].toString() : null);
								object.setOrgId(obj[8] != null ? obj[8].toString() : null);
								object.setHrId(obj[9] != null ? ((Number) obj[9]).intValue() : null);
								object.setEntityCode(obj[10] != null ? obj[10].toString() : null);
								object.setCreatedOn(currentTimestamp);
								object.setCreatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									object.setInspectionStatus("OP");
								} else {
									object.setInspectionStatus("SS");
								}

								object.setSubmittedFrom("Mobile Application");

								attendLogRepo.save(object);
							} else {
								instance.setQuestionId(questionId);
								instance.setAnswer(answer);
								instance.setRemark(obj[6] != null ? obj[6].toString() : null);
								instance.setUpdatedOn(currentTimestamp);
								instance.setUpdatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									instance.setInspectionStatus("OP");
								} else {
									instance.setInspectionStatus("SS");
								}

								instance.setSubmittedFrom("Mobile Application");

								attendLogRepo.save(instance);
							}

						}

					}

				}

				// =============================================Residential Facility
				// Verification==============================

				String trainingCenterType = rfvRepo.getTrainingCenterRfType(req.getTrainingCenterId());
				if (trainingCenterType.trim().equals("Residential")) {
					boolean ResidentialFacilityFlag = rfvRepo.checkResidentialFacilityFlag(req.getInspectionId(),
							auth.getOrgId());
					if (!ResidentialFacilityFlag) {
						response.setResponseCode(HttpStatus.NO_CONTENT.value());
						response.setResponseDesc(
								"Please save all details for all Candidates Residential Facility Verification");
						return response;
					} else {
						List<Object[]> CandidatetrainingCenterList = rfvLogRepo
								.getCandidatetrainingCenterList(req.getInspectionId());

						if (CandidatetrainingCenterList != null && !CandidatetrainingCenterList.isEmpty()) {

							for (Object[] obj : CandidatetrainingCenterList) {

								int inspectionId = obj[1] != null ? ((Number) obj[1]).intValue() : null;
								int batchId = obj[2] != null ? ((Number) obj[2]).intValue() : null;
								String candidateId = obj[3] != null ? obj[3].toString() : null;
								String answer = (String) obj[5] != null ? obj[5].toString() : null;
								int questionId = obj[4] != null ? ((Number) obj[4]).intValue() : null;
								ResidentialFacilityVerificationLog instance = rfvLogRepo.getInstanceByIds(inspectionId,
										batchId, candidateId, questionId);

								if (instance == null) {
									ResidentialFacilityVerificationLog object = new ResidentialFacilityVerificationLog();

									object.setResidentialFacilityId(
											obj[0] != null ? ((Number) obj[0]).intValue() : null);
									object.setInspectionId(inspectionId);
									object.setBatchId(batchId);
									object.setCandidateId(candidateId);
									object.setQuestionId(questionId);
									object.setAnswer(answer);
									object.setRemark(obj[6] != null ? obj[6].toString() : null);
									object.setLevelCd(obj[7] != null ? obj[7].toString() : null);
									object.setOrgId(obj[8] != null ? obj[8].toString() : null);
									object.setHrId(obj[9] != null ? ((Number) obj[9]).intValue() : null);
									object.setEntityCode(obj[10] != null ? obj[10].toString() : null);
									object.setCreatedOn(currentTimestamp);
									object.setCreatedBy(auth.getLoginId());
									if (answer.trim().equals("No")) {
										object.setInspectionStatus("OP");
									} else {
										object.setInspectionStatus("SS");
									}

									object.setSubmittedFrom("Mobile Application");

									rfvLogRepo.save(object);
								} else {
									instance.setQuestionId(questionId);
									instance.setAnswer(answer);
									instance.setRemark(obj[6] != null ? obj[6].toString() : null);
									instance.setUpdatedOn(currentTimestamp);
									instance.setUpdatedBy(auth.getLoginId());
									if (answer.trim().equals("No")) {
										instance.setInspectionStatus("OP");
									} else {
										instance.setInspectionStatus("SS");
									}

									instance.setSubmittedFrom("Mobile Application");

									rfvLogRepo.save(instance);
								}

							}

						}

					}
				}

				// =============================================Distribution of
				// Teaching-Learning Material==============================

				boolean DistributedTeachingLearningMaterialFlag = materialRepo
						.checkDistributedTeachingLearningMaterialFlag(req.getInspectionId(), auth.getOrgId());
				if (!DistributedTeachingLearningMaterialFlag) {
					response.setResponseCode(HttpStatus.NO_CONTENT.value());
					response.setResponseDesc(
							"Please save all details for all Candidates Distribution of Teaching-Learning Material");
					return response;
				} else {
					List<Object[]> DistributedTeachingLearningMaterialList = materialLogRepo
							.getDistributedTeachingLearningMaterialList(req.getInspectionId());

					if (DistributedTeachingLearningMaterialList != null
							&& !DistributedTeachingLearningMaterialList.isEmpty()) {

						for (Object[] obj : DistributedTeachingLearningMaterialList) {

							int inspectionId = obj[1] != null ? ((Number) obj[1]).intValue() : null;
							int batchId = obj[2] != null ? ((Number) obj[2]).intValue() : null;
							String candidateId = obj[3] != null ? obj[3].toString() : null;
							String answer = (String) obj[5] != null ? obj[5].toString() : null;
							int questionId = obj[4] != null ? ((Number) obj[4]).intValue() : null;
							LearningMaterialVerificationLog instance = materialLogRepo.getInstanceByIds(inspectionId,
									batchId, candidateId, questionId);

							if (instance == null) {
								LearningMaterialVerificationLog object = new LearningMaterialVerificationLog();

								object.setLearningMaterialId(obj[0] != null ? ((Number) obj[0]).intValue() : null);
								object.setInspectionId(inspectionId);
								object.setBatchId(batchId);
								object.setCandidateId(candidateId);
								object.setQuestionId(questionId);
								object.setAnswer(answer);
								object.setRemark(obj[6] != null ? obj[6].toString() : null);
								object.setLevelCd(obj[7] != null ? obj[7].toString() : null);
								object.setOrgId(obj[8] != null ? obj[8].toString() : null);
								object.setHrId(obj[9] != null ? ((Number) obj[9]).intValue() : null);
								object.setEntityCode(obj[10] != null ? obj[10].toString() : null);
								object.setCreatedOn(currentTimestamp);
								object.setCreatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									object.setInspectionStatus("OP");
								} else {
									object.setInspectionStatus("SS");
								}

								object.setSubmittedFrom("Mobile Application");

								materialLogRepo.save(object);
							} else {
								instance.setQuestionId(questionId);
								instance.setAnswer(answer);
								instance.setRemark(obj[6] != null ? obj[6].toString() : null);
								instance.setUpdatedOn(currentTimestamp);
								instance.setUpdatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									instance.setInspectionStatus("OP");
								} else {
									instance.setInspectionStatus("SS");
								}

								instance.setSubmittedFrom("Mobile Application");

								materialLogRepo.save(instance);
							}

						}

					}

				}

				// =============================================Candidates Entitlements
				// Distribution==============================

				boolean CandidateEntitlementsDistributionFlag = entitleRepo
						.checkCandidateEntitlementsDistributionFlag(req.getInspectionId(), auth.getOrgId());
				if (!CandidateEntitlementsDistributionFlag) {
					response.setResponseCode(HttpStatus.NO_CONTENT.value());
					response.setResponseDesc("Please save all details for all Candidates Entitlements Distribution");
					return response;
				} else {
					List<Object[]> CandidateEntitlementsDistributionList = entitleLogRepo
							.getCandidateEntitlementsDistributionList(req.getInspectionId());

					if (CandidateEntitlementsDistributionList != null
							&& !CandidateEntitlementsDistributionList.isEmpty()) {

						for (Object[] obj : CandidateEntitlementsDistributionList) {

							int inspectionId = obj[1] != null ? ((Number) obj[1]).intValue() : null;
							int batchId = obj[2] != null ? ((Number) obj[2]).intValue() : null;
							String candidateId = obj[3] != null ? obj[3].toString() : null;
							String answer = (String) obj[5] != null ? obj[5].toString() : null;
							int questionId = obj[4] != null ? ((Number) obj[4]).intValue() : null;
							CandidateEntitlementsDistributionLog instance = entitleLogRepo
									.getInstanceByIds(inspectionId, batchId, candidateId, questionId);

							if (instance == null) {
								CandidateEntitlementsDistributionLog object = new CandidateEntitlementsDistributionLog();

								object.setEntitlementsDistributionId(
										obj[0] != null ? ((Number) obj[0]).intValue() : null);
								object.setInspectionId(inspectionId);
								object.setBatchId(batchId);
								object.setCandidateId(candidateId);
								object.setQuestionId(questionId);
								object.setAnswer(answer);
								object.setRemark(obj[6] != null ? obj[6].toString() : null);
								object.setLevelCd(obj[7] != null ? obj[7].toString() : null);
								object.setOrgId(obj[8] != null ? obj[8].toString() : null);
								object.setHrId(obj[9] != null ? ((Number) obj[9]).intValue() : null);
								object.setEntityCode(obj[10] != null ? obj[10].toString() : null);
								object.setCreatedOn(currentTimestamp);
								object.setCreatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									object.setInspectionStatus("OP");
								} else {
									object.setInspectionStatus("SS");
								}

								object.setSubmittedFrom("Mobile Application");

								entitleLogRepo.save(object);
							} else {
								instance.setQuestionId(questionId);
								instance.setAnswer(answer);
								instance.setRemark(obj[6] != null ? obj[6].toString() : null);
								instance.setUpdatedOn(currentTimestamp);
								instance.setUpdatedBy(auth.getLoginId());
								if (answer.trim().equals("No")) {
									instance.setInspectionStatus("OP");
								} else {
									instance.setInspectionStatus("SS");
								}

								instance.setSubmittedFrom("Mobile Application");

								entitleLogRepo.save(instance);

							}

						}

					}

				}

				DueDiligenceInspectionFinalSubmission instance = finalRepo.getInstanceById(req.getInspectionId(),
						req.getTrainingCenterId());
				
				int totalAdvisoryRaised = finalRepo.getTotalAdvisoryRaised(req.getInspectionId());

				if (instance == null) {
					instance = new DueDiligenceInspectionFinalSubmission();
					instance.setInspectionId(req.getInspectionId());
					instance.setTrainingCenterId(req.getTrainingCenterId());
					instance.setOrgId(auth.getOrgId());
					instance.setHrId(Integer.parseInt(auth.getHrId()));
					instance.setTotalAdvisoryRaised(totalAdvisoryRaised);
					instance.setEntityCode(auth.getEntityCode());
					instance.setLevelCd(auth.getLevelCd());
					instance.setCreatedBy(auth.getLoginId());
					instance.setCreatedOn(currentTimestamp);

				} else {
					instance.setUpdatedBy(auth.getLoginId());
					instance.setUpdatedOn(currentTimestamp);

				}

				entity.setInspectionStatus("C");
				inspectRepo.save(entity);
				instance.setInspectedBy(auth.getLoginId());
				instance.setFinalRemark(req.getFinalRemark());
				instance.setInspectionDate(inspectiondate);
				finalRepo.save(instance);
				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc("Inspection details saved successfully...");
			} else {
				response.setResponseCode(HttpStatus.NO_CONTENT.value());
				response.setResponseDesc("Inspection details not saved...");
			}

		} catch (Exception e) {

			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");

		}

		return response;
	}
}
