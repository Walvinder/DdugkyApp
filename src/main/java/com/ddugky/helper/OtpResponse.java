package com.ddugky.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OtpResponse<T> {
	private Integer responseCode;
	private String responseDesc;
	private String responseFlag;
	
}
