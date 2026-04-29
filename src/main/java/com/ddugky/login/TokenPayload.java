package com.ddugky.login;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TokenPayload {
	
	private String loginId;
	private String levelCd;
	private String levelRoleCd;
	private String entityCode;
	private String orgId ;
	private String hrId ;
	private String institute ;
	private String traingCenterCode ;
	private String imeiNo;
	
	
	
	
	
	
	
	
	
}
