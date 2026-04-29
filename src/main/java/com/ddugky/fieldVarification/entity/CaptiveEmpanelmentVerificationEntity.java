package com.ddugky.fieldVarification.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "captive_empanelment_verification", schema = "public")
public class CaptiveEmpanelmentVerificationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cev_id")
    private Integer cevId;

    @Column(name = "login_id", length = 50)
    private String loginId;

    @Column(name = "prn_no", length = 50)
    private String prnNo;

    @Column(name = "capt_empanelment_id")
    private Integer captEmpanelmentId;

    @Column(name = "app_version", length = 10)
    private String appVersion;

    @Column(name = "section_name", length = 100)
    private String sectionName;

    @Column(name = "org_manpower", length = 200)
    private String orgManpower;

    @Column(name = "tra_turnover", length = 200)
    private String traTurnover;

    @Column(name = "tra_networth", length = 200)
    private String traNetworth;

    @Column(name = "train_infra_attachments_self_declaration", length = 200)
    private String trainInfraAttachmentsSelfDeclaration;

    @Column(name = "train_infra_attachments_training_centre_file", length = 200)
    private String trainInfraAttachmentsTrainingCentreFile;

    @Column(name = "field_visit_coordinates_latitude", length = 200)
    private String fieldVisitCoordinatesLatitude;

    @Column(name = "field_visit_coordinates_longitude", length = 200)
    private String fieldVisitCoordinatesLongitude;

    @Column(name = "created_on")
    private LocalDateTime createdOn;

    @Column(name = "created_by", length = 255)
    private String createdBy;

    @Column(name = "updated_on")
    private LocalDateTime updatedOn;

    @Column(name = "updated_by", length = 255)
    private String updatedBy;
    
    @Column(name = "comment", length = 255)
    private String comment;

	
}

