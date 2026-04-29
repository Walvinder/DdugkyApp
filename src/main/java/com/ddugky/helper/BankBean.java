package com.ddugky.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankBean {
	private String ifscCode;
	private String appVersion;
	private String imeiNo;
	private String login;

}
