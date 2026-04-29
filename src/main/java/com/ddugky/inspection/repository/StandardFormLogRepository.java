package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.StandardFormLog;

public interface StandardFormLogRepository extends JpaRepository<StandardFormLog, Long> {

	@Query(value = """
			select id, inspection_id, question_id, answer, remark, level_cd, org_id, hr_id, entity_code, created_on, created_by 
			from ddugky_inspection_standard_form  where inspection_id = ?1
						""", nativeQuery = true)
	List<Object[]> getStandardFormsAvailabilityList(int inspectionId);

	@Query(value = """
			select * from ddugky_inspection_standard_form_log where inspection_id = ?1 and question_id = ?2
			""", nativeQuery = true)
	StandardFormLog getInstanceByIds(int inspectionId, int questionId);

}
