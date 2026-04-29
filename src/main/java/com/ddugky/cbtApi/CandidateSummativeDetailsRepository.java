package com.ddugky.cbtApi;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface CandidateSummativeDetailsRepository extends JpaRepository<CandidateSummativeDetailsEntity, Integer> {

	boolean existsByCandidateId(String candidateId);
	
    @Query(value = """
        select 
            ec.batch as batchId,
            cr.id as courseId,
            cr.trade_name as course_name,
            cr.entry_type as entryType,
            pd.start_date as startDate,
            pd.end_date as endDate,
            pd.org_id as orgId,
            pd.hr_id as hrId
        from exam_set es
        join exam_creation ec on ec.id = es.exam_id
        join course_registration cr on ec.course_type = cr.trade_code
        join program_details pd on ec.batch = cast(pd.batch_id as varchar)
        where es.candidate_id = :candidateId  and lower(cr.valid_status)='active'
        """, nativeQuery = true)
    Optional<CandidateSummativeDetailsProjection>
    fetchCandidateSummativeDetails(@Param("candidateId") String candidateId);
}
