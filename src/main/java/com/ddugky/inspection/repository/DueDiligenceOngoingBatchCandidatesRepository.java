package com.ddugky.inspection.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.DueDiligenceOngoingBatchCandidates;

public interface DueDiligenceOngoingBatchCandidatesRepository
		extends JpaRepository<DueDiligenceOngoingBatchCandidates, Long> {

	@Query(value = "select exists (select 1 from inspection_ongoing_batch_candidate_details where inspection_id = ?1 and batch_id = ?2 and org_id = ?3)", nativeQuery = true)
	boolean candidateExistsOrNot(int inspectionId, int batchId, String orgId);
}
