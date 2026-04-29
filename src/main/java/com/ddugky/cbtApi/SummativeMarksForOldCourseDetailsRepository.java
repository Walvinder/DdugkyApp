package com.ddugky.cbtApi;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SummativeMarksForOldCourseDetailsRepository extends JpaRepository<SummativeMarksOldCourseDetailsEntity, Integer>{
	 @Query(value = """
			 WITH latest_submission AS (
    SELECT id
    FROM candidate_answers_submission_detail
    WHERE candidate_id =:candidateId
    ORDER BY created_on DESC
    LIMIT 1
),
question_classification AS (
    SELECT
        qdv.id AS question_id,
        esq.marks_per_qs
    FROM exam_set es
    JOIN examset_questions esq
        ON esq.exam_set_id = es.id
    JOIN qbdata_verified qdv
        ON qdv.id = esq.question_id
    JOIN qp_pc_distribution qpd
        ON qpd.qp_code = qdv.qp_code
    WHERE es.candidate_id =:candidateId
)
SELECT
   CAST( SUM(
        CASE
            WHEN sad.answer_submitted = qdv.ans_key
                THEN qc.marks_per_qs
            ELSE 0
        END
    ) as DOUBLE PRECISION) AS total_marks_secured
FROM submitted_answer_details sad
JOIN latest_submission ls
    ON sad.submission_id = ls.id
JOIN qbdata_verified qdv
    ON sad.question_id = CAST(qdv.id AS character varying)
JOIN question_classification qc
    ON qc.question_id = qdv.id			  
			         """, nativeQuery = true)
Double fetchCandidateSummativeMarksForOldCourses(@Param("candidateId") String candidateId);


}
