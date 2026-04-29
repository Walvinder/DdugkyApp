package com.ddugky.attendance;

import java.util.Map;

import com.ddugky.helper.Request;
import com.ddugky.helper.Response;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface AttendanceService {

	public Response<Map<String, Object>> getGetOngoingBatchList(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getOngoingBatchCandidateListByBatchId(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> candidateAttandanceCheck(AttendanceBean req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> insertCandidateAttandanceCheck(AttendanceBean req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getOngoingBatchFaculty(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> insertFacultyAttandanceCheck(AttendanceBean req, HttpServletRequest request,
			HttpServletResponse res);

}
