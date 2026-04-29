package com.ddugky.cbtApi;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExamSetQuestionId implements Serializable {

	private static final long serialVersionUID = 1L;

	@Column(name = "exam_set_id")
    private Long examSetId;

    @Column(name = "question_id")
    private Long questionId;
}
