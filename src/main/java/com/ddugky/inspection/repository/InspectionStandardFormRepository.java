package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.InspectionStandardForm;

public interface InspectionStandardFormRepository extends JpaRepository<InspectionStandardForm, Long> {

	@Query(value = "select * from ddugky_inspection_standard_form where inspection_id = ?1 and question_id = ?2", nativeQuery = true)
	InspectionStandardForm getInstanceById(int inspectionId, int questionId);

	@Query(value = "select inspection_id, question_id, answer, remark from ddugky_inspection_standard_form where inspection_id = ?1 and org_id = ?2 order by question_id asc", nativeQuery = true)
	List<Object[]> getInspectionStandardFormList(int inspectionId, String orgId);

	@Query(value = """
			select count(DISTINCT question_id) = 45 allQuestionExists from ddugky_inspection_standard_form where inspection_id = ?1 AND org_id = ?2
			""", nativeQuery = true)
	boolean checkDocumentsStandardFormsAvailability(int inspectionId, String orgId);

}
