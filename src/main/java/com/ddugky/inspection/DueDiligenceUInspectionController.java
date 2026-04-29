package com.ddugky.inspection;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
import com.ddugky.inspection.repository.TrainerClassObservationInspectionRepository;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/ddugkyapp")
public class DueDiligenceUInspectionController {

	@Autowired
	DueDiligenceUInspectionService service;

	@Autowired
	TrainerClassObservationInspectionRepository classRepo;

	@PostMapping("/getDDInspectionList")
	public ResponseEntity<?> getDueDiligenceInspection(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getDueDiligenceInspection(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getDueDiligenceTcDetails")
	public ResponseEntity<?> getDueDiligenceTcDetails(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getDueDiligenceTcDetails(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getPreviousInspection")
	public ResponseEntity<?> getPreviousInspectionDetails(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getPreviousInspectionDetails(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getDueDiligenceDetails")
	public ResponseEntity<?> getDueDiligenceDetails(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getDueDiligenceDetails(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getInspectionPreviousBatchList")
	public ResponseEntity<?> getTrainingCenterPreviousBatchList(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getTrainingCenterPreviousBatchList(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getCandiateForInspection")
	public ResponseEntity<?> getPreviousBatchCandiateForInspection(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getCandiateForInspection(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/saveBatchDataVerification")
	public ResponseEntity<?> savePreviousBatchCandidateDataVerification(@RequestBody InspectionRequest req) {
		Response<Map<String, Object>> response = service.saveCandidateBatchDataVerification(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getCandiateInspectionDetails")
	public ResponseEntity<?> getPreviousBatchCandiateInspectionDetails(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getCandiateInspectionDetails(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getInspectionOngoingBatchList")
	public ResponseEntity<?> getInspectionOngoingBatchList(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getInspectionOngoingBatchList(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getOngoingBatchCandiate")
	public ResponseEntity<?> getOngoingBatchCandiate(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getOngoingBatchCandiateList(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getCandiateRecords")
	public ResponseEntity<?> getCandiateRecords(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getCandiateRecords(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/saveCandiateRecords")
	public ResponseEntity<?> insertCandiateRecords(@RequestBody RecordVerificationRequest req) {
		Response<Map<String, Object>> response = service.insertCandiateRecords(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getCandiateRecordsVerification")
	public ResponseEntity<?> getCandiateRecordsVerification(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getCandiateRecordsVerification(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getCandiateTodayAttendanceStatus")
	public ResponseEntity<?> getCandiateTodayAttendanceStatus(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getCandiateTodayAttendanceStatus(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/saveCandiateAttendanceInspection")
	public ResponseEntity<?> insertCandiateAttendanceInspection(@RequestBody RecordVerificationRequest req) {
		Response<Map<String, Object>> response = service.saveCandiateAttendanceInspection(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getCandiateAttendanceInspectionDetails")
	public ResponseEntity<?> getCandiateAttendanceInspectionDetails(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getCandiateAttendanceInspectionDetails(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getInspectionSectionStatus")
	public ResponseEntity<?> getBatchCandidateInspectionSectionStatus(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getBatchCandidateInspectionSectionStatus(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/assessmentStatusForInspection")
	public ResponseEntity<?> getAssessmentStatusForInspection(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getAssessmentStatusForInspection(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/saveCandiateAssessmentInspection")
	public ResponseEntity<?> insertCandiateAssessmentInspection(@RequestBody AssessmentInspectionRequest req) {
		Response<Map<String, Object>> response = service.saveCandiateAssessmentInspection(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getCandidateAssessmentInspection")
	public ResponseEntity<?> getCandidateAssessmentInspection(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getCandidateAssessmentInspection(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/saveDistributedLearningMaterialInspection")
	public ResponseEntity<?> insertDistributedLearningMaterialInspection(
			@RequestBody DistributedLearningMaterialInspectionRequest req) {
		Response<Map<String, Object>> response = service.insertDistributedLearningMaterialInspectionDetails(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getDistributedLearningMaterialInspection")
	public ResponseEntity<?> getDistributedLearningMaterialInspection(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getDistributedLearningMaterialInspectionDetails(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/saveEntitlementsDistributionInspection")
	public ResponseEntity<?> insertEntitlementsDistributionInspection(
			@RequestBody EntitlementsDistributionInspectionRequest req) {
		Response<Map<String, Object>> response = service.insertEntitlementsDistributionInspection(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getEntitlementsDistributionInspection")
	public ResponseEntity<?> getEntitlementsDistributionInspection(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getEntitlementsDistributionInspectionDetails(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/saveResidentialFacilityVerification")
	public ResponseEntity<?> saveResidentialFacilityVerificationDetails(
			@RequestBody ResidentialFacilityVerificationBean req) {
		Response<Map<String, Object>> response = service.saveResidentialFacilityVerificationDetails(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getResidentialFacilityVerification")
	public ResponseEntity<?> getResidentialFacilityVerification(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getResidentialFacilityVerification(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getTrainersForInspection")
	public ResponseEntity<?> getTrainersForInspection(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getTrainersDetailsForInspection(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/saveTrainerAttendanceInspection")
	public ResponseEntity<?> insertTrainerAttendanceInspection(@RequestBody TrainerAttendanceInspectionBean req) {
		Response<Map<String, Object>> response = service.insertTrainerAttendanceInspectionDetails(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getTrainerAttendanceInspection")
	public ResponseEntity<?> getTrainerAttendanceInspectionDetails(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getTrainerAttendanceInspectionDetails(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/saveTrainerClassObservationInspection")
	public ResponseEntity<?> insertTrainerClassObservationInspection(
			@RequestBody TrainerClassObservationInspectionBean req) {
		Response<Map<String, Object>> response = service.insertTrainerClassObservationInspectionDetails(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getTrainerClassObservationList")
	public ResponseEntity<?> getTrainerClassObservationList(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getTrainerClassObservationList(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/deleteTrainerClassObservationSubject")
	public ResponseEntity<?> deleteTrainerClassObservationSubject(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.deleteTrainerClassObservationSubject(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/download-csv")
	public void downloadCsv(HttpServletResponse response) {

		try {

			response.setContentType("text/csv");
			response.setHeader("Content-Disposition", "attachment; filename=CandidateAdhaarDetails.csv");

			service.writeCsv(response);

		} catch (Exception e) {

			e.printStackTrace(); // IMPORTANT → real error console me dikhega

			try {
				response.reset();
				response.setContentType("text/plain");
				response.getWriter().write("Error generating CSV file: " + e.getMessage());
			} catch (Exception ex) {
				ex.printStackTrace();
			}
		}
	}

	@PostMapping("/saveInspectionStandardForm")
	public ResponseEntity<?> insertInspectionStandardForm(@RequestBody InspectionStandardFormBean req) {
		Response<Map<String, Object>> response = service.insertInspectionStandardFormDetails(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getInspectionStandardForm")
	public ResponseEntity<?> getInspectionStandardForm(@RequestBody InspectionStandardFormBean req) {
		Response<Map<String, Object>> response = service.getInspectionStandardFormDetails(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getPreviousDueDiligenceObservation")
	public ResponseEntity<?> getPreviousDueDiligenceObservation(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getPreviousDueDiligenceObservation(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/savePreviousDueDiligenceVerification")
	public ResponseEntity<?> insertPreviousDueDiligenceVerification(@RequestBody InspectionStandardFormBean req) {
		Response<Map<String, Object>> response = service.insertPreviousDueDiligenceVerification(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getPreviousDueDiligenceVerification")
	public ResponseEntity<?> getPreviousDueDiligenceVerification(@RequestBody InspectionStandardFormBean req) {
		Response<Map<String, Object>> response = service.getPreviousDueDiligenceVerification(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/getPreviousInspectionObservation")
	public ResponseEntity<?> getPreviousInspectionObservation(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.getPreviousInspectionObservation(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/savePreviousInspectionObservation")
	public ResponseEntity<?> insertPreviousInspectionObservation(@RequestBody PreviousInspectionAdvisorySubmission req) {
		Response<Map<String, Object>> response = service.insertPreviousInspectionObservation(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/insertInspectionFinalDetails")
	public ResponseEntity<?> submitFinalInspectionDetails(@RequestBody Request req) {
		Response<Map<String, Object>> response = service.finalSubmitForInspection(req);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

}
