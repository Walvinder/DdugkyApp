package com.ddugky.trainingCenter.validation;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;

import com.ddugky.trainingCenter.entity.TrainingCenterBean;

@Component
public class TrainingCenterCCTVComplianceValidation {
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
		
		if((req.getCentralMonitor() == null ||  req.getCentralMonitor().trim().isEmpty()) && (!req.getCentralMonitor().trim().equals("Yes") && !req.getCentralMonitor().trim().equals("No"))) {
			errorMsg.append("<br> * Please select central monitor accessible to center incharge.");
			errorFlag = true;
		}
		
		if(req.getCentralMonitor().trim().equals("Yes")) {
			if(req.getCentralMonitorFile() == null || req.getCentralMonitorFile().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo for central monitor accessible to center incharge.");
				errorFlag = true;
			}
		}
		
		if(req.getIpEnabled()==null && req.getIpEnabled().trim().isEmpty() && !req.getIpEnabled().trim().equals("Yes") && !req.getIpEnabled().trim().equals("No")) {
			errorMsg.append("<br> * Please select IP enabled.");
			errorFlag = true;
		}
		
		if(req.getResolution() ==null && req.getResolution().trim().isEmpty() && !req.getResolution().trim().equals("Yes") && !req.getResolution().trim().equals("No")) {
			errorMsg.append("<br> * Please select resolution- 1080p HD @25 FPS or better.");
			errorFlag = true;
		}
		
		if(req.getVideoStream() ==null && req.getVideoStream().trim().isEmpty() && !req.getVideoStream().trim().equals("Yes") && !req.getVideoStream().trim().equals("No")) {
			errorMsg.append("<br> * Please select video stream - dual H.264 or better.");
			errorFlag = true;
		}
		
		if(req.getRemoteAccessBrowser() ==null && req.getRemoteAccessBrowser().trim().isEmpty() && !req.getRemoteAccessBrowser().trim().equals("Yes") && !req.getRemoteAccessBrowser().trim().equals("No")) {
			errorMsg.append("<br> * Please select remote access - via web browser for configuration, viewing & control.");
			errorFlag = true;
		}
		
		if(req.getSimultaneousAccess() ==null && req.getSimultaneousAccess().trim().isEmpty() && !req.getSimultaneousAccess().trim().equals("Yes") && !req.getSimultaneousAccess().trim().equals("No")) {
			errorMsg.append("<br> * Please select remote access - minimum 10 users simultaneously.");
			errorFlag = true;
		}
		
		if(req.getSupportedProtocols() ==null && req.getSupportedProtocols().trim().isEmpty() && !req.getSupportedProtocols().trim().equals("Yes") && !req.getSupportedProtocols().trim().equals("No")) {
			errorMsg.append("<br> * Please select supported protocols - IPv4, HTTP, TCP, RTSP, RTP, ICMP, UDP, DNS, DHCP etc.");
			errorFlag = true;
		}
		
		if(req.getColorVideoAudio() ==null && req.getColorVideoAudio().trim().isEmpty() && !req.getColorVideoAudio().trim().equals("Yes") && !req.getColorVideoAudio().trim().equals("No")) {
			errorMsg.append("<br> * Please select colour video with audio");
			errorFlag = true;
		}
		
		if(req.getStorageFacility() ==null && req.getStorageFacility().trim().isEmpty() && !req.getStorageFacility().trim().equals("Yes") && !req.getStorageFacility().trim().equals("No")) {
			errorMsg.append("<br> * Please select storage facility to keep recording till project closure.");
			errorFlag = true;
		}
		
		if(req.getCctvConformance() ==null && req.getCctvConformance().trim().isEmpty() && !req.getCctvConformance().trim().equals("Yes") && !req.getCctvConformance().trim().equals("No")) {
			errorMsg.append("<br> * Please select conformance of CCTV to DDU-GKY as per chapter 5 of SOP.");
			errorFlag = true;
		}
		
		if(req.getCctvConformance().trim().equals("Yes")) {
			if(req.getCctvConformanceFile() == null || req.getCctvConformanceFile().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo conformance of CCTV to DDU-GKY as per chapter 5 of SOP.");
				errorFlag = true;
			}
		}

		if(req.getCctvStorage() ==null && req.getCctvStorage().trim().isEmpty() && !req.getCctvStorage().trim().equals("Yes") && !req.getCctvStorage().trim().equals("No")) {
			errorMsg.append("<br> * Please select storage of CCTV recorded material.");
			errorFlag = true;
		}
		
		if(req.getCctvStorage().trim().equals("Yes")) {
			if(req.getCctvStorageFile() == null || req.getCctvStorageFile().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo storage of CCTV recorded material.");
				errorFlag = true;
			}
		}
		
		if(req.getDvrStaticIp() ==null && req.getDvrStaticIp().trim().isEmpty() && !req.getDvrStaticIp().trim().equals("Yes") && !req.getDvrStaticIp().trim().equals("No")) {
			errorMsg.append("<br> * Please select DVR connected to working static IP as per SF 5.2B.");
			errorFlag = true;
		}
		
		if(req.getDvrStaticIp().trim().equals("Yes")) {
			if(req.getDvrStaticIpFile() == null && req.getDvrStaticIpFile().trim().isEmpty()) {
				errorMsg.append("<br> * Please click photo DVR connected to working static IP as per SF 5.2B.");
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













