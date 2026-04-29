package com.ddugky.login;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class LoginRequest {
	
	private String loginId;
	private String password;
	private String imeiNo;	
	private String appVersion ;
	private String deviceName ;
	private String nonce ;

}
