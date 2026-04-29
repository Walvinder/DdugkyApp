package com.ddugky.cbtApi;

import java.math.BigDecimal;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "examset_questions")
@Data
public class ExamSetQuestion {

	@EmbeddedId
    private ExamSetQuestionId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("examSetId")
    @JoinColumn(name = "exam_set_id", nullable = false)
    private ExamSet examSet;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("questionId")
    @JoinColumn(name = "question_id", nullable = false)
    private FileEntity_Verified question;

    @Column(name = "question_order", nullable = false)
    private Integer questionOrder;

    @Column(name = "marks_per_qs", precision = 3, scale = 1)
    private BigDecimal marksPerQs;
}
