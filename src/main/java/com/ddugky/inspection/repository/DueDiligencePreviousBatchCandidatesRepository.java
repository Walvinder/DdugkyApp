package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.DueDiligencePreviousBatchCandidates;

public interface DueDiligencePreviousBatchCandidatesRepository extends JpaRepository<DueDiligencePreviousBatchCandidates, Long> {

	@Query(value = "select exists (select 1 from inspection_previous_batch_candidate_details where inspection_id = ?1 and org_id = ?2 and batch_id = ?3)", nativeQuery = true)
	boolean candidateExistsOrNot(int inspectionId, String orgId, int batchId);

	@Query(value = """
			select pip_cert, attachment_id, cad.aadhar_state_name, up.is_pip FROM candidate_attachment ca 
			left join mst_candidate_adhaar_details cad on ca.login_id=cad.login_id 
			left join candidate_user_profile up on ca.login_id=up.login_id 
			WHERE ca.login_id = ?1  and pip_cert is not null ORDER BY ca.created_on DESC LIMIT 1
			""", nativeQuery = true)
	public List<Object[]> getCandidatePipCert(String loginid);

	@Query(value = """
			select pmayg_attachment, attachment_id, cad.aadhar_state_name, up.is_pmayg FROM candidate_attachment ca 
			left join mst_candidate_adhaar_details cad on ca.login_id=cad.login_id 
			left join candidate_user_profile up on ca.login_id=up.login_id 
			WHERE ca.login_id = ?1  and pmayg_attachment is not null ORDER BY ca.created_on DESC LIMIT 1
			""", nativeQuery = true)
	public List<Object[]> getCandidatePmaygCert(String loginid);

	@Query(value = """
			select shg_image, attachment_id, cad.aadhar_state_name, up.is_shg FROM candidate_attachment ca  
			left join mst_candidate_adhaar_details cad on ca.login_id=cad.login_id 
			left join candidate_user_profile up on ca.login_id=up.login_id 
			WHERE ca.login_id = ?1  and shg_image is not null ORDER BY ca.created_on DESC LIMIT 1
			""", nativeQuery = true)
	public List<Object[]> getCandidateSHGImage(String loginid);
	
	@Query(value = """
			select category_cert, attachment_id, cad.aadhar_state_name, CASE WHEN up.cast_category in ('ST', 'SC','OBC') THEN 'Yes' 
			ELSE 'NO' END castcategory FROM candidate_attachment ca 
			left join mst_candidate_adhaar_details cad on ca.login_id =cad.login_id   
			left join candidate_user_profile up on ca.login_id=up.login_id 
			WHERE ca.login_id = ?1 and category_cert is not null ORDER BY ca.created_on DESC LIMIT 1;
			""", nativeQuery = true)
	public List<Object[]> getCandidateCategoryCertificate(String loginid);

	@Query(value = """
			select minority_cert, attachment_id, cad.aadhar_state_name, up.is_minority FROM candidate_attachment ca 
			left join mst_candidate_adhaar_details cad on ca.login_id =cad.login_id 
			left join candidate_user_profile up on ca.login_id=up.login_id 
			WHERE ca.login_id = ?1 and minority_cert is not null ORDER BY ca.created_on DESC LIMIT 1
			""", nativeQuery = true)
	public List<Object[]> getCandidateMinorityCertificate(String loginid);

	@Query(value = """
			select disablity_cert, attachment_id, cad.aadhar_state_name, up.is_disability FROM candidate_attachment ca 
			left join mst_candidate_adhaar_details cad on ca.login_id =cad.login_id 
			left join candidate_user_profile up on ca.login_id=up.login_id 
			WHERE ca.login_id = ?1 and disablity_cert is not null ORDER BY ca.created_on DESC LIMIT 1
			""", nativeQuery = true)
	public List<Object[]> getCandidateDisabilityCertificate(String loginid);

	@Query(value = """
			select narega_card, attachment_id, cad.aadhar_state_name, up.is_nrega FROM candidate_attachment ca 
			left join mst_candidate_adhaar_details cad on ca.login_id =cad.login_id
			left join candidate_user_profile up on ca.login_id=up.login_id 
			WHERE ca.login_id = ?1 and narega_card is not null ORDER BY ca.created_on DESC LIMIT 1
			""", nativeQuery = true)
	public List<Object[]> getCandidateNaregaCard(String loginid);

	@Query(value = """
			select ration_card, attachment_id, cad.aadhar_state_name, up.antyodaya FROM candidate_attachment ca 
			left join mst_candidate_adhaar_details cad on ca.login_id =cad.login_id 
			left join candidate_user_profile up on ca.login_id=up.login_id 
			WHERE ca.login_id = ?1 and ration_card is not null ORDER BY ca.created_on DESC LIMIT 1 
			""", nativeQuery = true)
	public List<Object[]> getCandidateRationCard(String loginid);

	@Query(value = """
			select rsby_card, attachment_id, cad.aadhar_state_name, up.is_rsby FROM candidate_attachment ca 
			left join mst_candidate_adhaar_details cad on ca.login_id =cad.login_id 
			left join candidate_user_profile up on ca.login_id=up.login_id 
			WHERE ca.login_id = ?1 and rsby_card is not null ORDER BY ca.created_on DESC LIMIT 1
			""", nativeQuery = true)
	public List<Object[]> getCandidateRsbyCard(String loginid);
	
}
