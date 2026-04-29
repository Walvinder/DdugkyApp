package com.ddugky.trainingCenter.validation;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;

import com.ddugky.trainingCenter.entity.TrainingCenterBean;

@Component
public class TrainingCenterGeneralValidation {
	public boolean supports(Class<?> paramClass) {
		return TrainingCenterBean.class.isAssignableFrom(paramClass);
	}

	public void validate(Object target, Errors error) {
		boolean errorFlag = false;
		TrainingCenterBean req = (TrainingCenterBean) target;
		StringBuilder errorMsg = new StringBuilder();
		
		if(req.getTcId() == null || req.getTcId().trim().isEmpty()) {
			errorMsg.append("<br> * Training center with invalid Id.");
			errorFlag = true;
		}
		
		if(req.getSanctionOrder() == null || req.getSanctionOrder().trim().isEmpty()) {
			errorMsg.append("<br> * Invalid sanction order for the training center.");
			errorFlag = true;
		}
		
		if(req.getSignLeakages() == null || req.getSignLeakages().trim().isEmpty()|| !req.getSignLeakages().trim().equals("Yes") || !req.getSignLeakages().trim().equals("No")) {
			errorMsg.append("<br> * Please select visible signs of leakages from walls and roof(RCC & Non-RCC).");
			errorFlag = true;
		}
		
		if(req.getSignLeakages().trim().equals("Yes")) {
			if(req.getSignLeakagesImage() == null || req.getSignLeakagesImage().trim().isEmpty()) {
				errorMsg.append("<br> * Please upload photo of visible signs of leakages from walls and roof(RCC & Non-RCC).");
				errorFlag = true;
			}
		}
		
		if(req.getStairsProtection() == null || req.getStairsProtection().trim().isEmpty()|| !req.getStairsProtection().trim().equals("Yes") || !req.getStairsProtection().trim().equals("No")) {
			errorMsg.append("<br> * Please select protection of stairs, balconies and other locations.");
			errorFlag = true;
		}
		
		if(req.getStairsProtection().trim().equals("Yes")) {
			if(req.getStairsProtectionImage() == null || req.getStairsProtectionImage().trim().isEmpty()) {
				errorMsg.append("<br> * Please upload photo of protection of stairs, balconies and other locations.");
				errorFlag = true;
			}
		}

		if(req.getDduConformance() == null || req.getDduConformance().trim().isEmpty()|| !req.getDduConformance().trim().equals("Yes") || !req.getDduConformance().trim().equals("No")) {
			errorMsg.append("<br> * Please select conformance to DDU-GKY look and feel standards(4.2.1).");
			errorFlag = true;
		}
		
		if(req.getCenterSafety() == null || req.getCenterSafety().trim().isEmpty()|| !req.getCenterSafety().trim().equals("Yes") || !req.getCenterSafety().trim().equals("No")) {
			errorMsg.append("<br> * Please select can the candidates safely come to the center when training is conducted.");
			errorFlag = true;
		}

		if (!errorFlag) {

		}

		if (errorMsg.length() != 0) {
			System.out.println(errorMsg);
			error.rejectValue("errorMsg", "invalid", new Object[] { "errorMsg" }, errorMsg.toString());
		}

	}

}
