package com.ddugky.inspection;

import java.util.Map;

import com.ddugky.helper.Request;
import com.ddugky.helper.Response;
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

import jakarta.servlet.http.HttpServletResponse;

public interface DueDiligenceUInspectionService {

	public Response<Map<String, Object>> getDueDiligenceInspection(Request req);	

	public Response<Map<String, Object>> getDueDiligenceTcDetails(Request req);

	public Response<Map<String, Object>> getPreviousInspectionDetails(Request req);

	public Response<Map<String, Object>> getDueDiligenceDetails(Request req);

	public Response<Map<String, Object>> getTrainingCenterPreviousBatchList(Request req);

	public Response<Map<String, Object>> getCandiateForInspection(Request req);

	public Response<Map<String, Object>> saveCandidateBatchDataVerification(InspectionRequest req);

	public Response<Map<String, Object>> getCandiateInspectionDetails(Request req);

	public Response<Map<String, Object>> getInspectionOngoingBatchList(Request req);

	public Response<Map<String, Object>> getOngoingBatchCandiateList(Request req);

	public Response<Map<String, Object>> getCandiateRecords(Request req);

	public Response<Map<String, Object>> insertCandiateRecords(RecordVerificationRequest req);

	public Response<Map<String, Object>> getCandiateRecordsVerification(Request req);

	public Response<Map<String, Object>> getCandiateTodayAttendanceStatus(Request req);

	public Response<Map<String, Object>> saveCandiateAttendanceInspection(RecordVerificationRequest req);

	public Response<Map<String, Object>> getCandiateAttendanceInspectionDetails(Request req);

	public Response<Map<String, Object>> getBatchCandidateInspectionSectionStatus(Request req);

	public Response<Map<String, Object>> getAssessmentStatusForInspection(Request req);

	public Response<Map<String, Object>> saveCandiateAssessmentInspection(AssessmentInspectionRequest req);

	public Response<Map<String, Object>> getCandidateAssessmentInspection(Request req);

	public Response<Map<String, Object>> insertDistributedLearningMaterialInspectionDetails(
			DistributedLearningMaterialInspectionRequest req);

	public Response<Map<String, Object>> getDistributedLearningMaterialInspectionDetails(Request req);

	public Response<Map<String, Object>> insertEntitlementsDistributionInspection(
			EntitlementsDistributionInspectionRequest req);

	public Response<Map<String, Object>> getEntitlementsDistributionInspectionDetails(Request req);

	public Response<Map<String, Object>> saveResidentialFacilityVerificationDetails(
			ResidentialFacilityVerificationBean req);

	public Response<Map<String, Object>> getResidentialFacilityVerification(Request req);

	public Response<Map<String, Object>> getTrainersDetailsForInspection(Request req);

	public Response<Map<String, Object>> insertTrainerAttendanceInspectionDetails(TrainerAttendanceInspectionBean req);

	public Response<Map<String, Object>> getTrainerAttendanceInspectionDetails(Request req);

	public Response<Map<String, Object>> insertTrainerClassObservationInspectionDetails(
			TrainerClassObservationInspectionBean req);

	public Response<Map<String, Object>> getTrainerClassObservationList(Request req);

	public Response<Map<String, Object>> deleteTrainerClassObservationSubject(Request req);

	public void writeCsv(HttpServletResponse response) throws Exception;

	public Response<Map<String, Object>> insertInspectionStandardFormDetails(InspectionStandardFormBean req);

	public Response<Map<String, Object>> getInspectionStandardFormDetails(InspectionStandardFormBean req);

	public Response<Map<String, Object>> getPreviousDueDiligenceObservation(Request req);

	public Response<Map<String, Object>> insertPreviousDueDiligenceVerification(InspectionStandardFormBean req);

	public Response<Map<String, Object>> getPreviousDueDiligenceVerification(InspectionStandardFormBean req);

	public Response<Map<String, Object>> getPreviousInspectionObservation(Request req);

	public Response<Map<String, Object>> insertPreviousInspectionObservation(PreviousInspectionAdvisorySubmission req);

	public Response<Map<String, Object>> finalSubmitForInspection(Request req);

}
