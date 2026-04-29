package com.ddugky.fieldVarification.entity;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;



public interface CaptiveEmpanelmentRepository extends JpaRepository<CaptiveEmpanelmentEntity, Integer> {



	@Query(value = """
			SELECT 
			    ce.pia_registration AS prn_no,
			    ce.pia_name,
			    ce.captive_empanelment_id,
			    ce.pia_code AS captive_application_id,
			    COALESCE(s.state_name, ce.state_name) AS state_name,
			    COALESCE(d.district_name, ce.district_name) AS district_name,
			    ce.address_line1 || ' ' || ce.address_line2 || ' ' || ce.pin_code AS address
			FROM captive_empanelment ce
			LEFT JOIN mst_state s 
			    ON s.state_code = ce.state_code
			LEFT JOIN mst_district d 
			    ON d.district_code = ce.district_code
			WHERE ce.captive_verification_flag is false 
			ORDER BY ce.captive_empanelment_id
			""", nativeQuery = true)
	List<Object[]> getCaptiveEmpanelmentPias();




	@Query(value = "SELECT " +
			"cp.inception_date AS date_of_incorporation, " +
			"cp.epfo_number, cp.epfo_document, cp.esic_number, cp.esic_document, " +
			"cp.factory_reg_no, cp.factory_reg_document, " +
			"cp.existing_staff_registered_in_epfo, cp.epfo_document, " +
			"cp.gst_number, cp.tan_number, ed.tan_attachment, " +
			"cp.bank_acc_no, cp.bank_name, cp.ifsc_code, cp.bank_account_document, " +
			"cp.self_declaration_document, cp.comment AS remarks " +
			"FROM captive_empanelment cp " +
			"LEFT JOIN ekyc_detail ed ON ed.pia_code = cp.pia_code " +
			"WHERE cp.captive_empanelment_id = :orgId AND cp.pia_registration = :prnNo",
			nativeQuery = true)    
	List<Object[]> fetchCaptiveOrganizationDetails(Integer orgId, String prnNo);


	@Query(value = "SELECT fin_year, annual_turn_over,net_worth, balance_sheet_and_pl_account AS balance_sheet, sfp18 AS sfp18_document " +
			"FROM captive_financial_details " +
			"WHERE captive_empanelment_id = :orgId AND entered_by = :prnNo", 
			nativeQuery = true)
	List<Object[]> fetchCaptiveFinancialDetails(@Param("orgId") Integer orgId, @Param("prnNo") String prnNo);



	// Query 1: Training Criteria (multiple record rows)
	@Query(value = """
		    SELECT 
		        cp.year,
		        ct.training_target AS target_allocated,
		        cp.total_placement AS target_achieved
		    FROM captive_training_plan ct
		    LEFT JOIN captive_empanelment ce 
		        ON ce.captive_empanelment_id = ct.captive_empanelment_id
		    LEFT JOIN captive_placement_details cp 
		        ON cp.captive_empanelment_id = ct.captive_empanelment_id
		    WHERE ct.captive_empanelment_id = :orgId
		""", nativeQuery = true)
	List<Object[]> fetchTrainingCriteria(@Param("orgId") Integer orgId);
	
	
	// Query 2: Training Docs (single record rows)
	@Query(value = """
		    SELECT 
		        cp.self_declaration_training_document,
		        cp.cover_letter AS form1,
		        cp.authority_certificate AS form2
		    FROM captive_empanelment cp
		    WHERE cp.captive_empanelment_id = :orgId AND cp.pia_registration = :prnNo 
		""", nativeQuery = true)
	 List<Object[]> fetchTrainingDocuments(@Param("orgId") Integer orgId, @Param("prnNo") String prnNo);



	 //Query 3 : Training Infrastructure Docs
	 @Query(value = "SELECT residential_facility_document FROM captive_empanelment " +
             "WHERE captive_empanelment_id = :orgId AND pia_registration = :prnNo", 
             nativeQuery = true)
     String getResidentialFacilityDocument(@Param("orgId") Integer orgId,
                                    @Param("prnNo") String prnNo);



	 //Query 4 : AssessmentParameter Docs
	 @Query(value = "SELECT assessment_parameter FROM captive_empanelment " +
             "WHERE captive_empanelment_id = :orgId AND pia_registration = :prnNo", 
             nativeQuery = true)
	String getAssessmentParamDocument(@Param("orgId") Integer orgId,
                                    @Param("prnNo") String prnNo);
	 
	 
	//Query 5 : Placement details
	 @Query(value = "SELECT cp.pia_code, " +
             "cpd.captive_empanelment_id, " +
             "cpd.year, " +
             "cpd.total_placement AS candidate_placed, " +
             "sod.sanction_order_id, " +
             "cp.esic_number, " +
             "cp.epfo_number, " +
             "cp.epfo_document " +
             "FROM captive_placement_details cpd " +
             "LEFT JOIN captive_empanelment cp ON cp.captive_empanelment_id = cpd.captive_empanelment_id " +
             "LEFT JOIN sanction_order_details sod ON sod.pia_code = cp.pia_code " +
             "WHERE cpd.captive_empanelment_id = :orgId " +
             "AND cp.pia_registration = :prnNo " +
             "ORDER BY cpd.captive_empanelment_id, cpd.year",
     nativeQuery = true)
    List<Object[]> fetchCaptivePlacement(@Param("orgId") Integer orgId,
                                   @Param("prnNo") String prnNo);


    @Modifying
    @Transactional
    @Query("""
        UPDATE CaptiveEmpanelmentEntity c 
        SET c.captiveVerificationFlag = TRUE
        WHERE c.captiveEmpanelmentId = :id 
          AND c.piaRegistration = :prnNo
    """)
    void updateVerificationFlag(@Param("id") Integer id, @Param("prnNo") String prnNo);

    
    
    @Query("""
    	    SELECT c.captiveVerificationFlag 
    	    FROM CaptiveEmpanelmentEntity c 
    	    WHERE c.captiveEmpanelmentId = :id 
    	      AND c.piaRegistration = :prnNo
    	""")
    	Boolean getVerificationFlag(@Param("id") Integer id, @Param("prnNo") String prnNo);



}
