package com.ddugky.fieldVarification;

import java.util.Map;

import com.ddugky.fieldVarification.entity.CaptiveEmpanelmentVerificationBean;
import com.ddugky.helper.Request;
import com.ddugky.helper.Response;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface FieldVerificationService {
	

	public Response<Map<String, Object>> getCaptiveEmpanelmentPiaList(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getCaptiveOrganizationDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getCaptiveFinancialDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getCaptiveTrainingDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> getCaptiveTrainingInfrastructureDetails(Request req,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> getCaptiveAssessmentCertificationDetails(Request req,
			HttpServletRequest request, HttpServletResponse res);

	public Response<Map<String, Object>> getCaptivePlacementDetails(Request req, HttpServletRequest request,
			HttpServletResponse res);

	public Response<Map<String, Object>> insertCaptiveEmpanelmentVerification(CaptiveEmpanelmentVerificationBean req,
			HttpServletRequest request, HttpServletResponse res);


}
