package com.ddugky.inspection.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "ddugky_inspection_prevoius_due_diligence")
public class PreviousDueDiligenceInspection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "inspection_id")
    private int inspectionId;
    
    @Column(name = "training_center_id")
	private int trainingCenterId;

    @Column(name = "question_id")
    private int questionId;

    @Column(name = "answer")
    private String answer;

    @Column(name = "remark")
    private String remark;

    @Column(name = "pia_remark")
    private String piaRemark;

    @Column(name = "status")
    private int status;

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