package com.ddugky.ojtPlan;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

@Component("ojtPlanValidator")
public class OJTPlanValidator implements Validator{
	
	
	@Autowired 
	OJTPlanService ojtPlanService;

	@Override
	public boolean supports(Class<?> paramClass) {
		// TODO Auto-generated method stub
		return OJTPlanRequest.class.isAssignableFrom(paramClass);
	}

	@Override
	public void validate(Object target, Errors errors) {
		OJTPlanRequest ojtPlanReq = (OJTPlanRequest) target;		
		//boolean errorFlag = false;
		StringBuilder errorMsg = new StringBuilder();
		//LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	
			
			
			
			
			
			if(ojtPlanReq.getBatchId()==null || ojtPlanReq.getBatchId().equals(" ")) {
				errorMsg.append("<br> *Batch is required");
				//errorFlag = true;
			}
			if(ojtPlanReq.getNoOfCandidates()==null  || ojtPlanReq.getNoOfCandidates().equals(" ")) {
				errorMsg.append("<br> *No of Candidates is required");
				//errorFlag = true;
			}
		
			
	      Long totalCandidate=		ojtPlanService.findTotalCandidate(ojtPlanReq.getBatchId());
	      Long sumOfAllCandidates=0L;
	      if(totalCandidate!=null) {
	    	  sumOfAllCandidates=totalCandidate+ojtPlanReq.getNoOfCandidates();
				if(sumOfAllCandidates>ojtPlanReq.getNoOfCandidatesForOjt()) {
					errorMsg.append("<br> *Total No of Candidates  should not be greater than no of Candidates for OJT");
					//errorFlag = true;	
				}
	      }
				
			if (errorMsg.length() != 0)
			{
				System.out.println(errorMsg);
				errors.rejectValue("errorMsg", "invalid", new Object[] { "errorMsg" }, errorMsg.toString());
			}
		}
	


	}


