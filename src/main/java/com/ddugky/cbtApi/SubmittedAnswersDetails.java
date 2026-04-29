package com.ddugky.cbtApi;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "submitted_answer_details")
public class SubmittedAnswersDetails {
	
	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	 	@Column(name = "id")
	    private Long id;
	 	
	 	@Column(name = "question_id")
	    private String questionId;
	 	
	 	@Column(name = "answer_submitted")
	    private String answerGiven;
	 	
	 	 @ManyToOne
		 @JoinColumn(name = "submission_id")
		 private CandidateAnswersSubmissionDetails submission;
	 	 	
	 	@Column(name = "category")
	    private String category;
	 	
	 	 @Column(name = "created_on", columnDefinition = "timestamp default now()")
	     private LocalDateTime createdOn;

	     @Column(name = "answer_given_set_id")
	     private String answerGivenSetId;
	     
	     @Column(name = "mark_per_question")
	     private BigDecimal markPerQuestion;
}
