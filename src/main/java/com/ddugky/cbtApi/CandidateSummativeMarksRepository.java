package com.ddugky.cbtApi;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CandidateSummativeMarksRepository extends JpaRepository<CandidateSummativeMarksEntity, Integer> {
	
    @Query(value = """
        select a.secured_marks as securedMarks,
               (select nos_id
                from nos_module_detail
                where nos_code = a.nos_code
                order by created_on desc
                limit 1) as nosModuleCode
        from (
            select qd.nos_code,
                   cast(sum(
                       case
                           when sad.answer_submitted = qd.ans_key
                           then sad.mark_per_question
                           else 0
                       end
                   ) as integer) as secured_marks
            from submitted_answer_details sad
            join candidate_answers_submission_detail casd
                on sad.submission_id = casd.id
            left join qbdata_verified qd
                on sad.question_id = cast(qd.id as varchar)
            where casd.candidate_id = :candidateId
              and casd.id = (
                  select id
                  from candidate_answers_submission_detail
                  where candidate_id = :candidateId
                  order by created_on desc
                  limit 1
              )
            group by qd.nos_code
        ) a
        """, nativeQuery = true)
    List<CandidateSummativeMarksProjection>
    fetchCandidateSummativeMarks(@Param("candidateId") String candidateId);
}
