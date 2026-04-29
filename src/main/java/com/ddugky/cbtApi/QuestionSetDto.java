package com.ddugky.cbtApi;

import java.sql.Timestamp;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class QuestionSetDto {
	 @JsonProperty("exam_id")
	    private String examId;

	    @JsonProperty("candidate_id")
	    private String candidateId;

	    @JsonProperty("question_set_id")
	    private String questionSetId;

	    @JsonProperty("batch_id")
	    private String batchId;

	    @JsonProperty("exam_date_time")
	    private Timestamp examDateTime;

	    @JsonProperty("question")
	    private List<QuestionDto> questions;
}
