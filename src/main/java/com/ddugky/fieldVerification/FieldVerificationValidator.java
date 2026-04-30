package com.ddugky.fieldVerification;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import com.ddugky.fieldVarification.entity.CaptiveEmpanelmentVerificationBean;


@Component
public class FieldVerificationValidator implements Validator {

	public boolean supports(Class<?> paramClass) {
		return CaptiveEmpanelmentVerificationBean.class.isAssignableFrom(paramClass);
	}

	public void validate(Object target, Errors error) {
		boolean errorFlag = false;
	//	TrainingCenterBean req = (TrainingCenterBean) target;
		StringBuilder errorMsg = new StringBuilder();
		
		/*if(req.getCctvConformanceFile()==null || req.getCctvConformanceFile().trim().isEmpty()) {
			errorMsg.append("<br> * Please upload CCTV conformance image.");
			errorFlag = true;
		}*/

		if (!errorFlag) {

		}

		if (errorMsg.length() != 0) {
			System.out.println(errorMsg);
			error.rejectValue("errorMsg", "invalid", new Object[] { "errorMsg" }, errorMsg.toString());
		}

	}

}
