package com.ddugky.powerDashboard;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PowerDashboardRepository extends JpaRepository<PowerDasboardEntity, Long> {

	@Query(value = """

		    SELECT 
        cbm.candidate_id AS candidate_id,
        cbm.institute_id AS institute_id,
        cbm.batch_id AS batch_id,
        cbm.candidate_name AS candidate_name,
        cbm.org_id AS org_id,
        cbm.roll_no AS roll_no,
        cbm.poverty_status AS poverty_status,
        cbm.residential_status AS residential_status,

        cad.login_id AS login_id,    
        cad.date_of_birth AS date_of_birth,
        cad.gender AS gender,
        cad.state_code AS state_code,
        cad.is_face_registered AS is_face_registered,
        cad.registered_from AS registered_from,

        cup.is_minority AS is_minority,
        cup.intrested_trade AS intrested_trade,
        cup.marital_status AS marital_status,
        cup.poverty_status AS cup_poverty_status

    FROM candidate_batch_mapping cbm

    LEFT JOIN mst_candidate_adhaar_details cad
           ON cbm.candidate_id = cad.login_id

    LEFT JOIN candidate_user_profile cup
           ON cbm.candidate_id = cup.login_id

		    """, nativeQuery = true)

    List<Object[]> getDashboardData();

	
}
