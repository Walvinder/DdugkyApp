package com.ddugky.cbtApi;

import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class QuestionAnswer {
	 @JsonProperty("question_id")
	    @NotBlank(message = "Question Id is blank or invalid key name")
	    private String question_id;

	    @JsonProperty("answer_given")
	    @NotBlank(message = "Answer is blank or invalid key name")
	    private String answer_given;

	    @JsonProperty("category")
	    @NotBlank(message = "Category is blank or invalid key name")
	    private String category;

	    @JsonProperty("marks_per_qs")
	    @NotNull(message = "Marks per question is null or invalid key name")
	    private BigDecimal markPerQuestion;
}
