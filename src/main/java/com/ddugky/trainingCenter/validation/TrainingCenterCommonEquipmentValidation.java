package com.ddugky.trainingCenter.validation;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;

import com.ddugky.trainingCenter.entity.TrainingCenterBean;

@Component
public class TrainingCenterCommonEquipmentValidation {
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
		
		if(req.getElectricalPowerBackup() == null || req.getElectricalPowerBackup().trim().isEmpty()|| !req.getElectricalPowerBackup().trim().equals("Yes") || !req.getElectricalPowerBackup().trim().equals("No")) {
			errorMsg.append("<br> * Please select electrical power backup.");
			errorFlag = true;
		}
		
		if(req.getElectricalPowerBackup().trim().equals("Yes")) {
			if(req.getElectricalPowerBackupAttachment() == null || req.getElectricalPowerBackupAttachment().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo of electrical power backup.");
				errorFlag = true;
			}
		}
		
		if(req.getBiometricDeviceInstall() == null || req.getBiometricDeviceInstall().trim().isEmpty()) {
			errorMsg.append("<br> * Please enter installation of biometric devices.");
			errorFlag = true;
		}
		
		
		if(req.getBiometricDeviceInstallImage() == null || req.getBiometricDeviceInstallImage().trim().isEmpty()) {
			errorMsg.append("<br> * Please click photo of installation of biometric devices.");
			errorFlag = true;
		}
		
		if(req.getCctvMonitorInstall() == null || req.getCctvMonitorInstall().trim().isEmpty()|| !req.getCctvMonitorInstall().trim().equals("Yes") || !req.getCctvMonitorInstall().trim().equals("No")) {
			errorMsg.append("<br> * Please select installation of CCTV monitor.");
			errorFlag = true;
		}
		
		if(req.getCctvMonitorInstall().trim().equals("Yes")) {
			if(req.getCctvMonitorInstallImage() == null || req.getCctvMonitorInstallImage().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo of installation of CCTV monitor.");
				errorFlag = true;
			}
		}
		
		
		if(req.getDocumentStorageSecuring() == null || req.getDocumentStorageSecuring().trim().isEmpty()|| !req.getDocumentStorageSecuring().trim().equals("Yes") || !req.getDocumentStorageSecuring().trim().equals("No")) {
			errorMsg.append("<br> * Please select storage place for securing documents.");
			errorFlag = true;
		}
		
		if(req.getDocumentStorageSecuring().trim().equals("Yes")) {
			if(req.getDocumentStorageSecuringImage() == null || req.getDocumentStorageSecuringImage().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo of storage place for securing documents.");
				errorFlag = true;
			}
		}
		
		if(req.getPrinterScanner() == null || req.getPrinterScanner().trim().isEmpty()) {
			errorMsg.append("<br> * Please enter number of printer cum scanner.");
			errorFlag = true;
		}
		
		if(req.getPrinterScannerlImage() == null || req.getPrinterScannerlImage().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo of printer cum scanner.");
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
