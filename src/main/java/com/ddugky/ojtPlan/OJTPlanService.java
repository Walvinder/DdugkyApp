package com.ddugky.ojtPlan;

import java.io.IOException;
import java.util.Map;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;

import com.ddugky.helper.Request;
import com.ddugky.helper.Response;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public interface OJTPlanService {




	public Response<Map<String, Object>> getSanctionOrderList();
	public Response<Map<String, Object>> getSanctionOrderData(String sanctionOrder) ;
	public Response<Map<String, Object>> getBatchList(String sanctionOrder);
	public Response<Map<String, Object>> getBatchListByTrainingCenter(Long trainingCenterId);
	public Response<Map<String, Object>> getNatureOfTraining();
	public Response<Map<String, Object>> getEmployerList();
	public Response<Map<String, Object>> getWorkplaceList(String id) ;
	public Response<Map<String, Object>> saveOjtPlan(OJTPlanRequest ojtRequest);
	public Response<Map<String, Object>> getOjtPlanList(Long batchId);
	public Response<Map<String, Object>> getOjtPlanListById( Long ojtPlanId);
	
	public Response<Map<String, Object>> getBatchDetailsById(Long batchId);
	
	public Response<Map<String, Object>> getEmployerListById(Long employerId) ;
	
	public Response<Map<String, Object>> updateOjtPlan(OJTPlanRequest ojtRequest);
	public Long findTotalBatchSizeByBatchId(Integer batchId);
	public Long findTotalCandidate(Long batchId);
	
	
	
	public Response<Map<String, Object>> getOjtSanctionOrderList();
	public Response<Map<String, Object>> getCandidateList(Long batchId) ;
	public Response<Map<String, Object>> getCandidateDetails(String candidateId) ;

	public Response<Map<String, Object>> getOjtConfirmationList(String sanctionOrder,Long trainingCenterId,Long batchId);
	public Response<Map<String, Object>> getOjtConfirmationDataById(Long ojtPlanId) ;
	public Response<Map<String, Object>> saveCandidateOjtConfirmation(OJTPlanRequest ojtRequest);
	public Response<Map<String, Object>> getSaveOjtConfirmationList();
	public Response<Map<String, Object>> deleteOjtPlanConfirmationById(Long ojtPlanConfirmationId);
	public Response<Map<String, Object>> getTrainingCenterList(String sanctionOrder);
	
	public Response<Map<String, Object>> getBatchDetailsByTrainingCenter(Integer trainingCenterId);	
	public Response<Map<String, Object>> getOJTConfirmationList( String sanctionOrder, Integer trainingCenterId, Integer batchId);	
	public Response<Map<String, Object>> getOJTConfirmationListById( Long ojtConfirmationId);
	
	public Response<Map<String, Object>> saveCandidateOjtCompletion(OJTPlanRequest ojtRequest);
	
	public Response<Map<String, Object>> saveCandidateOjtVerification(OJTPlanRequest ojtRequest);

	public Response<Map<String, Object>> getCandidateListForOjtVerification(Long batchId);
	public Response<Map<String, Object>> getOjtPlanVerificationData(Long batchId);
	public Response<Map<String, Object>> getBatchListForOjtConfirmationByTrainingCenterId(Long trainingCenterId) ;
	public Response<Map<String, Object>> getBatchListForOjtCompletionByTrainingCenterId(Long trainingCenterId);
	public Response<Map<String, Object>> getBatchListForOjtVerificationByTrainingCenter(Long trainingCenterId);
	
	public Response<Map<String, Object>> getCompOjtSanctionOrder(Request req, HttpServletRequest request,
			HttpServletResponse res);
	public Response<Map<String, Object>> getCompOjtTrainingCenter(Request req, HttpServletRequest request,
			HttpServletResponse res);
	public Response<Map<String, Object>> getCompOjtBatchList(Request req, HttpServletRequest request,
			HttpServletResponse res);
	public Response<Map<String, Object>> getCompleteOjtListByBatchId(Request req, HttpServletRequest request,
			HttpServletResponse res);
	public Response<Map<String, Object>> getCompleteOjtByBatchId(Request req, HttpServletRequest request,
			HttpServletResponse res);
	public Response<Map<String, Object>> getCandidateListByOjt(Request req, HttpServletRequest request,
			HttpServletResponse res);
	public Response<Map<String, Object>> getOjtVerificationByCandidateId(Request req, HttpServletRequest request,
			HttpServletResponse res);
	public ResponseEntity<InputStreamResource> getOjtVerificationVideoByCandidateId(Request req, HttpServletRequest request,
			HttpServletResponse res) throws IOException;
	public ResponseEntity<InputStreamResource> getVerificationVideoFile(String candidateId)throws IOException;

	


}
