package com.ddugky.trainingCenter;

import java.util.Map;

import com.ddugky.helper.Request;
import com.ddugky.helper.Response;
import com.ddugky.trainingCenter.entity.TrainingCenterBean;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface TrainingCenterService {

	public Response<Map<String, Object>> getTrainingCenter(Request req, HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> getDdugkyModuleForm(Request req, HttpServletRequest request,
			HttpServletResponse res);
	
	public Response<Map<String, Object>> getTrainingCenterDtl(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> insertCCTVCompliance(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> insertTcElectricWiringStandard(TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> insertTcGeneralDetails(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> saveTrainingCenterSignagesInfoBoard(TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> insertTcCommonEquipment(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> insertTcBasicInfo(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> insertTcAvailabilitySupportInfra(TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> insertTcDescriptionOtherAreas(TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> insertTcToiletsWashBasinsDetails(TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> getTrainingCenterTrainerAndOtherStaffs(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getTrainerCenterInfoList(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getTrainerCenterInfraList(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getTrainingCenterVerification(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> insertTcAcademicAreaDetailsTheoryClassRoom(TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> getTcAcademicNonAcademicAreaList(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getTcToiletWashBasinDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getDescriptionOtherAreaDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getTeachingLearningMaterialDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getTcGeneralDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getElectricalWiringStandardDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getSignagesAndInfoBoardDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getIpEnabledcameraDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getCommonEquipmentDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getAvailabilitySupportInfraDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getAvailabilityStandardFormsDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getAcademicRoomDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getTrainingCenterVerificationSRLM(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> trainingCenterFinalInsert(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> insertQTeamVerification(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> insertSrlmVerification(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getAcademicRoomTypes(Request req, HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> deleteAcademicRoomDetails(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getTcSectionStatus(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getFansCount(TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res);
}
