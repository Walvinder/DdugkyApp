package com.ddugky.fieldVerification;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ddugky.SecurtiyConfig.JwtHelper.HandledException;
import com.ddugky.fieldVarification.entity.CaptiveEmpanelmentVerificationBean;
import com.ddugky.helper.Request;
import com.ddugky.helper.Response;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@RestController
@RequestMapping("/ddugkyapp")
public class FieldVerificationController {

	@Autowired
	FieldVerificationService service;

	@Autowired
	FieldVerificationValidator fvValidator;

	//for testing
	@GetMapping("/test")
	public ResponseEntity<Response<Map<String, Object>>> test() {
		Response<Map<String, Object>> response = new Response<>();
		try {
			Map<String, Object> data = new HashMap<>();
			data.put("message", "Test API working successfully");
			List<Map<String, Object>> list = new ArrayList<>();
			list.add(data);
			response.setResponseCode(1);
			response.setResponseDesc("Success");
			response.setWrappedList(list);
		} catch (Exception e) {
			response.setResponseCode(2);
			response.setResponseDesc("Error: " + e.getMessage());
		}
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	//API for displaying Captive Empanelment PIA list for Field Varification
	@PostMapping("/getCaptivePiaList")
	public ResponseEntity<?> getCaptiveEmpanelmentList(
	        @RequestBody Request req, HttpServletRequest request, HttpServletResponse res) {

	    System.out.println("API Called: /getCaptivePiaList");

	    Response<Map<String, Object>> response = service.getCaptiveEmpanelmentPiaList(req, request, res);
	    return new ResponseEntity<>(response, HttpStatus.OK);
	}


	// 1. Component Organization Details
	@PostMapping("/getCaptiveOrganizationDetails")
	public ResponseEntity<?> getCaptiveOrganizationDetails(
	        @RequestBody Request req, HttpServletRequest request, HttpServletResponse res) {

	    System.out.println("API Called: /getCaptiveOrganizationDetails");

	    Response<Map<String, Object>> response = service.getCaptiveOrganizationDetails(req, request, res);
	    return new ResponseEntity<>(response, HttpStatus.OK);
	}


	// 2. Component Financial Details
	@PostMapping("/getCaptiveFinancialDetails")
	public ResponseEntity<?> getCaptiveFinancialDetails(
	        @RequestBody Request req, HttpServletRequest request, HttpServletResponse res) {

	    System.out.println("API Called: /getCaptiveFinancialDetails");

	    Response<Map<String, Object>> response = service.getCaptiveFinancialDetails(req, request, res);
	    return new ResponseEntity<>(response, HttpStatus.OK);
	}


	// 3. Component Training Details
	@PostMapping("/getCaptiveTrainingDetails")
	public ResponseEntity<?> getCaptiveTrainingDetails(
	        @RequestBody Request req, HttpServletRequest request, HttpServletResponse res) {

	    System.out.println("API Called: /getCaptiveTrainingDetails");

	    Response<Map<String, Object>> response = service.getCaptiveTrainingDetails(req, request, res);
	    return new ResponseEntity<>(response, HttpStatus.OK);
	}


	// 4. Component Training Infrastructure
	@PostMapping("/getCaptiveTrainingInfrastructure")
	public ResponseEntity<?> getCaptiveTrainingInfrastructureDetails(
	        @RequestBody Request req, HttpServletRequest request, HttpServletResponse res) {

	    System.out.println("API Called: /getCaptiveTrainingInfrastructure");

	    Response<Map<String, Object>> response = service.getCaptiveTrainingInfrastructureDetails(req, request, res);
	    return new ResponseEntity<>(response, HttpStatus.OK);
	}


	// 5. Component Assessment & Certification
	@PostMapping("/getCaptiveAssessmentCertification")
	public ResponseEntity<?> getCaptiveAssessmentCertification(
	        @RequestBody Request req, HttpServletRequest request, HttpServletResponse res) {

	    System.out.println("API Called: /getCaptiveAssessmentCertification");

	    Response<Map<String, Object>> response = service.getCaptiveAssessmentCertificationDetails(req, request, res);
	    return new ResponseEntity<>(response, HttpStatus.OK);
	}


	// 6. Component Placement
	@PostMapping("/getCaptivePlacementDetails")
	public ResponseEntity<?> getCaptivePlacementDetails(
	        @RequestBody Request req, HttpServletRequest request, HttpServletResponse res) {

	    System.out.println("API Called: /getCaptivePlacementDetails");

	    Response<Map<String, Object>> response = service.getCaptivePlacementDetails(req, request, res);
	    return new ResponseEntity<>(response, HttpStatus.OK);
	}

	
	@PostMapping("/insertCaptiveEmpanelmentVerification")
	public ResponseEntity<?> insertCaptiveEmpanelmentVerification(@RequestBody CaptiveEmpanelmentVerificationBean req, 
			HttpServletRequest request,
			HttpServletResponse res, BindingResult error) 
	{
		System.out.println("API Called: /insertCaptiveEmpanelmentVerification");
		
		// PRINT THE FULL REQUEST JSON
	    System.out.println("===== Incoming Request JSON =====");
	    try {
	        System.out.println(new ObjectMapper()
	                .writerWithDefaultPrettyPrinter()
	                .writeValueAsString(req));
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		fvValidator.validate(req, error);
		if (error.hasErrors()) {
			throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY, error.getFieldErrors());
		}
		Response<Map<String, Object>> response = service.insertCaptiveEmpanelmentVerification(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

}
