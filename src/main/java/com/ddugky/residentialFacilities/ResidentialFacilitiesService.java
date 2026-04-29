package com.ddugky.residentialFacilities;

import java.util.Map;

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

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface ResidentialFacilitiesService {

	public Response<Map<String, Object>> getStateList(Request req, HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> getDistrictList(Request req, HttpServletRequest request,
			HttpServletResponse resp);

	public Response<Map<String, Object>> getBlockList(Request req, HttpServletRequest request,
			HttpServletResponse resp);

	public Response<Map<String, Object>> getGPList(Request req, HttpServletRequest request, HttpServletResponse resp);

	public Response<Map<String, Object>> getVillageList(Request req, HttpServletRequest request,
			HttpServletResponse resp);

	public Response<Map<String, Object>> getResidentialFacilitiesList(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getResidentialFacilitiesQteamVerificationList(Request req,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> getRFSRLMVerificationDetailsList(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getRfBasicInformationDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getRfInfraDetailsAndComliance(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getRfLivingAreaInformation(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> livingRoomListView(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> deleteLivingRoom(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getRfToiletRoomInformation(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> toiletRoomListView(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> deleteToiletRoom(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getRfNonLivingAreaInformation(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getRfIndoorGameDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> indoorGameListView(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> deleteIndoorGame(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getResidentialFacilitiesAvailable(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getRFSupportFacilitiesAvailable(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getRFSectionStatus(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getResidentialList(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getToiletCountList(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getToiletWashbasinDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> toiletSectionListView(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getUlbList(Request location, HttpServletRequest req, HttpServletResponse res);

	public Response<Map<String, Object>> getUlbWardList(Request location, HttpServletRequest req,
			HttpServletResponse res);
	
	public Response<Map<String, Object>> saveRfBasicInformation(FirstFacilityRequestBean rfRequest,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> insertRfInfraDetailsAndComliance(SecondInfrastructureDetailsBean rfRequest,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> insertRfLivingAreaInformation(FourthLivingAreaRequestEntityBean rfRequest,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> insertRfToiletRoomInformation(FifthToiletsDetialsBean rfRequest,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> insertRfNonLivingAreaInformation(SeventhRequestBean rfRequest,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> insertRfIndoorGameDetails(SeventhRequestBean rfRequest,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> insertResidentialFacilitiesAvailable(NinthFormRequestBean rfRequest,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> insertRFSupportFacilitiesAvailable(TenthRequestBean req,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> insertRFFinalSubmission(Request rfRequest, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> insertRFQteamVerification(ResidentialQteamVerificationBean req,
			HttpServletRequest request, HttpServletResponse res);
	
	public Response<Map<String, Object>> insertRFSrlmVerification(ResidentialQteamVerificationBean req,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> saveInitialResidentialFacility(FirstFacilityRequestBean rfRequest,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> insertRfToiletWashRoomDetail(ResidentialFacilityToiletWashroomBean rfRequest,
			HttpServletRequest request, HttpServletResponse res);
	
}
