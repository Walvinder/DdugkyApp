package com.ddugky.inspection.repository;

import java.util.List;
import java.util.stream.Stream;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.TrainerClassObservationInspection;

import jakarta.transaction.Transactional;

public interface TrainerClassObservationInspectionRepository
		extends JpaRepository<TrainerClassObservationInspection, Long> {

	@Query(value = """
			select distinct id, so.name, case when domain_non_domain_code = 'domain' then domain_non_domain_code 
			else column_non_domain_trainer end as subject from ddugky_inspection_trainer_class_observation tco 
			left join ddugky_batch_trainer_detail bt on bt.trainer_code = tco.trainer_code 
			left join stakeholder_onboarding so on bt.trainer_code = so.stakeholder_onboarding_id 
			where tco.inspection_id = ?1 and tco.org_id = ?2
						""", nativeQuery = true)
	List<Object[]> getTrainerClassObservationSubjectList(int inspectionId, String orgId);

	@Modifying
	@Transactional
	@Query(value = "delete from ddugky_inspection_trainer_class_observation where id = ?1", nativeQuery = true)
	int deleteTrainerClassObservationSubject(int subjectId);

	@Query(value = "select * from ddugky_inspection_trainer_class_observation where inspection_id = ?1 and trainer_code = ?2 ", nativeQuery = true)
	TrainerClassObservationInspection getInstanceById(int inspectionId, int trainerCode);

	@Query(value = """
			SELECT COUNT(trainer_code) = ?1 AS trainerexists FROM ddugky_inspection_trainer_class_observation 
			WHERE inspection_id = ?2 AND org_id = ?3
						""", nativeQuery = true)
	boolean checkTrainerClassObservation(int trainerCount, int inspectionId, String orgId);

	@Query(value = "select login_id, aadhar_no, candidate_name from mst_candidate_adhaar_details", nativeQuery = true)
	Stream<Object[]> streamCandidateSubjectData();

}
