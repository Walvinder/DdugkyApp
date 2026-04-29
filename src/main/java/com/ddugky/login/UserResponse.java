package com.ddugky.login;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {
	
	private String userName;
	private String levelName;
	private String lastSuccessLogin;
	private String lastFailedLogin;
	private Integer unSuccessLoginAttempt;
	private String stateName;
	private String districtName;
	private String blockName;

}
