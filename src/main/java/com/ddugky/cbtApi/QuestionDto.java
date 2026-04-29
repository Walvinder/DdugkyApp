package com.ddugky.cbtApi;

import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class QuestionDto {
	 @JsonProperty("question_id")
	    private String questionId;

	    @JsonProperty("question_value")
	    private String questionValue;

	    @JsonProperty("option")
	    private List<Options> options;
	    
	    @JsonProperty("marks_per_qs")
	     private BigDecimal markPerQuestion;
}
