package com.ddugky.ojtPlan;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ddugky.SecurtiyConfig.JwtHelper.HandledException;
import com.ddugky.helper.Request;
import com.ddugky.helper.Response;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/ddugkyapp")
public class OJTPlanController {

	@Autowired
	OJTPlanService ojtPlanService;

	@Autowired
	OJTPlanValidator ojtPlanValidator;

	@Value("${LIVE_SERVER_PATH}")
	private String LIVE_SERVER_PATH;

	@GetMapping("/getSanctionOrderListForOJT")
	public ResponseEntity<?> getSanctionOrderListForACLP() {
		Response<Map<String, Object>> response = ojtPlanService.getSanctionOrderList();
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getSanctionOrderDataForOJT")
	public ResponseEntity<?> getSanctionOrderData(@RequestParam String sanctionOrder) {
		Response<Map<String, Object>> response = ojtPlanService.getSanctionOrderData(sanctionOrder);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getOJtNatureOfTraining")
	public ResponseEntity<?> getNatureOfTraining(HttpServletRequest request) {

		Response<Map<String, Object>> response = ojtPlanService.getNatureOfTraining();
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getBatchList")
	public ResponseEntity<?> getBatchList(@RequestParam String sanctionOrder) {

		Response<Map<String, Object>> response = ojtPlanService.getBatchList(sanctionOrder);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getBatchListByTrainingCenter")
	public ResponseEntity<?> getBatchListByTrainingCenter(@RequestParam Long trainingCenterId) {

		Response<Map<String, Object>> response = ojtPlanService.getBatchListByTrainingCenter(trainingCenterId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

//batch list confirmation
	@GetMapping("/getBatchListForOjtConfirmationByTrainingCenterId")
	public ResponseEntity<?> getBatchListForOjtConfirmationByTrainingCenterId(@RequestParam Long trainingCenterId) {

		Response<Map<String, Object>> response = ojtPlanService
				.getBatchListForOjtConfirmationByTrainingCenterId(trainingCenterId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getBatchListForOjtCompletionByTrainingCenterId")
	public ResponseEntity<?> getBatchListForOjtCompletionByTrainingCenterId(@RequestParam Long trainingCenterId) {

		Response<Map<String, Object>> response = ojtPlanService
				.getBatchListForOjtCompletionByTrainingCenterId(trainingCenterId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getEmployerList")
	public ResponseEntity<?> getEmployerList() {

		Response<Map<String, Object>> response = ojtPlanService.getEmployerList();
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getWorkPlaceList")
	public ResponseEntity<?> getWorkPlaceList(@RequestParam String employerId) {

		Response<Map<String, Object>> response = ojtPlanService.getWorkplaceList(employerId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/saveOjtPlan")
	public ResponseEntity<?> saveOjtPlan(@ModelAttribute OJTPlanRequest request, BindingResult errors) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		ojtPlanValidator.validate(request, errors);

		if (errors.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, errors.getFieldErrors());
		}

		try {
			response = ojtPlanService.saveOjtPlan(request);
		} catch (HandledException e) {
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.BAD_REQUEST, "Request Error");
		}

		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/updateOjtPlan")
	public ResponseEntity<?> updateOjtPlan(@ModelAttribute OJTPlanRequest request, BindingResult errors) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();

		if (errors.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, errors.getFieldErrors());
		}

		try {
			response = ojtPlanService.updateOjtPlan(request);
		} catch (HandledException e) {
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.BAD_REQUEST, "Request Error");
		}

		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getOjtPlanList")
	public ResponseEntity<?> getOjtPlanList(@RequestParam Long batchId) {

		Response<Map<String, Object>> response = ojtPlanService.getOjtPlanList(batchId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getOjtPlanListById")
	public ResponseEntity<?> getOjtPlanListById(@RequestParam Long ojtPlanId) {

		Response<Map<String, Object>> response = ojtPlanService.getOjtPlanListById(ojtPlanId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getBatchDetailsById")
	public ResponseEntity<?> getBatchDetailsById(@RequestParam Long batchId) {

		Response<Map<String, Object>> response = ojtPlanService.getBatchDetailsById(batchId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getEmployerListById")
	public ResponseEntity<?> getEmployerListById(@RequestParam Long employerId) {

		Response<Map<String, Object>> response = ojtPlanService.getEmployerListById(employerId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

//	***************************************************************

	@GetMapping("/getOjtSanctionOrderList")
	public ResponseEntity<?> getOjtSanctionOrderList() {
		Response<Map<String, Object>> response = ojtPlanService.getOjtSanctionOrderList();
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getCandidateList")
	public ResponseEntity<?> getCandidateList(@RequestParam Long batchId) {

		Response<Map<String, Object>> response = ojtPlanService.getCandidateList(batchId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getCandidateDetails")
	public ResponseEntity<?> getCandidateDetails(@RequestParam String candidateId) {

		Response<Map<String, Object>> response = ojtPlanService.getCandidateDetails(candidateId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getOjtConfirmationList")
	public ResponseEntity<?> getOjtConfirmationList(@RequestParam String sanctionOrder,
			@RequestParam Long trainingCenterId, @RequestParam Long batchId) {

		Response<Map<String, Object>> response = ojtPlanService.getOjtConfirmationList(sanctionOrder, trainingCenterId,
				batchId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getOjtConfirmationData")
	public ResponseEntity<?> getOjtConfirmationData(@RequestParam Long ojtPlanId) {

		Response<Map<String, Object>> response = ojtPlanService.getOjtConfirmationDataById(ojtPlanId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/saveCandidateOjtConfirmation")
	public ResponseEntity<?> saveCandidateOjtConfirmation(@ModelAttribute OJTPlanRequest request,
			BindingResult errors) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
//		ojtPlanValidator.validate(request, errors);

		if (errors.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, errors.getFieldErrors());
		}

		try {
			response = ojtPlanService.saveCandidateOjtConfirmation(request);
		} catch (HandledException e) {
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.BAD_REQUEST, "Request Error");
		}

		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getSaveOjtConfirmationList")
	public ResponseEntity<?> getSaveOjtConfirmationList() {

		Response<Map<String, Object>> response = ojtPlanService.getSaveOjtConfirmationList();
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/deleteOjtConfirmation")
	public ResponseEntity<?> deleteOjtPlanConfirmationById(
			@RequestParam("ojtPlanConfirmationId") Long ojtPlanConfirmationId) {
		Response<Map<String, Object>> response = null;

		response = ojtPlanService.deleteOjtPlanConfirmationById(ojtPlanConfirmationId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getdownLoadOJtLetter")
	public ResponseEntity<?> getdownLoadOJtLetter(@RequestParam Long ojtConfirmationId) {

		String path = LIVE_SERVER_PATH + "OJT" + File.separator + "OJT_CONFIRMATION" + File.separator
				+ ojtConfirmationId + "_attach.pdf";
		System.out.println("path" + path);
		File pdfFile = new File(path);
		if (!pdfFile.exists() || !pdfFile.isFile() || !pdfFile.canRead()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
		try {
			Resource resource = new FileSystemResource(pdfFile);
			// String contentType = MediaType.APPLICATION_PDF_VALUE; // Explicitly set
			// content type to PDF
			long contentLength = Files.size(pdfFile.toPath());
			HttpHeaders headers = new HttpHeaders();
			headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + pdfFile.getName());
			headers.add(HttpHeaders.CONTENT_LENGTH, String.valueOf(contentLength));
			return ResponseEntity.ok().headers(headers).contentType(MediaType.APPLICATION_PDF).body(resource);
		} catch (IOException e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}

	}

	@GetMapping("/getTrainingCenter")
	public ResponseEntity<?> getTrainingCenterList(@RequestParam("sanctionOrder") String sanctionOrder) {
		Response<Map<String, Object>> response = null;

		response = ojtPlanService.getTrainingCenterList(sanctionOrder);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getBatchDetailsByTrainingCenter")
	public ResponseEntity<?> getBatchDetailsByTrainingCenter(@RequestParam Integer trainingCenterId) {

		Response<Map<String, Object>> response = ojtPlanService.getBatchDetailsByTrainingCenter(trainingCenterId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getOJTConfirmationList")
	public ResponseEntity<?> getOJTConfirmationList(@RequestParam("sanctionOrder") String sanctionOrder,
			@RequestParam Integer trainingCenterId, @RequestParam Integer batchId) {

		Response<Map<String, Object>> response = ojtPlanService.getOJTConfirmationList(sanctionOrder, trainingCenterId,
				batchId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getOJTConfirmationListById")
	public ResponseEntity<?> getOJTConfirmationListById(@RequestParam Long ojtConfirmationId) {

		Response<Map<String, Object>> response = ojtPlanService.getOJTConfirmationListById(ojtConfirmationId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/saveCandidateOjtCompletion")
	public ResponseEntity<?> saveCandidateOjtCompletion(@ModelAttribute OJTPlanRequest request, BindingResult errors) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
//		ojtPlanValidator.validate(request, errors);

		if (errors.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, errors.getFieldErrors());
		}

		try {
			response = ojtPlanService.saveCandidateOjtCompletion(request);
		} catch (HandledException e) {
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.BAD_REQUEST, "Request Error");
		}

		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getdownLoadOJtCompletionCertificate")
	public ResponseEntity<?> getdownLoadOJtCompletionCertificate(@RequestParam Long ojtPlanCompletionId) {

		String path = LIVE_SERVER_PATH + "OJT" + File.separator + "OJT_COMPLETION" + File.separator
				+ ojtPlanCompletionId + "_attach.pdf";
		System.out.println("path" + path);
		File pdfFile = new File(path);
		if (!pdfFile.exists() || !pdfFile.isFile() || !pdfFile.canRead()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
		try {
			Resource resource = new FileSystemResource(pdfFile);
			// String contentType = MediaType.APPLICATION_PDF_VALUE; // Explicitly set
			// content type to PDF
			long contentLength = Files.size(pdfFile.toPath());
			HttpHeaders headers = new HttpHeaders();
			headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + pdfFile.getName());
			headers.add(HttpHeaders.CONTENT_LENGTH, String.valueOf(contentLength));
			return ResponseEntity.ok().headers(headers).contentType(MediaType.APPLICATION_PDF).body(resource);
		} catch (IOException e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}

	}

	// ojt verification*****Qteam*****************************

	@GetMapping("/getCandidateListForOjtVerification")
	public ResponseEntity<?> getCandidateListForOjtVerification(@RequestParam Long batchId) {

		Response<Map<String, Object>> response = ojtPlanService.getCandidateListForOjtVerification(batchId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getOjtPlanVerificationData")
	public ResponseEntity<?> getOjtPlanVerificationData(@RequestParam Long batchId) {

		Response<Map<String, Object>> response = ojtPlanService.getOjtPlanVerificationData(batchId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getBatchListForOjtVerificationByTrainingCenter")
	public ResponseEntity<?> getBatchListForOjtVerificationByTrainingCenter(@RequestParam Long trainingCenterId) {

		Response<Map<String, Object>> response = ojtPlanService
				.getBatchListForOjtVerificationByTrainingCenter(trainingCenterId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	/*** OJT Verification In Mobile App ***/

	@PostMapping("/getCompOjtSanctionOrder")
	public ResponseEntity<?> getCompOjtSanctionOrder(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = ojtPlanService.getCompOjtSanctionOrder(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getCompOjtTrainingCenter")
	public ResponseEntity<?> getCompOjtTrainingCenter(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = ojtPlanService.getCompOjtTrainingCenter(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getCompOjtBatch")
	public ResponseEntity<?> getCompOjtBatchList(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = ojtPlanService.getCompOjtBatchList(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/getOjtListByBatch")
	public ResponseEntity<?> getOjtListByBatchId(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = ojtPlanService.getCompleteOjtListByBatchId(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	
	@PostMapping("/getCandidateByOjt")
	public ResponseEntity<?> getCandidateByOjt(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = ojtPlanService.getCandidateListByOjt(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	

	@PostMapping("/getCompleteOjt")
	public ResponseEntity<?> getCompleteOjtByBatchId(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = ojtPlanService.getCompleteOjtByBatchId(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping(value = "/saveCandidateOjtVerification", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> saveCandidateOjtVerification(@ModelAttribute OJTPlanRequest request,
			BindingResult errors) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();

		if (errors.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, errors.getFieldErrors());
		}

		try {
			response = ojtPlanService.saveCandidateOjtVerification(request);
		} catch (HandledException e) {
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.BAD_REQUEST, "Request Error");
		}

		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/getCandidateOjtVerification")
	public ResponseEntity<?> getCandidateOjtVerification(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = ojtPlanService.getOjtVerificationByCandidateId(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/getOjtVerificationVideo")
	public ResponseEntity<InputStreamResource> getOjtVerificationVideo(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res)throws IOException {
		 
		return ojtPlanService.getOjtVerificationVideoByCandidateId(req, request, res);
	}
	
	 @GetMapping("/getOjtVerificationVideoByCandidateId/{candidateId}")
	    public ResponseEntity<InputStreamResource> getVideo(@PathVariable String candidateId) throws IOException {

	        return ojtPlanService.getVerificationVideoFile(candidateId);
	    }
	
	

}
