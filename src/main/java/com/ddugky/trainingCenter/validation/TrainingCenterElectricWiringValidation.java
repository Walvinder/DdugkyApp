package com.ddugky.trainingCenter.validation;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;

import com.ddugky.trainingCenter.entity.TrainingCenterBean;

@Component
public class TrainingCenterElectricWiringValidation {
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
		
		if(req.getWireSecurity() == null || req.getWireSecurity().trim().isEmpty()|| !req.getWireSecurity().trim().equals("Yes") || !req.getWireSecurity().trim().equals("No")) {
			errorMsg.append("<br> * Please select securing of wires.");
			errorFlag = true;
		}
		
		if(req.getWireSecurity().trim().equals("Yes")) {
			if(req.getWireSecurityImage() == null || req.getWireSecurityImage().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo of securing of wires.");
				errorFlag = true;
			}
		}
		
		if(req.getSwitchBoard() == null || req.getSwitchBoard().trim().isEmpty()|| !req.getSwitchBoard().trim().equals("Yes") || !req.getSwitchBoard().trim().equals("No")) {
			errorMsg.append("<br> * Please select switch boards & panel boards.");
			errorFlag = true;
		}
		
		if(req.getSwitchBoard().trim().equals("Yes")) {
			if(req.getSwitchBoardImage() == null || req.getSwitchBoardImage().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo of switch boards & panel boards.");
				errorFlag = true;
			}
		}
		

		if (!errorFlag) {

		}

		if (errorMsg.length() != 0) {
			System.out.println(errorMsg);
			error.rejectValue("errorMsg", "invalid", new Object[] { "errorMsg" }, errorMsg.toString());
		}

	}

}
