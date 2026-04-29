package com.ddugky.attendance;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ddugky.helper.Request;
import com.ddugky.helper.Response;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/ddugkyapp")
public class AttendanceController {
	@Autowired
	AttendanceService service;
	
	@PostMapping("/onGoingBatchList")
	public ResponseEntity<?> getGetOngoingBatchList(@RequestBody Request req, HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getGetOngoingBatchList(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/onGoingBatchCandidateList")
	public ResponseEntity<?> getOngoingBatchCandidateListByBatchId(@RequestBody Request req, HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getOngoingBatchCandidateListByBatchId(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/attandanceCheck")
	public ResponseEntity<?> candidateAttandanceCheck(@RequestBody AttendanceBean req, HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.candidateAttandanceCheck(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/insertAttandance")
	public ResponseEntity<?> saveCandidateAttandance(@RequestBody AttendanceBean req, HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.insertCandidateAttandanceCheck(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/onGoingBatchFaculty")
	public ResponseEntity<?> getOnGoingBatchFaculty(@RequestBody Request req, HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.getOngoingBatchFaculty(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}
	
	@PostMapping("/insertFacultyAttandance")
	public ResponseEntity<?> saveFacultyAttandance(@RequestBody AttendanceBean req, HttpServletRequest request, HttpServletResponse res) {
		Response<Map<String, Object>> response = service.insertFacultyAttandanceCheck(req, request, res);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

}
