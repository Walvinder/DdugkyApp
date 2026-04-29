package com.ddugky.cbtApi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name="candidate_summative_details")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class CandidateSummativeDetailsEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "candidate_summative_details_id")
	 private Integer candidateSummativeDetailsId;

	private Integer batchId;		 
	private Integer courseId;		 

	private String entryType;		 
 
	private LocalDate dateAssessment;
	private String candidateId;
	private String approvalStatus;
	private String createdBy;
	private LocalDateTime createdOn;
	private String updatedBy;
	private LocalDateTime updatedOn;
	private String approvedBy;
	private LocalDateTime approvedOn;
    private String orgId;
    private String hrId;
    private String entityCode;
    private String candidateResult;
    private Double candidateTotalMarks;
    private Double candidateScore;
    		

}
