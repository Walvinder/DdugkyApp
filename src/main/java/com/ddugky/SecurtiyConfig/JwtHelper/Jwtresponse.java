package com.ddugky.SecurtiyConfig.JwtHelper;

import java.util.List;
import java.util.Map;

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
public class Jwtresponse {
	
	private String jwtToken ;
	
	private String accessToken;
	private String isMultipleLevel;
	private List<Map<String,Object>> levels;
	private Integer responseCode;
	private String responseDesc;

}
