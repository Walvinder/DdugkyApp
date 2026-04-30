package com.ddugky.fieldVerification;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.ddugky.SecurtiyConfig.JwtHelper.LoginVo;
import com.ddugky.fieldVarification.entity.AttachmentItem;
import com.ddugky.fieldVarification.entity.CaptiveEmpanelmentRepository;
import com.ddugky.fieldVarification.entity.CaptiveEmpanelmentVerificationBean;
import com.ddugky.fieldVarification.entity.CaptiveEmpanelmentVerificationEntity;
import com.ddugky.fieldVarification.entity.CaptiveEmpanelmentVerificationRepository;
import com.ddugky.fieldVarification.entity.RemarkItem;
import com.ddugky.helper.MyConstants;
import com.ddugky.helper.Request;
import com.ddugky.helper.Response;
import com.ddugky.login.LoginRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/*
 * Code updated by Neelamadhaba 
 */
@Service
public class FieldVerificationServiceImpl implements FieldVerificationService{

	@Autowired
	LoginRepository logrepo;

	@Autowired
	CaptiveEmpanelmentRepository captiveEmpanelmentRepository;

	@Autowired
	CaptiveEmpanelmentVerificationRepository captiveEmpanelmentVarificationRepository;



	/**
	 * Helper method for Base64 encoding using your existing MyConstants.getImageAsBase64()
	 */
	private String getBase64File(String basePath, Object fileNameObj) {
		if (fileNameObj == null) return null;
		String fileName = fileNameObj.toString();
		if (fileName.trim().isEmpty()) return null;

		String fullPath = basePath + File.separator + fileName;
		return MyConstants.getImageAsBase64(fullPath);
	}

