package com.ddugky.cbtApi;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface ExamRepo extends JpaRepository<ExamEntity, Long> {
//    List<ExamEntity> findAllByUserType(@Param("userType") String userType);
	@Query(value = "select exam_id from exam_set where candidate_id=:candidateId limit 1", nativeQuery = true)
    Long getExamIdByCandidateId(@Param("candidateId") String candidateId);
	
	  @Query(value = "SELECT set_id FROM exam_set where candidate_id =:candidateId limit 1", nativeQuery = true)
	    String getQuesSetIdByCandidateId(@Param("candidateId") String candidateId);
	
	@NativeQuery("""
            SELECT ex.id, ex.batch, ex.date_of_exam, ex.rseti, mr.role_name AS user_type , s.state_name AS state, ed.qualification_name AS course_type\s
                FROM exam_creation ex\s
                JOIN mst_state s ON ex.state = s.state_code\s
                JOIN edp_programs ed ON ex.course_type = ed.qualification_code\s
                JOIN mst_role mr ON ex.user_type = mr.role_cd::varchar
            WHERE ex.user_type = :userType;
            """)
    List<ExamEntity> findAllByUserTypeToDTO(@Param("userType") String userType);

    @NativeQuery("""
            SELECT ex.id,ex.batch,ex.date_of_exam,ex.rseti, mr.role_name AS user_type , s.state_name AS state, ed.qualification_name AS course_type FROM exam_creation ex
                JOIN mst_state s ON ex.state = s.state_code\s
                JOIN edp_programs ed ON ex.course_type = ed.qualification_code\s
                JOIN mst_role mr ON ex.user_type = mr.role_cd::varchar
            WHERE ex.id=:id
            """)
    Optional<ExamEntity> findExamById(@Param("id") Long id );
    
    @NativeQuery("""
            SELECT ex.*
            FROM exam_creation ex
            WHERE ex.id = :examId
              AND EXISTS (
                  SELECT 1
                  FROM exam_set es
                  WHERE es.exam_id = ex.id
                    AND es.candidate_id = :candidateId
              )
            """)
    Optional<ExamEntity> findExamByIdAndCandidateId(@Param("examId") Long examId,
                                                    @Param("candidateId") String candidateId);

    @Query(
        value = "SELECT update_examset_marks(:examId, :candidateId)",
        nativeQuery = true
    )
    void updateMarkQuestionWise(
        @Param("examId") Long examId,
        @Param("candidateId") String candidateId
    );
    
    @Query(value = """
    	    SELECT
    	        eq.question_order        AS questionOrder,
    	        eq.marks_per_qs		 	 AS markPerQs,
    	        es.set_id				 AS setId,
    	        q_base.id                AS baseQuestionId,
    	        COALESCE(q_lang.id, q_base.id) AS questionId,
    	        q_base.q_id              AS qId,
    	        COALESCE(q_lang.file_id, q_base.file_id) AS fileId,
    	        COALESCE(q_lang.question, q_base.question) AS question,
    	        COALESCE(q_lang.option1, q_base.option1) AS option1,
    	        COALESCE(q_lang.option2, q_base.option2) AS option2,
    	        COALESCE(q_lang.option3, q_base.option3) AS option3,
    	        COALESCE(q_lang.option4, q_base.option4) AS option4,
    	        COALESCE(q_lang.ans_key, q_base.ans_key) AS ansKey
    	    FROM exam_set es
    	    JOIN examset_questions eq
    	        ON eq.exam_set_id = es.id
    	    JOIN qbdata_verified q_base
    	        ON q_base.id = eq.question_id
    	       AND q_base.language = 'en'
    	    LEFT JOIN qbdata_verified q_lang
    	        ON q_lang.q_id = q_base.q_id
    	       AND q_lang.file_id = q_base.file_id
    	       AND q_lang.language = :language
    	    WHERE es.exam_id = :examId
    	      AND es.candidate_id = :candidateId
    	    ORDER BY eq.question_order
    	""", nativeQuery = true)
    	List<ExamQuestionLangProjection> fetchQuestionsWithLanguage(
    	        @Param("examId") Long examId,
    	        @Param("candidateId") String candidateId,
    	        @Param("language") String language
    	);
}
