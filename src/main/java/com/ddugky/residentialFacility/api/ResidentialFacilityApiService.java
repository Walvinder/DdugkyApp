package com.ddugky.residentialFacility.api;

import java.util.Map;

import com.ddugky.helper.Response;

public interface ResidentialFacilityApiService {

	Response<Map<String, Object>> getResFacilityData(String type, String commonVar1, String commonVar2);

	Response<Map<String, Object>> getFacilityData(Integer facilityId);

	Response<Map<String, Object>> getDataAtQTeam();

	Response<Map<String, Object>> getDataAtSrlm();

}
