package com.ddugky.trainingCenter;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ddugky.helper.Request;
import com.ddugky.helper.Response;
import com.ddugky.trainingCenter.entity.TrainingCenterBean;
import com.ddugky.trainingCenter.validation.TrainingCenterCCTVComplianceValidation;
import com.ddugky.trainingCenter.validation.TrainingCenterElectricWiringValidation;
import com.ddugky.trainingCenter.validation.TrainingCenterGeneralValidation;
import com.ddugky.trainingCenter.validation.TrainingCenterSignagesAndInfoBoardsValidation;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/ddugkyapp")
public class TrainingCenterController {

	@Autowired
	TrainingCenterService service;

	@Autowired
	TrainingCenterValidator tcValidator;
	
	@Autowired
	TrainingCenterCCTVComplianceValidation tcCCTVValidator;
	
	@Autowired
	TrainingCenterElectricWiringValidation tcElectricValidator;
	
	@Autowired
	TrainingCenterGeneralValidation tcGeneralValidator;
	
	@Autowired
	TrainingCenterSignagesAndInfoBoardsValidation tcSignageValidator;

	@PostMapping("/getTrainingCenterList")
	public ResponseEntity<?> getTrainingCenterList(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getTrainingCenter(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/modulenforms")
	public ResponseEntity<?> getForms(@RequestBody Request req, HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getDdugkyModuleForm(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getTrainingCenterDtl")
	public ResponseEntity<?> getTrainingCenterDtl(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getTrainingCenterDtl(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getTrainingCenterVerificationList")
	public ResponseEntity<?> getTrainingCenterVerificationList(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getTrainingCenterVerification(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getTrainingCenterVerificationSRLM")
	public ResponseEntity<?> getTrainingCenterVerificationSRLM(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getTrainingCenterVerificationSRLM(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getTrainerCenterInfo")
	public ResponseEntity<?> getTrainerCenterInfoList(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getTrainerCenterInfoList(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getTCTrainerAndOtherStaffsList")
	public ResponseEntity<?> getTCTrainerAndOtherStaffsList(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getTrainingCenterTrainerAndOtherStaffs(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getTrainerCenterInfra")
	public ResponseEntity<?> getTrainerCenterInfraList(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getTrainerCenterInfraList(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getTcAcademicNonAcademicArea")
	public ResponseEntity<?> getTcAcademicNonAcademicAreaList(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getTcAcademicNonAcademicAreaList(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getTcToiletWashBasin")
	public ResponseEntity<?> getTcToiletWashBasinList(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getTcToiletWashBasinDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getDescriptionOtherArea")
	public ResponseEntity<?> getDescriptionOtherAreaDetails(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getDescriptionOtherAreaDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getTeachingLearningMaterial")
	public ResponseEntity<?> getTeachingLearningMaterialDetails(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getTeachingLearningMaterialDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getGeneralDetails")
	public ResponseEntity<?> getTcGeneralDetails(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getTcGeneralDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getElectricalWiringStandard")
	public ResponseEntity<?> getElectricalWiringStandardDetails(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getElectricalWiringStandardDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getSignagesAndInfoBoard")
	public ResponseEntity<?> getSignagesAndInfoBoardDetails(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getSignagesAndInfoBoardDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getIpEnabledcamera")
	public ResponseEntity<?> getIpEnabledcameraDetails(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getIpEnabledcameraDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getCommonEquipment")
	public ResponseEntity<?> getCommonEquipment(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getCommonEquipmentDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getAvailabilitySupportInfra")
	public ResponseEntity<?> getAvailabilitySupportInfraDetails(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getAvailabilitySupportInfraDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getAvailabilityStandardForms")
	public ResponseEntity<?> getAvailabilityStandardFormsDetails(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getAvailabilityStandardFormsDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/getAcademicRoomDetails")
	public ResponseEntity<?> getAcademicRoomDetails(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getAcademicRoomDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	
	@PostMapping("/getAcademicRoomTypes")
	public ResponseEntity<?> getAcademicRoomTypes(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getAcademicRoomTypes(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	
	
	@PostMapping("/getTcSectionStatus")
	public ResponseEntity<?> getTcSectionStatus(@RequestBody Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getTcSectionStatus(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/getFansCount")
	public ResponseEntity<?> getFansCount(@RequestBody TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getFansCount(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	/* ===================Insert APIs For Training Center======================= */

	@PostMapping("/insertCCTVCompliance")
	public ResponseEntity<?> insertCCTVCompliance(@RequestBody TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res, BindingResult error) {
		/*tcCCTVValidator.validate(req, error);
		if (error.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, error.getFieldErrors());
		}*/
		Response<Map<String, Object>> response = service.insertCCTVCompliance(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertTcElectricWiringStandard")
	public ResponseEntity<?> insertTcElectricWiringStandard(@RequestBody TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res, BindingResult error) {
		/*tcElectricValidator.validate(req, error);
		if (error.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, error.getFieldErrors());
		}*/
		Response<Map<String, Object>> response = service.insertTcElectricWiringStandard(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertTcGeneralDetails")
	public ResponseEntity<?> insertTcGeneralDetails(@RequestBody TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res, BindingResult error) {
		/*tcGeneralValidator.validate(req, error);
		if (error.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, error.getFieldErrors());
		}*/
		Response<Map<String, Object>> response = service.insertTcGeneralDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertTcSignagesInfoBoard")
	public ResponseEntity<?> saveTrainingCenterSignagesInfoBoard(@RequestBody TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res, BindingResult error) {
		/*tcSignageValidator.validate(req, error);
		if (error.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, error.getFieldErrors());
		}*/
		Response<Map<String, Object>> response = service.saveTrainingCenterSignagesInfoBoard(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertTcCommonEquipment")
	public ResponseEntity<?> insertTcCommonEquipment(@RequestBody TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res, BindingResult error) {
		/*tcValidator.validate(req, error);
		if (error.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, error.getFieldErrors());
		}*/
		Response<Map<String, Object>> response = service.insertTcCommonEquipment(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertTcBasicInfo")
	public ResponseEntity<?> insertTcBasicInformation(@RequestBody TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res, BindingResult error) {
		/*tcValidator.validate(req, error);
		if (error.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, error.getFieldErrors());
		}*/
		Response<Map<String, Object>> response = service.insertTcBasicInfo(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertTcAvailabilitySupportInfra")
	public ResponseEntity<?> insertTcAvailabilitySupportInfra(@RequestBody TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res, BindingResult error) {
		/*tcValidator.validate(req, error);
		if (error.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, error.getFieldErrors());
		}*/
		Response<Map<String, Object>> response = service.insertTcAvailabilitySupportInfra(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertTcDescriptionOtherAreas")
	public ResponseEntity<?> insertTcDescriptionOtherAreas(@RequestBody TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res, BindingResult error) {
		/*tcValidator.validate(req, error);
		if (error.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, error.getFieldErrors());
		}*/
		Response<Map<String, Object>> response = service.insertTcDescriptionOtherAreas(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertTcToiletsWashBasins")
	public ResponseEntity<?> insertTcToiletsWashBasinsDetails(@RequestBody TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res, BindingResult error) {
		/*tcValidator.validate(req, error);
		if (error.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, error.getFieldErrors());
		}*/
		Response<Map<String, Object>> response = service.insertTcToiletsWashBasinsDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertTcAcademicAreaDetailsTheoryClassRoom")
	public ResponseEntity<?> insertTcAcademicAreaDetailsTheoryClassRoom(@RequestBody TrainingCenterBean req,
			HttpServletRequest request, HttpServletResponse res, BindingResult error) {
		/*tcValidator.validate(req, error);
		if (error.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, error.getFieldErrors());
		}*/
		Response<Map<String, Object>> response = service.insertTcAcademicAreaDetailsTheoryClassRoom(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/trainingCenterFinalInsert")
	public ResponseEntity<?> trainingCenterFinalInsert(@RequestBody TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res, BindingResult error) {
		/*tcValidator.validate(req, error);
		if (error.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, error.getFieldErrors());
		}*/
		Response<Map<String, Object>> response = service.trainingCenterFinalInsert(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertQTeamVerification")
	public ResponseEntity<?> insertQTeamVerification(@RequestBody TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res, BindingResult error) {
		/*tcValidator.validate(req, error);
		if (error.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, error.getFieldErrors());
		}*/
		Response<Map<String, Object>> response = service.insertQTeamVerification(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@PostMapping("/insertSrlmVerification")
	public ResponseEntity<?> insertSrlmVerification(@RequestBody TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res, BindingResult error) {
		/*tcValidator.validate(req, error);
		if (error.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, error.getFieldErrors());
		}*/
		Response<Map<String, Object>> response = service.insertSrlmVerification(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	
	@PostMapping("/deleteAcademicRoom")
	public ResponseEntity<?> deleteAcademicRoomDetails(@RequestBody TrainingCenterBean req, HttpServletRequest request,
			HttpServletResponse res, BindingResult error) {
		/*tcValidator.validate(req, error);
		if (error.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, error.getFieldErrors());
		}*/
		Response<Map<String, Object>> response = service.deleteAcademicRoomDetails(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

}









