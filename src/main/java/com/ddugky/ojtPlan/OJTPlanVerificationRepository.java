package com.ddugky.ojtPlan;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;



@Repository
public interface OJTPlanVerificationRepository extends JpaRepository<OjtPlanVerificationDdugkyEntity,Long>{

	 @Query(value="SELECT    bm.candidate_id,    mcd.candidate_name,opc.ojt_plan_completion_id,opc.ojt_plan_confirmation_id,opc.ojt_plan_id "
	 		+ " FROM ddugky_batch_candidate_mapping bm "
	 		+ "JOIN mst_candidate_adhaar_details mcd  ON mcd.login_id = bm.candidate_id "
	 		+ "LEFT JOIN ojt_plan_completion_ddugky opc "
	 		+ "  ON opc.batch_id = bm.batch_id   AND opc.candidate_id = bm.candidate_id "
	 		+ "WHERE bm.batch_id = ?1  AND NOT EXISTS ( SELECT candidate_id   FROM ojt_plan_verification_ddugky cf   WHERE cf.candidate_id = bm.candidate_id  AND cf.status = 'Y'  )", nativeQuery = true)
		 List<Object[]> getCandidateListForOjtVerification(Long batchId);
		 
	
		 
		 @Query(value="select opvd.sanction_order, opvd.training_center_id, opvd.batch_id, opvd.candidate_id, opvd.is_daily_attendance_recorded, opvd.is_ojt_conducted_same_domain , "
		 		+ " opvd.is_ojt_conducted_aclp , opvd.is_candidate_available, mcd.candidate_name ,mcd.date_of_birth,mcd.gender ,tc.training_center_name,dbr.batch_reg_no ,dbr.trade_code_id,cr.trade_name from ojt_plan_verification_ddugky opvd  "
		 		+ " JOIN mst_candidate_adhaar_details mcd  ON mcd.login_id = opvd.candidate_id "
		 		+ " join training_centers tc on tc.id=opvd.training_center_id "
		 		+ " join ddugky_batch_registration dbr on dbr.batch_id=opvd.batch_id "
		 		+ " join course_registration cr on cr.id=dbr.trade_code_id "
		 		+ " where opvd.org_id=?1 and opvd.batch_id=?2", nativeQuery = true)
		 List<Object[]> getOjtPlanVerificationData(String orgId,Long batchId);


		OjtPlanVerificationDdugkyEntity findByCandidateId(String candidateId);

		@Query(value = "select * from ojt_plan_verification_ddugky where ojt_plan_id = ?1 and candidate_id = ?2", nativeQuery = true)
		OjtPlanVerificationDdugkyEntity getOjtVerificationInstance(Long ojtPlanId, String candidateId);
										   	  
		    
}