	@Override
	public Response<Map<String, Object>> getCaptiveEmpanelmentPiaList(Request req, HttpServletRequest request,
			HttpServletResponse res) {

		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String appVersion = req.getAppVersion();
		String loginId = req.getLoginId();
		List<Object[]> captiveEmpanelmentPiaList = null;

		try {
			System.out.println("Login Id ="+loginId + " && OrgId="+logvo.getOrgId() + " && LevelCd="+logvo.getLevelCd() );
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				captiveEmpanelmentPiaList = captiveEmpanelmentRepository.getCaptiveEmpanelmentPias();

				if (captiveEmpanelmentPiaList != null && captiveEmpanelmentPiaList.size() != 0) {
					wrappedList = captiveEmpanelmentPiaList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();

						String prnNo = (p[0] != null) ? (String) p[0] : "";
						String piaName = (p[1] != null) ? (String) p[1] : "";
						Integer captiveEmpanelmentId = (p[2] != null) ? (Integer) p[2] : 0;
						String captiveApplicationId = (p[3] != null) ? (String) p[3] : "";
						String stateName = (p[4] != null) ? (String) p[4] : "";
						String districtName = (p[5] != null) ? (String) p[5] : "";
						String address = (p[6] != null) ? (String) p[6] : "";

						String remarks = prnNo + "\n " + piaName + "\n " + captiveEmpanelmentId + "\n "
								+ captiveApplicationId + "\n " + stateName + "\n " + districtName + "\n " +address ;
						System.out.println("Remarks : " + remarks);

						map.put("prnNo", p[0]);
						map.put("piaName", p[1]);
						map.put("captiveEmpanelmentId", p[2]);
						map.put("captiveApplicationId", p[3]);
						map.put("stateName", p[4]);
						map.put("districtName", p[5]);
						map.put("address", p[6]);
						map.put("remarks", remarks);
						return map;
					}).collect(Collectors.toList());
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr + " For Captive Pia List");
				}
			}
			else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getCaptiveOrganizationDetails(Request req,
			HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String appVersion = req.getAppVersion();
		String loginId = req.getLoginId();
		Integer orgId = req.getCaptiveEmpanelmentId();
		String prnNo = req.getPrnNo();

		try {
			System.out.println("Login Id = " + loginId + " && OrgId=" + logvo.getOrgId() + " && LevelCd=" + logvo.getLevelCd());
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);

			if (!appStatusFlag) {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
				return response;
			}

			List<Object[]> orgDataList = captiveEmpanelmentRepository.fetchCaptiveOrganizationDetails(orgId, prnNo);

			if (orgDataList == null || orgDataList.isEmpty()) {
				response.setResponseCode(MyConstants.dataCodeErr);
				response.setResponseDesc(MyConstants.dataNameErr + " For Captive Organization Details" );
				return response;
			}

			Object[] obj = orgDataList.get(0);

			// --- Proof of Industry Existence ---
			Map<String, Object> proofOfIndustryExistence = new LinkedHashMap<>();
			String input = obj[0].toString(); 
			// Define formatter that matches your input
			DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.S");
			DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

			// Parse and reformat
			LocalDateTime dateTime = LocalDateTime.parse(input, inputFormatter);
			String formattedDate = dateTime.format(outputFormatter);
			proofOfIndustryExistence.put("dateOfIncorporation", formattedDate);


			// --- Industry Registration ---
			Map<String, Object> industryRegistration = new LinkedHashMap<>();
			industryRegistration.put("epfoNumber", obj[1]);
			industryRegistration.put("epfoAttachment",
					getBase64File(MyConstants.UPLOAD_CAPTIVE_EPFO, orgId + obj[2].toString()));

			industryRegistration.put("esicNumber", obj[3]);
			industryRegistration.put("esicAttachment",
					getBase64File(MyConstants.UPLOAD_CAPTIVE_ESIC, orgId + obj[4].toString()));

			industryRegistration.put("factoryRegistrationNumber",orgId + obj[5].toString());
			industryRegistration.put("factoryRegistrationAttachment",
					getBase64File(MyConstants.UPLOAD_CAPTIVE_FACTORY,orgId + obj[6].toString()));

			// --- EPFO Challan (single record) ---
			Map<String, Object> epfoChallan = new LinkedHashMap<>();
			epfoChallan.put("existingStaffRegisteredInEpfo",orgId + obj[7].toString());
			epfoChallan.put("epfoDocument",
					getBase64File(MyConstants.UPLOAD_CAPTIVE_EPFO,orgId + obj[8].toString()));

			// --- Tax Details ---
			Map<String, Object> taxDetails = new LinkedHashMap<>();
			taxDetails.put("gstNumber", obj[9]);
			taxDetails.put("tanNumber", obj[10]);
			taxDetails.put("tanAttachment",
					getBase64File(MyConstants.UPLOAD_CAPTIVE_TAN, obj[11].toString()));

			// --- Bank Details ---
			Map<String, Object> bankDetails = new LinkedHashMap<>();
			bankDetails.put("bankAccountNumber", obj[12]);
			bankDetails.put("bankName", obj[13]);
			bankDetails.put("ifscCode", obj[14]);
			bankDetails.put("bankLetterDocument",
					getBase64File(MyConstants.UPLOAD_CAPTIVE_BANK,orgId + obj[15].toString()));
			bankDetails.put("aadhaarLinked", true);
			bankDetails.put("panLinked", true);
			bankDetails.put("selfDeclarationDocument",
					getBase64File(MyConstants.UPLOAD_CAPTIVE_SELF_DECLARATION,orgId + obj[16].toString()));


			// --- Manpower Agency Check ---
			Map<String, Object> manpowerAgencyCheck = new LinkedHashMap<>();
			manpowerAgencyCheck.put("engagedInManpowerSupply", false);
			manpowerAgencyCheck.put("remarks", obj[17]);

			// --- Combine all sections ---
			Map<String, Object> organizationDetails = new LinkedHashMap<>();
			organizationDetails.put("proofOfIndustryExistence", proofOfIndustryExistence);
			organizationDetails.put("industryRegistration", industryRegistration);
			organizationDetails.put("epfoChallans", epfoChallan);
			organizationDetails.put("taxDetails", taxDetails);
			organizationDetails.put("bankDetails", bankDetails);
			organizationDetails.put("manpowerAgencyCheck", manpowerAgencyCheck);

			Map<String, Object> finalResponse = new HashMap<>();
			// finalResponse.put("loginId", loginId);
			// finalResponse.put("appVersion", appVersion);
			//finalResponse.put("imeiNo", imeiNo);
			// finalResponse.put("captiveEmpanelmentId", orgId);
			finalResponse.put("organizationDetails", organizationDetails);

			List<Map<String, Object>> wrappedList = new ArrayList<>();
			wrappedList.add(finalResponse);

			// ✅ Success response
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			response.setWrappedList(wrappedList);
			// response.setData(finalResponse);

		} catch (Exception e) {
			e.printStackTrace();
			response.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
			response.setResponseDesc("Error: " + e.getMessage());
		}

		return response;
	}



	@Override
	public Response<Map<String, Object>> getCaptiveFinancialDetails(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String appVersion = req.getAppVersion();
		String loginId = req.getLoginId();
		Integer orgId = req.getCaptiveEmpanelmentId();
		String prnNo = req.getPrnNo();

		try {
			System.out.println("Login Id = " + loginId + " && OrgId=" + logvo.getOrgId() + " && LevelCd=" + logvo.getLevelCd());
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);

			if (!appStatusFlag) {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
				return response;
			}

			// Fetch financial records for the organization
			List<Object[]> finList = captiveEmpanelmentRepository.fetchCaptiveFinancialDetails(orgId, prnNo);

			if (finList == null || finList.isEmpty()) {
				response.setResponseCode(MyConstants.dataCodeErr);
				response.setResponseDesc(MyConstants.dataNameErr + " For Captive Financial Details ");
				return response;
			}

			//Separate data into annual turnover and net worth lists
			List<Map<String, Object>> annualTurnoverList = new ArrayList<>();
			List<Map<String, Object>> netWorthList = new ArrayList<>();

			for (Object[] obj : finList) {
				String finYear = (obj[0] != null) ? obj[0].toString() : "";
				Double annualTurnOver = (obj[1] != null) ? Double.parseDouble(obj[1].toString()) : 0.0;
				Double netWorth = (obj[2] != null) ? Double.parseDouble(obj[2].toString()) : 0.0;
				String balanceSheetFile = (obj[3] != null) ? obj[3].toString() : "";
				String sfp18File = (obj[4] != null) ? obj[4].toString() : "";


				String balanceSheetDocument = MyConstants.getImageAsBase64(
						MyConstants.UPLOAD_CAPTIVE_FINANCE + File.separator + orgId + balanceSheetFile
						);
				String sfp18Document = MyConstants.getImageAsBase64(
						MyConstants.UPLOAD_CAPTIVE_FINANCE + File.separator + orgId + sfp18File
						);

				// --- Annual Turnover section ---
				Map<String, Object> turnover = new LinkedHashMap<>();
				turnover.put("year", finYear);
				turnover.put("turnoverAmount", annualTurnOver);
				turnover.put("balanceSheetAttachment", balanceSheetDocument);
				annualTurnoverList.add(turnover);

				// --- Net Worth (SFP18) section ---
				Map<String, Object> netWorthMap = new LinkedHashMap<>();
				netWorthMap.put("year", finYear);
				netWorthMap.put("turnoverAmount", netWorth);
				netWorthMap.put("sep18Attachment", sfp18Document);
				netWorthList.add(netWorthMap);
			}

			// ✅ Combine both lists into financialDetails
			Map<String, Object> financialDetails = new LinkedHashMap<>();
			financialDetails.put("annualTurnover", annualTurnoverList);
			financialDetails.put("netWorth", netWorthList);

			// ✅ Final wrapper for organizationDetails
			Map<String, Object> finalResponse = new HashMap<>();
			//finalResponse.put("loginId", loginId);
			//finalResponse.put("appVersion", appVersion);
			//finalResponse.put("imeiNo", imeiNo);
			//finalResponse.put("captiveEmpanelmentId", orgId);
			finalResponse.put("financialDetails", financialDetails);

			List<Map<String, Object>> wrappedList = new ArrayList<>();
			wrappedList.add(finalResponse);

			// ✅ Success Response
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			response.setWrappedList(wrappedList);
			// response.setData(finalResponse);

		} catch (Exception e) {
			e.printStackTrace();
			response.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
			response.setResponseDesc("Error: " + e.getMessage());
		}

		return response;
	}

	@Override
	public Response<Map<String, Object>> getCaptiveTrainingDetails(Request req, HttpServletRequest request,
			HttpServletResponse res) {

		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String appVersion = req.getAppVersion();
		String loginId = req.getLoginId();
		Integer orgId = req.getCaptiveEmpanelmentId();
		String prnNo = req.getPrnNo();

		try {
			System.out.println("Login Id = " + loginId + " && OrgId=" + logvo.getOrgId() + " && LevelCd=" + logvo.getLevelCd());
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);

			if (!appStatusFlag) {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
				return response;
			}

			Map<String, Object> trainingDetails = new LinkedHashMap<>();

			// -------------------------------
			// 1️⃣ Fetch Training Criteria
			// -------------------------------
			List<Object[]> criteriaList = captiveEmpanelmentRepository.fetchTrainingCriteria(orgId);
			
			if (criteriaList == null || criteriaList.isEmpty()) {
				response.setResponseCode(MyConstants.dataCodeErr);
				response.setResponseDesc(MyConstants.dataNameErr + " For Training Criteria");
				return response;
			}
			
			List<Map<String, Object>> trainingCriteriaList = new ArrayList<>();

			for (Object[] row : criteriaList) {
				Map<String, Object> record = new LinkedHashMap<>();
				record.put("year", row[0]);
				record.put("target_allocated", row[1]);
				record.put("target_achieved", row[2]);
				trainingCriteriaList.add(record);
			}

			trainingDetails.put("trainingCriteria", trainingCriteriaList);

			// Static remarks
			trainingDetails.put("totalTrainingHoursRemarks",
					"A minimum of 576 and a maximum of 2304 hours of training is permissible.");
			trainingDetails.put("repetitionClubbingRemarks",
					"Repetition of course content is not permitted in clubbed courses.");

			// -------------------------------
			// 2️⃣ Fetch Training Documents
			// -------------------------------
			List<Object[]> dataList = captiveEmpanelmentRepository.fetchTrainingDocuments(orgId, prnNo);
			
			if (dataList == null || dataList.isEmpty()) {
				response.setResponseCode(MyConstants.dataCodeErr);
				response.setResponseDesc(MyConstants.dataNameErr + " For Training Documents");
				return response;
			}
			
			
			
			if (dataList != null && !dataList.isEmpty()) {
				Object[] data = dataList.get(0);

				String selfDeclarationTrainingFile = (data[0] != null) ? data[0].toString() : "";
				String form1File = (data[1] != null) ? data[1].toString() : "";
				String form2File = (data[2] != null) ? data[2].toString() : "";

				String selfDeclarationDoc = MyConstants.getImageAsBase64(
						MyConstants.UPLOAD_CAPTIVE_SELF_DECLARATION_TRAINING + File.separator + orgId + selfDeclarationTrainingFile
						);
				String form1Document = MyConstants.getImageAsBase64(
						MyConstants.UPLOAD_FORM1 + File.separator + orgId + form1File
						);
				String form2Document = MyConstants.getImageAsBase64(
						MyConstants.UPLOAD_FORM2 + File.separator + orgId + form2File
						);

				Map<String, Object> basicTraining = new LinkedHashMap<>();
				basicTraining.put("selfDeclarationTrainingDoc", selfDeclarationDoc);
				trainingDetails.put("basicTraining", basicTraining);

				Map<String, Object> commitment = new LinkedHashMap<>();
				commitment.put("form1",form1Document);
				commitment.put("form2",form2Document);
				trainingDetails.put("commitment", commitment);

				Map<String, Object> trainingPlacement = new LinkedHashMap<>();
				trainingPlacement.put("tailorTrainingDoc", selfDeclarationDoc);
				trainingDetails.put("trainingPlacement", trainingPlacement);

				Map<String, Object> domainSpecificTraining = new LinkedHashMap<>();
				domainSpecificTraining.put("form1",form1Document);
				domainSpecificTraining.put("form2", form2Document);
				trainingDetails.put("domainSpecificTraining", domainSpecificTraining);
			}

			// -------------------------------
			// ✅ Final Response
			// -------------------------------
			Map<String, Object> finalResponse = new HashMap<>();
			finalResponse.put("trainingDetails", trainingDetails);

			List<Map<String, Object>> wrappedList = new ArrayList<>();
			wrappedList.add(finalResponse);

			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			response.setWrappedList(wrappedList);

		} catch (Exception e) {
			e.printStackTrace();
			response.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
			response.setResponseDesc("Error: " + e.getMessage());
		}

		return response;
	}

	@Override
	public Response<Map<String, Object>> getCaptiveTrainingInfrastructureDetails(Request req,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String appVersion = req.getAppVersion();
		String loginId = req.getLoginId();
		Integer orgId = req.getCaptiveEmpanelmentId();
		String prnNo = req.getPrnNo();

		try {
			System.out.println("Login Id = " + loginId + " && OrgId=" + logvo.getOrgId() + " && LevelCd=" + logvo.getLevelCd());
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);

			if (!appStatusFlag) {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
				return response;
			}
			String residentialFacilityDocument = captiveEmpanelmentRepository
					.getResidentialFacilityDocument(orgId, prnNo); 
			
			if (residentialFacilityDocument == null || residentialFacilityDocument.isEmpty()) {
				response.setResponseCode(MyConstants.dataCodeErr);
				response.setResponseDesc(MyConstants.dataNameErr + " for Training Infrastructure Data : residentialFacilityDocument");
				return response;
			}
			
			String resFacilityDoc = MyConstants.getImageAsBase64(
					MyConstants.UPLOAD_CAPTIVE_RESIDENTIAL_FACILITY + File.separator + orgId + residentialFacilityDocument
					);
			
			
			

			Map<String, Object> trainingInfrastructureDetails = new LinkedHashMap<>();

			// Residential Facility Data
			Map<String, Object> residentialFacilityData = new LinkedHashMap<>();
			residentialFacilityData.put("residentialFacilityAvailable", 
					residentialFacilityDocument != null ? "Yes" : "No");
			residentialFacilityData.put("residentialFacilityDocument", 
					resFacilityDoc);

			trainingInfrastructureDetails.put("residentialFacilityDetails", residentialFacilityData);

			// -------------------------------
			// ✅ Final Response
			// -------------------------------
			Map<String, Object> finalResponse = new HashMap<>();
			finalResponse.put("trainingInfrastrutureDetails", trainingInfrastructureDetails);

			List<Map<String, Object>> wrappedList = new ArrayList<>();
			wrappedList.add(finalResponse);

			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			response.setWrappedList(wrappedList);

		} catch (Exception e) {
			e.printStackTrace();
			response.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
			response.setResponseDesc("Error: " + e.getMessage());
		}

		return response;
	}

	@Override
	public Response<Map<String, Object>> getCaptiveAssessmentCertificationDetails(Request req,
			HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String appVersion = req.getAppVersion();
		String loginId = req.getLoginId();
		Integer orgId = req.getCaptiveEmpanelmentId();
		String prnNo = req.getPrnNo();
		try {
			System.out.println("Login Id = " + loginId + " && OrgId=" + logvo.getOrgId() + " && LevelCd=" + logvo.getLevelCd());
			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);

			if (!appStatusFlag) {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
				return response;
			}
			String assessmentParamDocument = captiveEmpanelmentRepository
					.getAssessmentParamDocument(orgId, prnNo); 
			
			if (assessmentParamDocument == null || assessmentParamDocument.isEmpty()) {
				response.setResponseCode(MyConstants.dataCodeErr);
				response.setResponseDesc(MyConstants.dataNameErr + " For Captive Assessment Certification Data : assessmentParamDocument");
				return response;
			}
			
			
			String assessMentParamDoc = MyConstants.getImageAsBase64(
					MyConstants.UPLOAD_CAPTIVE_ASSESSMENT_PARAMETER + File.separator + orgId + assessmentParamDocument
					);

			
			
			
			Map<String, Object> assessmentCertificationDetails = new LinkedHashMap<>();

			// Residential Facility Data form4
			Map<String, Object> commitmentLetterData = new LinkedHashMap<>();
			commitmentLetterData.put("awardBodyCommit", assessMentParamDoc); // govt-recognized awarding body
			commitmentLetterData.put("seventyPctCommit", assessMentParamDoc); // 70% certification commitment

			assessmentCertificationDetails.put("commitmentLetterDetails", commitmentLetterData);

			// -------------------------------
			// ✅ Final Response
			// -------------------------------
			Map<String, Object> finalResponse = new HashMap<>();
			finalResponse.put("assessmentCertificationDetails", assessmentCertificationDetails);

			List<Map<String, Object>> wrappedList = new ArrayList<>();
			wrappedList.add(finalResponse);

			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			response.setWrappedList(wrappedList);

		} catch (Exception e) {
			e.printStackTrace();
			response.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
			response.setResponseDesc("Error: " + e.getMessage());
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getCaptivePlacementDetails(Request req,
			HttpServletRequest request, HttpServletResponse res) {

		Response<Map<String, Object>> response = new Response<>();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String appVersion = req.getAppVersion();
		String loginId = req.getLoginId();
		Integer orgId = req.getCaptiveEmpanelmentId();
		String prnNo = req.getPrnNo();

		try {
			System.out.println("Login Id = " + loginId +
					" && OrgId=" + logvo.getOrgId() +
					" && LevelCd=" + logvo.getLevelCd());

			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (!appStatusFlag) {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
				return response;
			}

			// -----------------------------------------------------
			// 1️⃣ Fetch Training Docs (Form1, Form2, Self Declaration)
			// -----------------------------------------------------
			List<Object[]> trainingDocs = captiveEmpanelmentRepository.fetchTrainingDocuments(orgId, prnNo);

			if (trainingDocs == null || trainingDocs.isEmpty()) {
				response.setResponseCode(MyConstants.dataCodeErr);
				response.setResponseDesc(MyConstants.dataNameErr + " For Training Documents Data of Captive Placement details.");
				return response;
			}
			
			String form1File = null;
			String form1Document = null;

			if (trainingDocs != null && !trainingDocs.isEmpty()) {
				Object[] row = trainingDocs.get(0);

				// row[1] → form1 (cover_letter)
				form1File = row[1] != null ? row[1].toString() : null;

				// Convert Form1 to Base64
				if (form1File != null) {
					form1Document = MyConstants.getImageAsBase64(
							MyConstants.UPLOAD_FORM1 + File.separator + orgId + form1File
							);
				}
			}

			// -----------------------------------------------------
			// 2️⃣ Fetch Placement Year-Wise Records
			// -----------------------------------------------------
			List<Object[]> placementList = captiveEmpanelmentRepository.fetchCaptivePlacement(orgId, prnNo);
			
			if (placementList == null || placementList.isEmpty()) {
				response.setResponseCode(MyConstants.dataCodeErr);
				response.setResponseDesc(MyConstants.dataNameErr + " For Placement details.");
				return response;
			}

			List<Map<String, Object>> yearWisePlacement = new ArrayList<>();

			for (Object[] obj : placementList) {

				Map<String, Object> row = new LinkedHashMap<>();

				//row.put("piaCode", obj[0]);
				//row.put("captiveEmpanelmentId", obj[1]);
				row.put("year", obj[2]);
				row.put("candidatePlaced", obj[3]);
				row.put("sanctionOrderId", obj[4]);
				row.put("esicNumber", obj[5]);
				row.put("epfoNumber", obj[6]);

				// EPFO document file name
				String epfoDocFile = obj[7] != null ? obj[7].toString() : null;
				String epfoDocument = null;

				if (epfoDocFile != null) {
					epfoDocument = MyConstants.getImageAsBase64(
							MyConstants.UPLOAD_CAPTIVE_EPFO + File.separator + orgId  + epfoDocFile
							);
				}

				row.put("proofDocument", epfoDocument);

				yearWisePlacement.add(row);
			}

			// -----------------------------------------------------
			// 3️⃣ Prepare Combined JSON Response
			// -----------------------------------------------------
			Map<String, Object> placementResponse = new LinkedHashMap<>();

			// Add year-wise placement table
			placementResponse.put("yearWisePlacementDetails", yearWisePlacement);

			Map<String, Object> commitments = new HashMap<>();
			commitments.put("commitmentSixMonths", form1Document);
			commitments.put("commitmentLessSixMonths", form1Document);
			commitments.put("commitmentMoreSixMonths", form1Document);

			placementResponse.put("commitments", commitments);

			// Wrap final response
			Map<String, Object> finalWrapper = new HashMap<>();
			finalWrapper.put("placementDetails", placementResponse);

			List<Map<String, Object>> wrappedList = new ArrayList<>();
			wrappedList.add(finalWrapper);

			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			response.setWrappedList(wrappedList);

		} catch (Exception e) {
			e.printStackTrace();
			response.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
			response.setResponseDesc("Error: " + e.getMessage());
		}

		return response;
	}

	@Override
	@Transactional
	public Response<Map<String, Object>> insertCaptiveEmpanelmentVerification(
	        CaptiveEmpanelmentVerificationBean req,
	        HttpServletRequest request,
	        HttpServletResponse res) {

	    System.out.println("===== INSERT Captive Empanelment Verification API START =====");

	    // Print full incoming JSON
	    try {
	        System.out.println("Incoming JSON Request:");
	        System.out.println(
	                new ObjectMapper()
	                        .writerWithDefaultPrettyPrinter()
	                        .writeValueAsString(req)
	        );
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }

	    Response<Map<String, Object>> response = new Response<>();
	    LoginVo logvo = (LoginVo) SecurityContextHolder.getContext()
	            .getAuthentication().getPrincipal();

	    String loginId = req.getLoginId();
	    boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());

	    try {

	        /* ---------------- Validate App Version ---------------- */
	        if (!appStatusFlag) {
	            response.setResponseCode(MyConstants.appVersionCodeErr);
	            response.setResponseDesc(MyConstants.appVersionNameErr);
	            return response;
	        }

	        /* ---------------- Validate Required Fields ---------------- */
	        if (req.getCaptiveEmpanelmentId() == null || req.getPrnNo() == null ||
	                req.getCaptiveEmpanelmentId().trim().isEmpty() ||
	                req.getPrnNo().trim().isEmpty()) {

	            response.setResponseCode(MyConstants.dataCodeErr);
	            response.setResponseDesc("Captive Empanelment ID / PRN Not Found");
	            return response;
	        }

	        Integer captiveId =
	                Integer.valueOf(req.getCaptiveEmpanelmentId().trim());

	        /* ---------------- Check Already Verified ---------------- */
	        Boolean alreadyVerified = captiveEmpanelmentRepository
	                .getVerificationFlag(captiveId, req.getPrnNo().trim());

	        if (Boolean.TRUE.equals(alreadyVerified)) {

	            response.setResponseCode(MyConstants.dataCodeErr);
	            response.setResponseDesc(
	                    "Verification already completed. Submission not allowed again.");
	            return response;
	        }

	        System.out.println("Login Id = " + loginId
	                + " | OrgId = " + logvo.getOrgId()
	                + " | LevelCd = " + logvo.getLevelCd());


	        /* ---------------- Save All Sections & Capture Status ---------------- */

	        boolean orgSaved = saveOrganization(req, loginId);

	        boolean trainingSaved = saveTraining(req, loginId);

	        boolean infraSaved = saveTrainingInfra(req, loginId);

	        boolean fieldVisitSaved = saveFieldVisit(req, loginId);


	        System.out.println("Section Status => "
	                + "Organization=" + orgSaved
	                + ", Training=" + trainingSaved
	                + ", TrainingInfra=" + infraSaved
	                + ", FieldVisit=" + fieldVisitSaved);

	        /* ---------------- Validate ALL Section Status ---------------- */

	        if (!(orgSaved && trainingSaved && infraSaved && fieldVisitSaved)) {
	            throw new RuntimeException(
	                    "One or more sections failed to save. Verification flag not updated.");
	        }


	        /* ---------------- Update Verification Flag ---------------- */

	        System.out.println(
	                "Updating Verification Flag to TRUE for ID = " + captiveId);

	        captiveEmpanelmentRepository
	                .updateVerificationFlag(captiveId, req.getPrnNo().trim());


	        /* ---------------- Return SUCCESS ONLY AFTER FLAG UPDATE ---------------- */

	        System.out.println(
	                "===== INSERT Captive Empanelment Verification API END =====");

	        response.setResponseCode(HttpStatus.OK.value());
	        response.setResponseDesc(
	                "Captive Empanelment Verification Saved Successfully.");

	        return response;


	    } catch (Exception e) {

	        System.out.println("❌ ERROR: Transaction Rolled Back");
	        e.printStackTrace();

	        /*
	         * @Transactional ensures rollback of all saves + flag update
	         */

	        response.setResponseCode(
	                HttpStatus.INTERNAL_SERVER_ERROR.value());

	        response.setResponseDesc("Server Error While Saving");

	        return response;
	    }
	}


	private boolean saveOrganization(CaptiveEmpanelmentVerificationBean req,
			String loginId) throws Exception {

		System.out.println("---- Processing Organization Section ----");

		try {

			if (req.getOrganization() == null || req.getOrganization().isEmpty()) {
				System.out.println("No Organization data found.");
				return false;
			}

			CaptiveEmpanelmentVerificationEntity entity =
					baseEntity(req, loginId, "Organization");

			req.getOrganization().forEach(item -> {

				System.out.println("Organization Requirement: " + item.getRequirement() +
						" | Remark: " + item.getRemark());

				if ("ORG_MANPOWER".equals(item.getRequirement())) {
					entity.setOrgManpower(item.getRemark());
					entity.setComment(item.getRemark());
				}
			});

			System.out.println("Saving Organization Row...");
			captiveEmpanelmentVarificationRepository.save(entity);

			// ✅ Save successful
			return true;

		} catch (Exception e) {

			System.out.println("❌ Failed to save Organization section");
			e.printStackTrace();

			// ❌ Save failed
			return false;
		}
	}



	private boolean saveTraining(CaptiveEmpanelmentVerificationBean req,
			String loginId) throws Exception {

		System.out.println("---- Processing Training Section ----");

		try {

			if (req.getTraining() == null || req.getTraining().isEmpty()) {
				System.out.println("No Training data found.");
				return false;
			}

			CaptiveEmpanelmentVerificationEntity entity =
					baseEntity(req, loginId, "Training");

			req.getTraining().forEach(item -> {

				System.out.println("Training Requirement: " + item.getRequirement()
				+ " | Remark: " + item.getRemark());

				switch (item.getRequirement()) {

				case "TRA_TURNOVER":
					entity.setTraTurnover(item.getRemark());
					break;

				case "TRA_NETWORTH":
					entity.setTraNetworth(item.getRemark());
					break;

				default:
					System.out.println("Unknown Training requirement: "
							+ item.getRequirement());
				}

			});

			System.out.println("Saving Training Row...");
			captiveEmpanelmentVarificationRepository.save(entity);

			// ✅ Save Successful
			return true;

		} catch (Exception e) {

			System.out.println("❌ Failed to save Training section");
			e.printStackTrace();

			// ❌ Save Failed
			return false;
		}
	}



	private boolean saveTrainingInfra(CaptiveEmpanelmentVerificationBean req,
			String loginId) throws Exception {

		System.out.println("=== [saveTrainingInfra] START ===");

		try {

			if (req.getTrainingInfra() == null || req.getTrainingInfra().isEmpty()) {
				System.out.println("[TrainingInfra] No data found.");
				return false;
			}

			CaptiveEmpanelmentVerificationEntity entity =
					baseEntity(req, loginId, "TrainingInfra");

			boolean attachmentProcessed = false;

			for (RemarkItem item : req.getTrainingInfra()) {

				System.out.println("Processing Requirement: " + item.getRequirement());

				if ("TRAIN_INFRA_ATTACHMENTS".equals(item.getRequirement())
						&& item.getAttachments() != null) {

					for (AttachmentItem att : item.getAttachments()) {

						System.out.println("Attachment Label: " + att.getDocLabel());

						String labelFormatted = att.getDocLabel()
								.trim()
								.toUpperCase()
								.replace(" ", "-");

						// Build filename (without extension)
						String fileNameWithoutExt =
								req.getCaptiveEmpanelmentId() + "_"
										+ req.getPrnNo() + "_"
										+ labelFormatted;

						// Upload file (extension auto-added by uploadBase64)
						uploadBase64(att.getBase64(), fileNameWithoutExt);

						// Detect file extension from base64
						String detectedExt =
								MyConstants.detectFileType(
										Base64.getDecoder()
										.decode(att.getBase64())
										);

						String finalFileName = fileNameWithoutExt + detectedExt;

						System.out.println("File Saved Successfully: "
								+ finalFileName);

						// Map to DB columns
						if ("Self Declaration"
								.equalsIgnoreCase(att.getDocLabel())) {
							entity.setTrainInfraAttachmentsSelfDeclaration(
									finalFileName);
						}

						if ("Training Centre File"
								.equalsIgnoreCase(att.getDocLabel())) {
							entity.setTrainInfraAttachmentsTrainingCentreFile(
									finalFileName);
						}

						attachmentProcessed = true;
					}
				}
			}

			if (!attachmentProcessed) {
				System.out.println(
						"[TrainingInfra] No valid attachments found to save.");
				return false;
			}

			captiveEmpanelmentVarificationRepository.save(entity);

			System.out.println(
					"=== [saveTrainingInfra] DATA SAVED TO DB ===");

			// ✅ Save successful
			return true;

		} catch (Exception e) {

			System.out.println(
					"❌ Failed to save TrainingInfra section");

			e.printStackTrace();

			// ❌ Save failed
			return false;
		}
	}



	private boolean saveFieldVisit(CaptiveEmpanelmentVerificationBean req,
			String loginId) throws Exception {

		System.out.println("---- Processing FieldVisit Section ----");

		try {

			if (req.getFieldVisit() == null || req.getFieldVisit().isEmpty()) {
				System.out.println("No FieldVisit data found.");
				return false;
			}

			CaptiveEmpanelmentVerificationEntity entity =
					baseEntity(req, loginId, "FieldVisit");

			boolean coordinateFound = false;

			for (RemarkItem item : req.getFieldVisit()) {

				System.out.println("FieldVisit Requirement: " + item.getRequirement());

				if ("FIELD_VISIT_COORDINATES".equals(item.getRequirement())
						&& item.getAttachments() != null) {

					for (AttachmentItem att : item.getAttachments()) {

						System.out.println("Coordinate: " + att.getDocLabel()
						+ " -> " + att.getBase64());

						if ("latitude".equalsIgnoreCase(att.getDocLabel())) {
							entity.setFieldVisitCoordinatesLatitude(att.getBase64());
							coordinateFound = true;
						}

						if ("longitude".equalsIgnoreCase(att.getDocLabel())) {
							entity.setFieldVisitCoordinatesLongitude(att.getBase64());
							coordinateFound = true;
						}
					}
				}
			}

			if (!coordinateFound) {
				System.out.println(
						"[FieldVisit] No valid coordinates found to save.");
				return false;
			}

			System.out.println("Saving FieldVisit Row...");
			captiveEmpanelmentVarificationRepository.save(entity);

			// ✅ Save successful
			return true;

		} catch (Exception e) {

			System.out.println("❌ Failed to save FieldVisit section");
			e.printStackTrace();

			// ❌ Save failed
			return false;
		}
	}




	private CaptiveEmpanelmentVerificationEntity baseEntity(CaptiveEmpanelmentVerificationBean req,
			String loginId,
			String sectionName) {

		System.out.println("Creating Base Entity for Section: " + sectionName);

		// Fetch only userCd
		Integer userCd = logrepo.findUserCdByLoginId(loginId);
		if (userCd == null) {
			throw new RuntimeException("UserCd not found for loginId: " + loginId);
		}
		CaptiveEmpanelmentVerificationEntity e = new CaptiveEmpanelmentVerificationEntity();

		e.setLoginId(req.getLoginId());
		e.setPrnNo(req.getPrnNo());
		e.setCaptEmpanelmentId(Integer.parseInt(req.getCaptiveEmpanelmentId()));
		e.setAppVersion(req.getAppVersion());
		e.setSectionName(sectionName);

		e.setCreatedOn(LocalDateTime.now());
		e.setCreatedBy(userCd.toString());
		e.setUpdatedOn(LocalDateTime.now());
		e.setUpdatedBy(loginId);

		return e;
	}

	private void uploadBase64(String base64, String fileNameWithoutExt) throws Exception {

		// Decode Base64
		byte[] bytes = Base64.getDecoder().decode(base64);

		// Detect file type
		String fileType = MyConstants.detectFileType(bytes);

		if (fileType.equals("4044")) {
			throw new RuntimeException("Invalid File Format. Only PDF/JPG/PNG allowed.");
		}

		// Append detected extension to file name
		String finalFileName = fileNameWithoutExt + fileType;

		System.out.println("Uploading File: " + finalFileName + " (Type: " + fileType + ")");

		// Convert to MultipartFile
		MultipartFile file = MyConstants.convertToMultipartFile(bytes, fileType);

		// Create upload directory if not exists
		File uploadDir = new File(MyConstants.CAPTIVE_UPLOAD_PATH);
		if (!uploadDir.exists()) uploadDir.mkdirs();

		// Save file
		file.transferTo(new File(uploadDir + File.separator + finalFileName));

		System.out.println("File uploaded successfully: " + finalFileName);
	}



}
