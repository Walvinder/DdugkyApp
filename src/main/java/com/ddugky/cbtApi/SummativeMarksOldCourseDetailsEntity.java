package com.ddugky.cbtApi;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "summative_marks_old_course_details", schema = "public")
public class SummativeMarksOldCourseDetailsEntity {

    @Id
    @GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = "summative_marks_seq"
    )
    @SequenceGenerator(
        name = "summative_marks_seq",
        sequenceName = "summative_marks_old_courses_id_seq",
        allocationSize = 1
    )
    @Column(name = "summative_marks_old_course_id")
    private Integer summativeMarksOldCourseId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "candidate_summative_details_id",
        referencedColumnName = "candidate_summative_details_id"
    )
    private CandidateSummativeDetailsEntity candidateSummativeDetails;

    @Column(name = "theory")
    private Double theory;

    @Column(name = "practical")
    private Double practical;

    @Column(name = "project")
    private Double project;

    @Column(name = "viva")
    private Double viva;

    @Column(name = "total_marks")
    private Double totalMarks;

    @Column(name = "approval_status")
    private String approvalStatus;

    @Column(name = "old_course_result")
    private String oldCourseResult;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_on")
    private LocalDateTime createdOn;

    @Column(name = "approved_by")
    private String approvedBy;

    @Column(name = "approved_on")
    private LocalDateTime approvedOn;

    @Column(name = "updated_by")
    private String updatedBy;

    @Column(name = "updated_on")
    private LocalDateTime updatedOn;

}
