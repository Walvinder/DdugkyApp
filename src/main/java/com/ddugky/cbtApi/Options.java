package com.ddugky.cbtApi;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class Options {
	 @JsonProperty("option_key")
	 public String option_key;
	 
	 @JsonProperty("option_value")
	    public String option_value;
	    
	    public Options(String option_key,String option_value) {
	    	this.option_key = option_key;
	    	this.option_value = option_value;
	    }
}
