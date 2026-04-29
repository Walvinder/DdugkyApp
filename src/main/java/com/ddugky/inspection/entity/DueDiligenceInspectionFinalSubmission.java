package com.ddugky.inspection.entity;

import java.sql.Timestamp;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "due_diligence_inspection_final_submission")
public class DueDiligenceInspectionFinalSubmission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "inspection_id")
    private Integer inspectionId;

    @Column(name = "training_center_id")
    private Integer trainingCenterId;

    @Column(name = "inspected_by")
    private String inspectedBy;

    @Column(name = "inspection_date")
    private LocalDate inspectionDate;

    @Column(name = "final_remark")
    private String finalRemark;

    @Column(name = "total_advisory_raised")
    private Integer totalAdvisoryRaised;

	@Column(name = "level_cd")
	private String levelCd;
	
	@Column(name="org_id")
	private String orgId;
	
	@Column(name="hr_id")
	private int hrId;
	
	@Column(name="entity_code")
	private String entityCode;

    @Column(name = "created_on")
    private Timestamp createdOn;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "updated_on")
    private Timestamp updatedOn;

    @Column(name = "updated_by")
    private String updatedBy;
}
