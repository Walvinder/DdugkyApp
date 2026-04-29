package com.ddugky.ojtPlan;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;



@Repository
public interface OJTPlanConfirmationRepository extends JpaRepository<OjtPlanConfirmationDdugkyEntity,Long>{


	
 
			 
			 @Query(value="SELECT   opd.ojt_plan_id, br.training_center_id, tc.training_center_name, opd.batch_id,   br.batch_reg_no, "
			 		+ "    br.no_of_candidate_in_batch AS batchSize, COUNT(cbmd.candidate_id) AS no_of_candidate_enrolled_in_batch, "
			 		+ "    br.batch_start_date, br.batch_end_date, opd.pia_name, opd.sanction_order,  opd.sanction_order_date,opd.employer_id,ed.employer_name\r\n"
			 		+  " FROM ojt_plan_ddugky opd JOIN ddugky_batch_registration br  ON br.batch_id = opd.batch_id "
			 		+ " JOIN training_centers tc "
			 		+ "    ON tc.id = br.training_center_id "
			 		+ " LEFT JOIN candidate_batch_mapping_ddugky cbmd "
			 		+ "  ON cbmd.batch_id = opd.batch_id "
			 		+ "	join employer_details_ddugky ed on   ed.id=opd.employer_id "
			 		+ " GROUP BY  opd.ojt_plan_id,   opd.batch_id,   br.batch_reg_no, "
			 		+ "    br.no_of_candidate_in_batch,  br.batch_start_date, "
			 		+ "    br.batch_end_date,   br.training_center_id, "
			 		+ "    tc.training_center_name,    opd.pia_name, "
			 		+ "    opd.sanction_order,  opd.sanction_order_date, "
			 		+ "	 opd.employer_id, ed.employer_name", nativeQuery = true)
			 List<Object[]>	 getOjtConfirmationList();
	
			
			
			    @Modifying
			    @Transactional
			    @Query(value = "DELETE FROM ojt_plan_confirmation_ddugky  where ojt_plan_confirmation_id=?1", nativeQuery = true)
			    void deleteOjtPlanConfirmationById(Long ojtplanConfirmationId);
		   	
		
		   	
		   	
		   
		   	  
			  
		    
}
