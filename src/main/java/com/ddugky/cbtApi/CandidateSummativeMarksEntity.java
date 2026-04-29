package com.ddugky.cbtApi;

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
@Table(name="summative_marks_details")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CandidateSummativeMarksEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "summative_marks_id")
	private Integer summativeMarksId;
	
    @Column(
            name = "candidate_summative_details_id",
            nullable = false
        )
        private Integer candidateSummativeDetailsId;

	private String nosModuleCode;
	private double theory;
	private double practical;
	private double project;
	private double viva;
	private double totalMarks;
	private String approvalStatus;
	private String createdBy;
	private LocalDateTime createdOn;
	private String updatedBy;
	private LocalDateTime updatedOn;
	private String approvedBy;
	private LocalDateTime approvedOn;
    private String nosResult;

}
