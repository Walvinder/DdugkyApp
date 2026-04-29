package com.ddugky.inspection.entity;

import java.sql.Timestamp;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "ddugky_inspection_candidate_entitlements_distribution_log")
public class CandidateEntitlementsDistributionLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "entitlements_distribution_id")
    private Integer entitlementsDistributionId;

    @Column(name = "inspection_id")
    private Integer inspectionId;

    @Column(name = "batch_id")
    private Integer batchId;

    @Column(name = "candidate_id")
    private String candidateId;

    @Column(name = "question_id")
    private Integer questionId;

    @Column(name = "answer")
    private String answer;

    @Column(name = "remark")
    private String remark;

    @Column(name = "op_remark")
    private String opRemark;

    @Column(name = "op_closed_by ")
    private String opClosedBy;

    @Column(name = "op_closed_on ")
    private Timestamp opClosedOn;

    @Column(name = "qteam_remark")
    private String qteamRemark;

    @Column(name = "qteam_closed_by")
    private String qteamClosedBy;

    @Column(name = "qteam_closed_on")
    private Timestamp qteamClosedOn;

    @Column(name = "srlm_remark ")
    private String srlmRemark ;

    @Column(name = "srlm_closed_by")
    private String srlmClosedBy;

    @Column(name = "srlm_closed_on")
    private Timestamp srlmClosedOn;

    @Column(name = "proof_attachment")
    private String proofAttachment;

    @Column(name = "inspection_status")
    private String inspectionStatus;

    @Column(name = "submitted_from")
    private String submittedFrom;

    @Column(name = "advisory_closed_from")
    private String advisoryClosedFrom;

    @Column(name = "level_cd")
    private String levelCd;

    @Column(name = "org_id")
    private String orgId;

    @Column(name = "hr_id")
    private Integer hrId;

    @Column(name = "entity_code")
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