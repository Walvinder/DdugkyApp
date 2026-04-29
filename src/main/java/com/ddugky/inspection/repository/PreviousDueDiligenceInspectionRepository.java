package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.PreviousDueDiligenceInspection;

public interface PreviousDueDiligenceInspectionRepository extends JpaRepository<PreviousDueDiligenceInspection, Long> {

	@Query(value = "select tc_id, index_no, remark, user_name from (SELECT t.tc_id, ROW_NUMBER() OVER () AS index_no, v.remark, t.created_by FROM training_center_srlm_verification t "
			+ "CROSS JOIN LATERAL (VALUES(t.tc_info_status, t.tc_info_remark),(t.tc_infra_status, t.tc_infra_remark), "
			+ "(t.tc_academic_status, t.tc_academic_remark),(t.tc_toilet_status, t.tc_toilet_remark), "
			+ "(t.tc_desc_other_area_status, t.tc_desc_other_area_remark),(t.tc_learning_material_status, t.tc_learning_material_remark), "
			+ "(t.tc_gd_status, t.tc_gd_remark),(t.tc_ec_wiring_status, t.tc_ec_wiring_remark),(t.tc_signage_info_status, t.tc_signage_info_remark), "
			+ "(t.tc_ip_enable_status, t.tc_ip_enable_remark),(t.tc_common_equipment_status, t.tc_common_equipment_remark), "
			+ "(t.tc_support_infra_status, t.tc_support_infra_remark),(t.tc_standard_form_status, t.tc_standard_form_remark)) AS v(status, remark)  "
			+ "WHERE t.tc_id = ?1 AND v.status = 'A' AND COALESCE(TRIM(v.remark), '') <> '')aa "
			+ "left join mst_user mu on aa.created_by = mu.login_id", nativeQuery = true)
	List<Object[]> getPreviousDueDiligenceObservationList(int trainingCenterId);

	@Query(value = "select * from ddugky_inspection_prevoius_due_diligence where inspection_id = ?1 and question_id = ?2 and training_center_id = ?3 and org_id = ?4", nativeQuery = true)
	PreviousDueDiligenceInspection getInstanceById(int inspectionId, int questionId, int trainingCenterId, String orgId);

	@Query(value = "select question_id, answer, remark from ddugky_inspection_prevoius_due_diligence "
			+ "where inspection_id=?1 and question_id = ?2 and training_center_id = ?3 and org_id = ?4", nativeQuery = true)
	List<Object[]> getPreviousDueDiligenceVerificationList(int inspectionId, int questionId, int trainingCenterId, String orgId);

}
