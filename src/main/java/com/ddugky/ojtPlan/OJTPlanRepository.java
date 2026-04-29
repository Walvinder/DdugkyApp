package com.ddugky.ojtPlan;

import java.math.BigInteger;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface OJTPlanRepository extends JpaRepository<OjtPlanDdugkyEntity, Long> {

	@Query(value = "select sod.sanction_order_id,sod.project_id,sod.state_name,p.state_code,p.ojt ,  TO_CHAR(p.created_on, 'DD/MM/YYYY') AS sanctionOrderDate,sod.pia_name  from sanction_order_details sod "
			+ "join project_registration p  on p.project_id=sod.project_id "
			+ "where sod.prn=?1 and p.ojt!=0 ", nativeQuery = true)
	List<Object[]> getSanctionOrderList(String prn);

	@Query(value = "select sod.sanction_order_id,sod.project_id,sod.state_name,p.state_code,p.ojt ,  TO_CHAR(p.created_on, 'DD/MM/YYYY') AS sanctionOrderDate,sod.pia_name "
			+ "             from sanction_order_details sod 	join project_registration p  on p.project_id=sod.project_id  "
			+ "	   	   		where sod.sanction_order_id=?1", nativeQuery = true)
	List<Object[]> getSanctionOrderData(String sanctionOrder);

//	   	   	@Query(value="SELECT b.batch_id, b.training_center_id, b.batch_start_date, b.batch_expected_end_date, b.batch_freeeze_date, b.batch_size, b.class_duration_per_day_hour, b.ojt_start_date, b.ojt_end_date, b.no_of_candidates_for_ojt, b.remaining_candidate_for_ojt, "
//	   	   			+ "b.total_ojt_duration_in_hour, b.sanction_order, b.pia_code,b.hr_id, b.org_id, b.entity_code,  "
//	   	   			+ "b.created_on, b.created_by, b.updated_on, b.updated_by, b.status, b.batch_reg_no,tc.training_center_name,md.district_name	 "
//	   	   			+ "FROM public.batch_ddugky b "
//	   	   			+ "join training_centers tc on tc.id=b.training_center_id "
//	   	   			+ "join mst_district md on md.district_code=tc.district_code "
//	   	   			+ "where b.sanction_order=?1 ", nativeQuery = true)
//	   	       List<Object[]> getBatchList(String sanctionOrder);

	@Query(value = "SELECT b.batch_id, b.traning_center_id, b.batch_start_date, b.batch_end_date,  b.ojt_start_date, "
			+ "b.ojt_end_date, (    SELECT COUNT(*)     FROM ddugky_batch_candidate_mapping bcm "
			+ "        WHERE bcm.batch_id = b.batch_id  "
			+ "    ) AS no_of_candidate_in_batch, b.aclp_code, b.duration, " + " b.sanction_order,  "
			+ " b.batch_reg_no,tc.training_center_name,md.district_name	, b.batch_freeze_date  "
			+ "FROM public.ddugky_batch_registration b " + "join training_centers tc on tc.id=b.traning_center_id "
			+ "join mst_district md on md.district_code=tc.district_code "
			+ "where b.sanction_order=?1", nativeQuery = true)
	List<Object[]> getBatchList(String sanctionOrder);

	@Query(value = "select id,course_name,duration from mst_non_domain_trade_course order by id", nativeQuery = true)
	List<Object[]> getNonDomainTradList(BigInteger curriculumId);

	@Query(value = "select state_code,state_name  from mst_state order by state_name", nativeQuery = true)
	List<Object[]> getStateList();

	@Query(value = "select * from mst_nature_of_training where id=1 ", nativeQuery = true)
	List<Object[]> getNatureOfTraining();

	/*
	 * @Query(value =
	 * "SELECT id, employer_name, employer_address, department, supervisor_name, contact_no FROM public.employer_details_ddugky order by  employer_name "
	 * , nativeQuery = true) List<Object[]> getEmployerList();
	 */
	@Query(value = "SELECT e.employer_id, e.organization_name, e.organization_contact_number, "
			+ "               CONCAT(e.house_no, ', ', e.street, ', ', d.district_name, ', ', s.state_name) AS employer_address ,ms.sector_name "
			+ "               FROM employer_details e  "
			+ "               JOIN mst_district d ON e.district_code = d.district_code "
			+ "               JOIN mst_state s ON e.state_code = s.state_code "
			+ "			   JOIN mst_sector ms ON e.sector_code::int = ms.sector_code  where org_id=?1 ", nativeQuery = true)
	List<Object[]> getEmployerList(String orgId);

	@Query(value = "SELECT e.employer_id, e.organization_name, e.organization_contact_number,  "
			+ "              CONCAT(e.house_no, ', ', e.street, ', ', d.district_name, ', ', s.state_name) AS employer_address ,ms.sector_name "
			+ "               FROM employer_details e  "
			+ "               JOIN mst_district d ON e.district_code = d.district_code "
			+ "               JOIN mst_state s ON e.state_code = s.state_code "
			+ "			   JOIN mst_sector ms ON e.sector_code::int = ms.sector_code where e.employer_id=?1   ", nativeQuery = true)
	List<Object[]> getEmployerListById(Long employerId);

	@Query(value = "select id,workplace_name from workplace_detail_register where employer_id=?1", nativeQuery = true)
	List<Object[]> getWorkplace(String id);

//			@Query(value = "select * from batch_ddugky order by id  ", nativeQuery = true)
//		   	List<Object[]> getBatchList();  
//		   	
//		   	
//			@Query(value = "SELECT opd.ojt_plan_id, opd.batch_id,bd.batch_reg_no, opd.employer_id,emp.employer_name,emp.employer_address,emp.department,emp.supervisor_name, opd.nature_of_ojt, "
//					+ "nt.nature_of_training_name, opd.total_ojt_duration, opd.stipend, opd.no_of_candidates, opd.sanction_order,opd.state_code,ms.state_name "
//					+ "	FROM public.ojt_plan_ddugky opd  "
//					+ "	join ddugky_batch_registration bd on bd.batch_id=opd.batch_id "
//					+ "	join employer_details_ddugky emp on emp.id=opd.employer_id "
//					+ "	join mst_nature_of_training nt on nt.id= CAST(opd.nature_of_ojt AS INTEGER) "
//					+ "	join mst_state ms on ms.state_code=opd.state_code where opd.batch_id=?1 ", nativeQuery = true)
//		   	List<Object[]> getOjtPlanList(Long batchId);  

	@Query(value = "SELECT opd.ojt_plan_id, opd.batch_id,bd.batch_reg_no, opd.employer_id,emp.organization_name, CONCAT(emp.house_no, ', ', emp.street, ', ', d.district_name, ', ', ms.state_name) AS employer_address ,sec.sector_name, opd.nature_of_ojt, "
			+ "					nt.nature_of_training_name, opd.total_ojt_duration, opd.stipend, opd.no_of_candidates, opd.sanction_order,opd.state_code,ms.state_name  "
			+ "						FROM public.ojt_plan_ddugky opd  "
			+ "						join ddugky_batch_registration bd on bd.batch_id=opd.batch_id "
			+ "					join employer_details emp on emp.employer_id=opd.employer_id "
			+ "						join mst_nature_of_training nt on nt.id= CAST(opd.nature_of_ojt AS INTEGER) "
			+ "						  JOIN mst_district d ON emp.district_code = d.district_code "
			+ "						join mst_state ms on ms.state_code=opd.state_code  "
			+ "						JOIN mst_sector sec ON emp.sector_code::int = sec.sector_code "
			+ "						where opd.batch_id=?1 AND NOT EXISTS (    SELECT 1  FROM ojt_plan_confirmation_ddugky opc  WHERE opc.ojt_plan_id = opd.ojt_plan_id   );", nativeQuery = true)
	List<Object[]> getOjtPlanList(Long batchId);

	@Query(value = "SELECT opd.ojt_plan_id, opd.batch_id,bd.batch_reg_no, opd.employer_id,emp.organization_name,CONCAT(emp.house_no, ', ', emp.street, ', ', d.district_name, ', ', ms.state_name) AS employer_address ,sec.sector_name, opd.nature_of_ojt,  "
			+ "					nt.nature_of_training_name, opd.total_ojt_duration, opd.stipend, opd.no_of_candidates, opd.sanction_order,opd.state_code,ms.state_name,opd.sanction_order_date, opd.pia_name ,opd.workplace_id  ,opd.department,opd.supervisor_name ,  opd.ojt_start_date,opd.ojt_end_date "
			+ "					FROM public.ojt_plan_ddugky opd  "
			+ "						join ddugky_batch_registration bd on bd.batch_id=opd.batch_id "
			+ "					join employer_details emp on emp.employer_id=opd.employer_id "
			+ "						join mst_nature_of_training nt on nt.id= CAST(opd.nature_of_ojt AS INTEGER)  "
			+ "						  JOIN mst_district d ON emp.district_code = d.district_code "
			+ "						join mst_state ms on ms.state_code=opd.state_code "
			+ "						JOIN mst_sector sec ON emp.sector_code::int = sec.sector_code "
			+ "						where opd.ojt_plan_id=?1", nativeQuery = true)
	List<Object[]> getOjtPlanListById(Long ojtPlanId);

//		  	@Query(value="SELECT b.batch_id, b.training_center_id, b.batch_start_date, b.batch_expected_end_date, b.batch_freeeze_date, b.batch_size, b.class_duration_per_day_hour, b.ojt_start_date, b.ojt_end_date, b.no_of_candidates_for_ojt, b.remaining_candidate_for_ojt, "
//	   	   			+ "b.total_ojt_duration_in_hour, b.sanction_order, b.pia_code,b.hr_id, b.org_id, b.entity_code,  "
//	   	   			+ "b.created_on, b.created_by, b.updated_on, b.updated_by, b.status, b.batch_reg_no,tc.training_center_name,md.district_name	"
//	   	   			+ "FROM public.batch_ddugky b "
//	   	   			+ "join training_centers tc on tc.id=b.training_center_id  "
//	   	   			+ "join mst_district md on md.district_code=tc.district_code "
//	   	   			+ "where b.batch_id=?1 ", nativeQuery = true)
//		   	List<Object[]> getBatchDetailsById(Long batchId);  

//		   	@Query(value="SELECT     b.batch_id,   b.traning_center_id,   b.batch_start_date,  b.batch_end_date, "
//		   			+ "    b.batch_freeze_date,   (    SELECT COUNT(*)  "
//		   			+ "        FROM ddugky_batch_candidate_mapping bcm     WHERE bcm.batch_id = b.batch_id "
//		   			+ "    ) AS batch_size,    b.duration,    b.ojt_start_date, "
//		   			+ "    b.ojt_end_date, "
//		   			+ "    (     SELECT COUNT(*)  "
//		   			+ "        FROM ddugky_batch_candidate_mapping bcm  "
//		   			+ "        WHERE bcm.batch_id = b.batch_id  "
//		   			+ "    ) AS no_of_candidates_for_ojt,  "
//		   			+ "    b.sanction_order,    b.batch_reg_no,   tc.training_center_name,  "
//		   			+ "    md.district_name   FROM    public.ddugky_batch_registration b  "
//		   			+ "JOIN      training_centers tc     ON tc.id = b.traning_center_id  "
//		   			+ "JOIN     mst_district md  "
//		   			+ "    ON md.district_code = tc.district_code  "
//		   			+ "WHERE    b.batch_id = ?1 ", nativeQuery = true)
//		   	List<Object[]> getBatchDetailsById(Long batchId);  

	@Query(value = "SELECT  b.batch_id,     b.traning_center_id,     b.batch_start_date,     b.batch_end_date,     b.batch_freeze_date, b.permitted_batch_size,  b.duration,     b.ojt_start_date, b.ojt_end_date, "
			+ "		  		    (SELECT COUNT(*)  " + "		  		     FROM ddugky_batch_candidate_mapping bcm "
			+ "		  		     WHERE bcm.batch_id = b.batch_id "
			+ "		  		    ) AS no_of_candidates_for_ojt,	 "
			+ "		  		    b.sanction_order, b.batch_reg_no, tc.training_center_name, md.district_name, "
			+ "		  		    pr.ojt as ojt_duration_in_hour 		  	"
			+ "		  		FROM public.ddugky_batch_registration b 	"
			+ "		  		JOIN sanction_order_details sod     ON sod.sanction_order_id = b.sanction_order "
			+ "		  		JOIN project_registration pr    ON pr.project_id = sod.project_id		  "
			+ "		  		JOIN training_centers tc   ON tc.id = b.traning_center_id		  "
			+ "		  		JOIN mst_district md   ON md.district_code = tc.district_code  "
			+ "		  		WHERE b.batch_id = ?1 ", nativeQuery = true)
	List<Object[]> getBatchDetailsById(Long batchId);

//		   	
//		  	@Query(value = "SELECT id, employer_name, employer_address, department, supervisor_name, contact_no FROM public.employer_details_ddugky  where id=?1 order by  employer_name ", nativeQuery = true)
//		   	List<Object[]> getEmployerListById(Long employerId);  

	@Query("SELECT a FROM OjtPlanDdugkyEntity a where ojtPlanId=?1 ")
	OjtPlanDdugkyEntity findOjtPlanById(Long ojtPlanId);

	@Query(value = "SELECT batch_size FROM ojt_plan_ddugky WHERE batch_id = ?1limit 1", nativeQuery = true)
	Long findTotalBatchSizeByBatchId(Integer batchId);

	@Query(value = "SELECT SUM(COALESCE(no_of_candidates, 0)) AS total_batch_size FROM ojt_plan_ddugky where batch_id=?1 ", nativeQuery = true)
	Long findTotalCandidateByBatchId(Long batchId);

	@Query(value = " SELECT    MAX(no_of_candidates_for_ojt)  - COALESCE(SUM(no_of_candidates), 0) AS remaining_candidates FROM ojt_plan_ddugky WHERE batch_id = ?1 ", nativeQuery = true)
	Integer getRemainingCandidates(Long batchId);

	@Query(value = "select distinct sanction_order from ojt_plan_ddugky where org_id=?1", nativeQuery = true)
	List<Object[]> getOjtSanctionOrderList(String loginId);

	@Query(value = " SELECT bm.candidate_id,  mcd.candidate_name FROM ddugky_batch_candidate_mapping bm   "
			+ "			 	JOIN mst_candidate_adhaar_details mcd   ON mcd.login_id = bm.candidate_id  "
			+ "			 		WHERE bm.batch_id = ?1   AND NOT EXISTS ( SELECT candidate_id   FROM ojt_plan_confirmation_ddugky cf "
			+ "			 		 WHERE cf.candidate_id = bm.candidate_id  AND cf.status = 'Y'  )", nativeQuery = true)
	List<Object[]> getCandidateList(Long batchId);

	@Query(value = "SELECT    candidate_name, date_of_birth,   mobile_no,  CASE     WHEN gender = 'M' THEN 'Male' "
			+ "WHEN gender = 'F' THEN 'Female'  ELSE gender  END AS gender FROM mst_candidate_adhaar_details WHERE login_id =?1;", nativeQuery = true)
	List<Object[]> getCandidateDetails(String candidateId);

	@Query(value = """
			SELECT
			      opd.ojt_plan_id, br.traning_center_id,tc.training_center_name,
			      opd.batch_id, br.batch_reg_no, br.no_of_candidate_in_batch AS batchSize,
			      COUNT(cbmd.candidate_id) AS no_of_candidate_enrolled_in_batch, br.batch_start_date,
			      br.batch_end_date, opd.pia_name, opd.sanction_order, opd.sanction_order_date,  opd.employer_id,
			      ed.organization_name,  opd.no_of_candidates as no_of_candidates_for_ojt,  opd.state_code,	ms.state_name ,opd.ojt_start_date, opd.ojt_end_date
			  FROM ojt_plan_ddugky opd   JOIN ddugky_batch_registration br     ON br.batch_id = opd.batch_id
			  JOIN training_centers tc      ON tc.id = br.traning_center_id
			  LEFT JOIN ddugky_batch_candidate_mapping cbmd     ON cbmd.batch_id = opd.batch_id
			  JOIN employer_details ed    ON ed.employer_id = opd.employer_id
			  join mst_state ms on ms.state_code=opd.state_code

			  WHERE  opd.sanction_order=?1 and opd.training_center_id=?2 and opd.batch_id=?3 and   opd.org_id = ?4
			    AND NOT EXISTS (
			          SELECT 1
			          FROM ojt_plan_confirmation_ddugky opc
			          WHERE opc.ojt_plan_id = opd.ojt_plan_id
			          GROUP BY opc.ojt_plan_id
			          HAVING COUNT(opc.candidate_id) = opd.no_of_candidates
			    )
			  GROUP BY
			      opd.ojt_plan_id,  opd.batch_id, br.batch_reg_no, br.no_of_candidate_in_batch,
			      br.batch_start_date, br.batch_end_date, br.traning_center_id, tc.training_center_name,
			      opd.pia_name, opd.sanction_order, opd.sanction_order_date, opd.employer_id,
			      ed.organization_name, opd.no_of_candidates, opd.state_code, ms.state_name ,opd.ojt_start_date,opd.ojt_end_date   """, nativeQuery = true)
	List<Object[]> getOjtConfirmationList(String sanctionOrder, Long trainingCenterId, Long batchId, String prn);

	@Query(value = "SELECT   opd.ojt_plan_id, br.traning_center_id, tc.training_center_name, opd.batch_id,   br.batch_reg_no,  "
			+ "				 		    br.no_of_candidate_in_batch AS batchSize, COUNT(cbmd.candidate_id) AS no_of_candidate_enrolled_in_batch,  "
			+ "				 		    br.batch_start_date, br.batch_end_date, opd.pia_name, opd.sanction_order,  opd.sanction_order_date,opd.employer_id,ed.organization_name ,opd.stipend ,opd.state_code "
			+ "							 ,ms.state_name,wdr.workplace_name "
			+ "				 		 FROM ojt_plan_ddugky opd JOIN ddugky_batch_registration br  ON br.batch_id = opd.batch_id  "
			+ "				 		 JOIN training_centers tc  "
			+ "				 		    ON tc.id = br.traning_center_id  "
			+ "				 		 LEFT JOIN ddugky_batch_candidate_mapping cbmd  "
			+ "				 		  ON cbmd.batch_id = opd.batch_id  "
			+ "				 			join employer_details ed on   ed.employer_id=opd.employer_id   join mst_state ms on ms.state_code=opd.state_code "
			+ "							 join workplace_detail_register wdr on wdr.id=opd.workPlace_id "
			+ "				 		 GROUP BY  opd.ojt_plan_id,   opd.batch_id,   br.batch_reg_no,  "
			+ "				 		    br.no_of_candidate_in_batch,  br.batch_start_date,  "
			+ "				 		    br.batch_end_date,   br.traning_center_id,  "
			+ "				 		    tc.training_center_name,    opd.pia_name,  "
			+ "				 		    opd.sanction_order,  opd.sanction_order_date,  "
			+ "				 			 opd.employer_id, ed.organization_name,opd.stipend , opd.state_code,ms.state_name,wdr.workplace_name having opd.ojt_plan_id=?1", nativeQuery = true)
	List<Object[]> getOjtConfirmationDataById(Long ojtPlanId);

	@Query(value = "select opcd.ojt_plan_confirmation_id, opcd.ojt_plan_id,opcd.batch_id,br.batch_reg_no,opcd.candidate_id,mcad.candidate_name,opcd.employer_id, "
			+ "ed.organization_name,opcd.ojt_letter_file_name,opcd.ojt_confirmation_date,opcd.date_of_acceptance ,opcd.sanction_order  "
			+ "from ojt_plan_confirmation_ddugky opcd    join ddugky_batch_registration br on br.batch_id=opcd.batch_id "
			+ "	  join mst_candidate_adhaar_details mcad on mcad.login_id=opcd.candidate_id  "
			+ "    join ddugky_batch_candidate_mapping cbmd on cbmd.candidate_id=opcd.candidate_id "
			+ "	join employer_details ed on ed.employer_id=opcd.employer_id  WHERE    opcd.ojt_plan_confirmation_id NOT IN (  SELECT ojt_plan_confirmation_id "
			+ "        FROM ojt_plan_completion_ddugky " + "    ) order by ojt_plan_confirmation_id desc "
			+ "", nativeQuery = true)
	List<Object[]> getSaveOjtConfirmationList();

	@Query(value = "select id,training_center_name from training_centers where sanction_order=?1   and tc_status='SS' ", nativeQuery = true)
	List<Object[]> getTrainingCenterList(String sanctionOrder);

	@Query(value = "select batch_id,batch_reg_no from ddugky_batch_registration where traning_center_id=?1", nativeQuery = true)
	List<Object[]> getBatchDetailsByTrainingCenter(Integer trainingCenterId);

	@Query(value = "SELECT opcd.ojt_plan_confirmation_id,   opcd.ojt_plan_id,  opcd.batch_id,   br.batch_reg_no, "
			+ "	   opcd.candidate_id,  mcad.candidate_name,   opcd.employer_id,  ed.organization_name,  opcd.ojt_letter_file_name,   opcd.ojt_confirmation_date,  opcd.date_of_acceptance, "
			+ "								 		       opcd.sanction_order ,opd.ojt_start_date,opd.ojt_end_date "
			+ "								 		FROM ojt_plan_confirmation_ddugky opcd    join ojt_plan_ddugky opd on opd.ojt_plan_id=opcd.ojt_plan_id "
			+ "								 		JOIN ddugky_batch_registration br "
			+ "								 		     ON br.batch_id = opcd.batch_id "
			+ "								 		JOIN mst_candidate_adhaar_details mcad "
			+ "								 		     ON mcad.login_id = opcd.candidate_id  "
			+ "								 		JOIN ddugky_batch_candidate_mapping cbmd  "
			+ "								 		     ON cbmd.candidate_id = opcd.candidate_id "
			+ "								 		JOIN employer_details ed  "
			+ "								 		     ON ed.employer_id = opcd.employer_id  "
			+ "								 		WHERE opcd.sanction_order =?1 "
			+ "								 		  AND opcd.batch_id = ?2 "
			+ "								 		  AND NOT EXISTS (  SELECT 1  FROM ojt_plan_completion_ddugky opc   WHERE opc.candidate_id = opcd.candidate_id "
			+ "								 		          AND opc.batch_id = opcd.batch_id ) ORDER BY ojt_plan_confirmation_id DESC;", nativeQuery = true)
	List<Object[]> getOJTConfirmationList(String sanctionOrder, Integer batchId);

	@Query(value = "select opcd.ojt_plan_confirmation_id, opcd.ojt_plan_id,opcd.batch_id,br.batch_reg_no,opcd.candidate_id,mcad.candidate_name,opcd.employer_id,  "
			+ "		ed.organization_name,opcd.ojt_letter_file_name,opcd.ojt_confirmation_date,opcd.date_of_acceptance ,opcd.sanction_order  "
			+ "		from ojt_plan_confirmation_ddugky opcd    join ddugky_batch_registration br on br.batch_id=opcd.batch_id  "
			+ "	  join mst_candidate_adhaar_details mcad on mcad.login_id=opcd.candidate_id   "
			+ "				    join ddugky_batch_candidate_mapping cbmd on cbmd.candidate_id=opcd.candidate_id  "
			+ "		join employer_details ed on ed.employer_id=opcd.employer_id where  opcd.ojt_plan_confirmation_id=?1  order by ojt_plan_confirmation_id desc  ", nativeQuery = true)
	List<Object[]> getOJTConfirmationListById(Long ojtConfirmationId);

//											  	@Query(value="SELECT b.batch_id, b.traning_center_id, b.batch_start_date, b.batch_end_date,  b.ojt_start_date, "
//										   	   			+ "b.ojt_end_date, (    SELECT COUNT(*)     FROM ddugky_batch_candidate_mapping bcm "
//										   	   			+ "        WHERE bcm.batch_id = b.batch_id  "
//										   	   			+ "    ) AS no_of_candidate_in_batch, b.aclp_code, b.duration, "
//										   	   			+ " b.sanction_order,  "
//										   	   			+ " b.batch_reg_no,tc.training_center_name,md.district_name	, b.batch_freeze_date  "
//										   	   			+ "FROM public.ddugky_batch_registration b "
//										   	   			+ "join training_centers tc on tc.id=b.traning_center_id "
//										   	   			+ "join mst_district md on md.district_code=tc.district_code "
//										   	   			+ "where  tc.id=?1", nativeQuery = true)
//										   	       List<Object[]> getBatchListByTrainingCenterId(Long trainingCenterId);
//										   	       

//											  	@Query(value="SELECT b.batch_id, b.traning_center_id, b.batch_start_date, b.batch_end_date,  b.ojt_start_date, "
//										   	   			+ "b.ojt_end_date, (    SELECT COUNT(*)     FROM ddugky_batch_candidate_mapping bcm "
//										   	   			+ "        WHERE bcm.batch_id = b.batch_id  "
//										   	   			+ "    ) AS no_of_candidate_in_batch, b.aclp_code, b.duration, "
//										   	   			+ " b.sanction_order,  "
//										   	   			+ " b.batch_reg_no,tc.training_center_name,md.district_name	, b.batch_freeze_date  "
//										   	   			+ "FROM public.ddugky_batch_registration b "
//										   	   			+ "join training_centers tc on tc.id=b.traning_center_id "
//										   	   			+ "join mst_district md on md.district_code=tc.district_code "
//										   	   			+ "where  b.batch_status not in ('OJT CLOSURE','REQ FOR BATCH TERMINATION','TERMINATED','REQ OJT TRAINING CLOSURE')  "
//										   	   			+ "	   and b.batch_closer_date is null and batch_end_date >= current_date  and tc.id=?1", nativeQuery = true)
//										   	       List<Object[]> getBatchListByTrainingCenterId(Long trainingCenterId);

	@Query(value = " SELECT     b.batch_id,   b.traning_center_id,   b.batch_start_date,  b.batch_end_date,  b.ojt_start_date,  b.ojt_end_date, "
			+ "    COUNT(bcm.candidate_id) AS no_of_candidate_in_batch, b.aclp_code,  b.duration,  b.sanction_order,  b.batch_reg_no,     tc.training_center_name, "
			+ "    md.district_name,    b.batch_freeze_date   FROM public.ddugky_batch_registration b JOIN training_centers tc "
			+ "    ON tc.id = b.traning_center_id  JOIN mst_district md    ON md.district_code = tc.district_code "
			+ "LEFT JOIN ddugky_batch_candidate_mapping bcm    ON bcm.batch_id = b.batch_id "
			+ "WHERE b.batch_status NOT IN ( 'OJT CLOSURE',  'REQ FOR BATCH TERMINATION',  'TERMINATED',  'REQ OJT TRAINING CLOSURE'   ) "
			+ "  AND b.batch_closer_date IS NULL   AND b.batch_end_date >= CURRENT_DATE  and b.ojt_start_date is not null and b.ojt_end_date is not null "
			+ "  AND tc.id = ?1  AND NOT EXISTS (  SELECT 1  FROM ojt_plan_confirmation_ddugky opc  WHERE opc.batch_id = b.batch_id   )  "
			+ "GROUP BY  b.batch_id,  b.traning_center_id,   b.batch_start_date,  b.batch_end_date,  b.ojt_start_date, b.ojt_end_date, b.aclp_code, b.duration,  b.sanction_order,  "
			+ "    b.batch_reg_no,  tc.training_center_name,  md.district_name,     b.batch_freeze_date;", nativeQuery = true)
	List<Object[]> getBatchListByTrainingCenterId(Long trainingCenterId);

	@Query(value = "SELECT b.batch_id, b.traning_center_id, b.batch_start_date, b.batch_end_date,  b.ojt_start_date, "
			+ "b.ojt_end_date, (    SELECT COUNT(*)     FROM ddugky_batch_candidate_mapping bcm "
			+ "        WHERE bcm.batch_id = b.batch_id  "
			+ "    ) AS no_of_candidate_in_batch, b.aclp_code, b.duration, " + " b.sanction_order,  "
			+ " b.batch_reg_no,tc.training_center_name,md.district_name	, b.batch_freeze_date  "
			+ "FROM public.ddugky_batch_registration b " + "join training_centers tc on tc.id=b.traning_center_id "
			+ "join mst_district md on md.district_code=tc.district_code  "
			+ "where  tc.id=?1  and  b.batch_status NOT IN ( 'OJT CLOSURE',  'REQ FOR BATCH TERMINATION',  'TERMINATED',  'REQ OJT TRAINING CLOSURE'   ) AND b.batch_closer_date IS NULL   AND b.batch_end_date >= CURRENT_DATE  and  b.ojt_end_date is not null and b.ojt_start_date is not null ", nativeQuery = true)
	List<Object[]> getBatchListForOjtConfirmationByTrainingCenterId(Long trainingCenterId);

	@Query(value = "SELECT b.batch_id, b.traning_center_id, b.batch_start_date, b.batch_end_date,  b.ojt_start_date, "
			+ "b.ojt_end_date, (    SELECT COUNT(*)     FROM ddugky_batch_candidate_mapping bcm "
			+ "        WHERE bcm.batch_id = b.batch_id  "
			+ "    ) AS no_of_candidate_in_batch, b.aclp_code, b.duration, " + " b.sanction_order,  "
			+ " b.batch_reg_no,tc.training_center_name,md.district_name	, b.batch_freeze_date  "
			+ "FROM public.ddugky_batch_registration b " + "join training_centers tc on tc.id=b.traning_center_id "
			+ "join mst_district md on md.district_code=tc.district_code "
			+ "where  tc.id=?1  and  b.batch_status NOT IN ( 'OJT CLOSURE',  'REQ FOR BATCH TERMINATION',  'TERMINATED',  'REQ OJT TRAINING CLOSURE'   ) AND b.batch_closer_date IS NULL   AND b.batch_end_date >= CURRENT_DATE  and  b.ojt_end_date is not null and b.ojt_start_date is not null ", nativeQuery = true)
	List<Object[]> getBatchListForOjtCompletionByTrainingCenterId(Long trainingCenterId);

	@Query(value = " SELECT     b.batch_id,   b.traning_center_id,   b.batch_start_date,  b.batch_end_date,  b.ojt_start_date,  b.ojt_end_date, "
			+ "    COUNT(bcm.candidate_id) AS no_of_candidate_in_batch, b.aclp_code,  b.duration,  b.sanction_order,  b.batch_reg_no,     tc.training_center_name, "
			+ "    md.district_name,    b.batch_freeze_date   FROM public.ddugky_batch_registration b JOIN training_centers tc "
			+ "    ON tc.id = b.traning_center_id  JOIN mst_district md    ON md.district_code = tc.district_code "
			+ "LEFT JOIN ddugky_batch_candidate_mapping bcm    ON bcm.batch_id = b.batch_id "
			+ "WHERE b.batch_status NOT IN ( 'OJT CLOSURE',  'REQ FOR BATCH TERMINATION',  'TERMINATED',  'REQ OJT TRAINING CLOSURE'   ) "
			+ "  AND b.batch_closer_date IS NULL   AND b.batch_end_date >= CURRENT_DATE "
			+ "  AND tc.id = ?1  AND  EXISTS (  SELECT 1  FROM ojt_plan_completion_ddugky opc  WHERE opc.batch_id = b.batch_id   )  "
			+ "GROUP BY  b.batch_id,  b.traning_center_id,   b.batch_start_date,  b.batch_end_date,  b.ojt_start_date, b.ojt_end_date, b.aclp_code, b.duration,  b.sanction_order,  "
			+ "    b.batch_reg_no,  tc.training_center_name,  md.district_name,     b.batch_freeze_date;", nativeQuery = true)
	List<Object[]> getBatchListForOjtVerificationByTrainingCenter(Long trainingCenterId);

	@Query(value = "select distinct(sanction_order) from ojt_plan_completion_ddugky where org_id =?1", nativeQuery = true)
	List<Object[]> getCompOjtSanctionOrderList(String orgId);

	@Query(value = "select id, training_center_name ||' ('|| training_center_id ||')' as trainigcentername, training_center_id from training_centers where org_id = ?1 and sanction_order = ?2 ", nativeQuery = true)
	List<Object[]> getCompOjtTrainingCenterList(String orgId, String sanctionOrder);

	@Query(value = "select dbr.batch_id, trade_name, count(distinct ojt_plan_id) ojt, dbr.batch_reg_no from ddugky_batch_registration dbr  "
			+ "join course_registration cr on dbr.trade_code_id = cr.id "
			+ "join ddugky_batch_candidate_mapping bcm on dbr.batch_id = bcm.batch_id "
			+ "join ojt_plan_completion_ddugky opc on opc.candidate_id = bcm.candidate_id "
			+ "where dbr.org_id = ?1 and traning_center_id = ?2 group by dbr.batch_id, trade_name", nativeQuery = true)
	List<Object[]> getCompOjtBatchList(String orgId, int trainingCenterId);

	@Query(value = "with Ojt_candidate_detais as (select bcm.candidate_id, dbr.ojt_start_date, dbr.ojt_end_date, dbr.batch_start_date, dbr.batch_end_date, bcm.roll_no, tc.training_center_name,  "
			+ "so.pia_name, cad.guardian_name, dt.district_name, 'Completed' status, wdr.workplace_name, ed.organization_name, cad.candidate_name,  "
			+ "tc.id trainingCenter, so.pia_code, wdr.id workplaceId, ed.employer_id, tc.district_code, pd.ojt_plan_id, tc.sanction_order, wdr.latitude,  "
			+ "wdr.longitude, wdr.radius, cd.stipend, aadhar_state_name, lodging_facility, food_facility, cad.mobile_no "
			+ "from ddugky_batch_registration dbr  "
			+ "left join ddugky_batch_candidate_mapping bcm on dbr.batch_id = bcm.batch_id    "
			+ "right join ojt_plan_completion_ddugky pd on pd.batch_id = dbr.batch_id AND pd.candidate_id = bcm.candidate_id   "
			+ "left join ojt_plan_confirmation_ddugky cd on pd.candidate_id = cd.candidate_id   "
			+ "left join ojt_plan_ddugky opd on opd.ojt_plan_id = pd.ojt_plan_id AND opd.batch_id = pd.batch_id  "
			+ "left join mst_candidate_adhaar_details cad on cad.login_id = pd.candidate_id  "
			+ "left join training_centers tc on tc.id = dbr.traning_center_id  "
			+ "left join sanction_order_details so on so.sanction_order_id = tc.sanction_order  "
			+ "left join mst_district dt on dt.district_code = tc.district_code  "
			+ "left join workplace_detail_register wdr on wdr.id = pd.workplace_id  "
			+ "left join employer_details ed on ed.employer_id = pd.employer_id where pd.candidate_id = ?1), "
			+ "candidate_adhaar_attachment as (WITH RankedAttachments AS (SELECT aadhar_image, login_id, updated_on, attachment_id, ROW_NUMBER() OVER (PARTITION BY login_id  "
			+ "ORDER BY updated_on DESC) as rn FROM candidate_attachment WHERE aadhar_image IS NOT NULL) SELECT aadhar_image, attachment_id,login_id  "
			+ "FROM RankedAttachments WHERE rn = 1 and login_id = ?1 ORDER BY login_id) "
			+ "select * from Ojt_candidate_detais cd left join candidate_adhaar_attachment aa on  cd.candidate_id = aa.login_id", nativeQuery = true)
	List<Object[]> getCompleteOjtByBatchId(String candidateId);

	@Query(value = "With ojt_employer_details as(select pd.employer_id, ed.organization_name, pd.no_of_candidates,pd.ojt_plan_id from ojt_plan_ddugky pd   "
			+ "inner join employer_details ed on pd.employer_id = ed.employer_id where pd.batch_id = ?1),  "
			+ "ojt_candidate_details as (select count(vd.candidate_id) completeojt, pd.ojt_plan_id from ojt_plan_verification_ddugky vd   "
			+ "inner join ojt_plan_completion_ddugky cd using(candidate_id) inner join ojt_plan_ddugky pd on pd.ojt_plan_id = cd.ojt_plan_id   "
			+ "where pd.batch_id = ?1 group by pd.ojt_plan_id) "
			+ "select employer_id, organization_name, no_of_candidates, ed.ojt_plan_id, COALESCE(completeojt, 0) completeojt, COALESCE((no_of_candidates - COALESCE(completeojt, 0)),0 )as pendingojt  "
			+ "from ojt_employer_details ed left join ojt_candidate_details cd on ed.ojt_plan_id = cd.ojt_plan_id ", nativeQuery = true)
	List<Object[]> getCompleteOjtListByBatchId(int batchId);

	@Query(value = "select cd.candidate_id, ad.candidate_name, to_char(vd.verification_date, 'dd-mm-yyyy') verificationdate, vd.status, cd.ojt_plan_id from ojt_plan_completion_ddugky cd  "
			+ "left join ojt_plan_verification_ddugky vd on cd.ojt_plan_id =vd.ojt_plan_id and cd.candidate_id = vd.candidate_id "
			+ "inner join mst_candidate_adhaar_details ad on ad.login_id = cd.candidate_id where cd.ojt_plan_id = ?1 limit 5", nativeQuery = true)
	List<Object[]> getCandidateListByOjtId(int ojtId);

}
