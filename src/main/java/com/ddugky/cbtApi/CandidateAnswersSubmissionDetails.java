package com.ddugky.cbtApi;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "candidate_answers_submission_detail")
public class CandidateAnswersSubmissionDetails {
	
		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
		@Column(name = "id")
	    private Long id;
	    
		@Column(name = "candidate_id")
	    private String candidateId;
		 
		@Column(name = "batch_id")
	    private String batchId;
		 
		@Column(name = "exam_id")
	    private String examId;
		 
		@Column(name = "question_set_id")
	    private String questionSetId;
		
		@Column(name = "attendance")
	    private String attendance;
		
		@Column(name = "exam_completion_flag")
	    private boolean examCompletionFlag;
		
		@Column(name = "answer_given_set_id")
	    private String answerGivenSetId;
		
		 @Column(name = "created_on")
	     private LocalDateTime createdOn;

	    @OneToMany(mappedBy = "submission", cascade = CascadeType.ALL)
	    private List<SubmittedAnswersDetails> answers = new ArrayList<>();

		
}
