package com.ddugky.login;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseDto {
	private String accessToken;
	private Integer responseCode;
	private String responseDesc;
	private String nonce;

	private UserBasicInfoDetails userBasicDtls;
	
	
	
	
	
	
}
