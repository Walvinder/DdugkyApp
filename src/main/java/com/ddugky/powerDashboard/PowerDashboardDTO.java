package com.ddugky.powerDashboard;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
@Data
public class PowerDashboardDTO {

	@JsonProperty("candidate_id")
    private String candidateId;

	 @JsonProperty("institute_id")
	    private Integer instituteId;

	    @JsonProperty("batch_id")
	    private Integer batchId;
   
	    @JsonProperty("candidate_name")
	    private String candidateName;

	    @JsonProperty("org_id")
	    private String orgId;
	    
	    @JsonProperty("roll_no")
	    private Integer rollNo;

	    @JsonProperty("poverty_status")
	    private String cbmPovertyStatus;

	    @JsonProperty("residential_status")
	    private String residentialStatus;
	    
	    @JsonProperty("login_id")
	    private String loginId;

	    @JsonProperty("date_of_birth")
	    private LocalDate dateOfBirth;

	    @JsonProperty("gender")
	    private String gender;

	    @JsonProperty("state_code")
	    private String stateCode;

	    @JsonProperty("is_face_registered")
	    private String isFaceRegistered;

	    @JsonProperty("registered_from")
	    private String registeredFrom;

	    // candidate_user_profile
	    @JsonProperty("is_minority")
	    private String isMinority;

	    @JsonProperty("intrested_trade")
	    private String intrestedTrade;

	    @JsonProperty("marital_status")
	    private String maritalStatus;

	    @JsonProperty("cup_poverty_status")
	    private String cupPovertyStatus;

	   
}
