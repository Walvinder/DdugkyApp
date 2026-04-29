package com.ddugky.helper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.Data;

@Data
public class Response<T> {

	private List<T> wrappedList = new ArrayList<T>();
	private Map<String, String> errorsMap = new HashMap<String, String>();
	private Integer responseCode;
	private String responseDesc;
	private int facilityId;
	private String resultImage;

	public Response() {
	}

	public Response(List<T> wrappedList) {
		this.wrappedList = wrappedList;
	}

	public Response(List<T> wrappedList, Map<String, String> errorsMap) {
		this.wrappedList = wrappedList;
		this.errorsMap = errorsMap;
	}

	public Response(List<T> wrappedList, Map<String, String> errorsMap, Integer responseCode, String responseDesc,
			int facilityId, String resultImage) {
		super();
		this.wrappedList = wrappedList;
		this.errorsMap = errorsMap;
		this.responseCode = responseCode;
		this.responseDesc = responseDesc;
		this.facilityId = facilityId;
		this.resultImage = resultImage;
	}

	@Override
	public String toString() {
		return "Response [wrappedList=" + wrappedList + ", errorsMap=" + errorsMap + ", responseCode=" + responseCode
				+ ", responseDesc=" + responseDesc + ", facilityId=" + facilityId + ", resultImage=" + resultImage
				+ "]";
	}

	

}
