package com.ddugky.cbtApi;

import lombok.Data;

@Data
public class ApiResponse {
	private int responseCode;
    private String message;

    public ApiResponse(int responseCode, String message) {
        this.responseCode = responseCode;
        this.message = message;
    }
}
