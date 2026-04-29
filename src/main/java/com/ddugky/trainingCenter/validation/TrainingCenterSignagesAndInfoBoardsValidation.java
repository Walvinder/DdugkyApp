package com.ddugky.trainingCenter.validation;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;

import com.ddugky.trainingCenter.entity.TrainingCenterBean;

@Component
public class TrainingCenterSignagesAndInfoBoardsValidation {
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
		
		if(req.getTcNameBoard() == null || req.getTcNameBoard().trim().isEmpty()|| !req.getTcNameBoard().trim().equals("Yes") || !req.getTcNameBoard().trim().equals("No")) {
			errorMsg.append("<br> * Please select training center name board(SF-4.2B).");
			errorFlag = true;
		}
		
		if(req.getTcNameBoard().trim().equals("Yes")) {
			if(req.getTcNameBoardImage() == null || req.getTcNameBoardImage().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo of training center name board(SF-4.2B).");
				errorFlag = true;
			}
		}
		
		if(req.getActivityAchievmentBoard() == null || req.getActivityAchievmentBoard().trim().isEmpty()|| !req.getActivityAchievmentBoard().trim().equals("Yes") || !req.getActivityAchievmentBoard().trim().equals("No")) {
			errorMsg.append("<br> * Please select activity summary and achievement board(SF-4.2D).");
			errorFlag = true;
		}
		
		if(req.getActivityAchievmentBoard().trim().equals("Yes")) {
			if(req.getActivityAchievmentBoardImage() == null || req.getActivityAchievmentBoardImage().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo of activity summary and achievement board(SF-4.2D).");
				errorFlag = true;
			}
		}
		
		if(req.getStudentEntitlementResponsibilityBoard() == null || req.getStudentEntitlementResponsibilityBoard().trim().isEmpty()|| !req.getStudentEntitlementResponsibilityBoard().trim().equals("Yes") || !req.getStudentEntitlementResponsibilityBoard().trim().equals("No")) {
			errorMsg.append("<br> * Please select student entitlement & responsibilities board(SF-4.2M).");
			errorFlag = true;
		}
		
		if(req.getStudentEntitlementResponsibilityBoard().trim().equals("Yes")) {
			if(req.getStudentEntitlementResponsibilityBoardImage() == null || req.getStudentEntitlementResponsibilityBoardImage().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo of student entitlement & responsibilities board(SF-4.2M).");
				errorFlag = true;
			}
		}
		
		if(req.getContactDetailImpPeople() == null || req.getContactDetailImpPeople().trim().isEmpty()|| !req.getContactDetailImpPeople().trim().equals("Yes") || !req.getContactDetailImpPeople().trim().equals("No")) {
			errorMsg.append("<br> * Please select contact details of important people(SF-4.2E).");
			errorFlag = true;
		}
		
		if(req.getContactDetailImpPeople().trim().equals("Yes")) {
			if(req.getContactDetailImpPeopleImage() == null || req.getContactDetailImpPeopleImage().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo of contact details of important people(SF-4.2E).");
				errorFlag = true;
			}
		}
		
		if(req.getBasicInfoBoard() == null || req.getBasicInfoBoard().trim().isEmpty()|| !req.getBasicInfoBoard().trim().equals("Yes") || !req.getBasicInfoBoard().trim().equals("No")) {
			errorMsg.append("<br> * Please select basic information board at training center(SF-4.2G).");
			errorFlag = true;
		}
		
		if(req.getBasicInfoBoard().trim().equals("Yes")) {
			if(req.getBasicInfoBoardImage() == null || req.getBasicInfoBoardImage().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo of basic information board at training center(SF-4.2G).");
				errorFlag = true;
			}
		}
		
		if(req.getCodeConductBoard() == null || req.getCodeConductBoard().trim().isEmpty()|| !req.getCodeConductBoard().trim().equals("Yes") || !req.getCodeConductBoard().trim().equals("No")) {
			errorMsg.append("<br> * Please select code of conduct board for candidates(SF-4.2J).");
			errorFlag = true;
		}
		
		if(req.getCodeConductBoard().trim().equals("Yes")) {
			if(req.getCodeConductBoardImage() == null || req.getCodeConductBoardImage().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo of code of conduct board for candidates(SF-4.2J).");
				errorFlag = true;
			}
		}
		
		if(req.getStudentAttendanceEntitlementBoard() == null || req.getStudentAttendanceEntitlementBoard().trim().isEmpty()|| !req.getStudentAttendanceEntitlementBoard().trim().equals("Yes") || !req.getStudentAttendanceEntitlementBoard().trim().equals("No")) {
			errorMsg.append("<br> * Please select student attendance & entitlement summary info board(SF-4.2N).");
			errorFlag = true;
		}
		
		if(req.getStudentAttendanceEntitlementBoard().trim().equals("Yes")) {
			if(req.getStudentAttendanceEntitlementBoardImage() == null || req.getStudentAttendanceEntitlementBoardImage().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo of student attendance & entitlement summary info board(SF-4.2N).");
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
