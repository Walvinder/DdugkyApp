package com.ddugky.cbtApi;


	
	import jakarta.validation.Valid;
	import jakarta.validation.constraints.NotBlank;
	import jakarta.validation.constraints.NotEmpty;
	import jakarta.validation.constraints.NotNull;
	import lombok.Data;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

	@Data
	public class CandidateAnswersDTO {

	    @JsonProperty("cand_id")
	    @NotBlank(message = "Candidate Id is blank or invalid key name")
	    private String cand_id;

	    @JsonProperty("batch_id")
	    @NotBlank(message = "Batch Id is blank or invalid key name")
	    private String batch_id;

	    @JsonProperty("exam_id")
	    @NotBlank(message = "Exam Id is blank or invalid key name")
	    private String exam_id;

	    @JsonProperty("question_set_id")
	    @NotBlank(message = "Question Set Id is blank or invalid key name")
	    private String question_set_id;

	    @JsonProperty("Ques_and_ans")
	    @NotNull(message = "Answers list cannot be null")
	    @NotEmpty(message = "Answers list cannot be empty")
	    @Valid   
	    private List<QuestionAnswer> Ques_and_ans;
	}

