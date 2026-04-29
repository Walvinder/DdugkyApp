package com.ddugky.trainingCenter.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "training_center_signages_info_boards")
public class TrainingCenterSignagesAndInfoBoards {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tc_sign_info_id")
	private Long tcSignInfoId;
	
	@Column(name = "tc_id")
	private int tcId;
	
	@Column(name = "section_no")
	private int sectionNo;
	
	@Column(name = "sanction_order")
	private String sanctionOrder;
		
	@Column(name = "imei_no")
	private String imeiNo;
	
	@Column(name="org_id")
	private String orgId;
	
	@Column(name="hr_id")
	private int hrId;
	
	@Column(name="entity_code")
	private String entityCode;
	
	@Column(name="tc_name_board")
	private String tcNameBoard;
	
	@Column(name="tc_name_board_image")
	private String tcNameBoardImage;
	
	@Column(name="activity_achievment_board")
	private String activityAchievmentBoard;
	
	@Column(name="activity_achievment_board_image")
	private String activityAchievmentBoardImage;
	
	@Column(name="student_entitlement_responsibility_board")
	private String studentEntitlementResponsibilityBoard;
	
	@Column(name="student_entitlement_responsibility_board_image")
	private String studentEntitlementResponsibilityBoardImage;
	
	@Column(name="contact_detail_imp_people")
	private String contactDetailImpPeople;
	
	@Column(name="contact_detail_imp_people_image")
	private String contactDetailImpPeopleImage;
	
	@Column(name="basic_info_board")
	private String basicInfoBoard;
	
	@Column(name="basic_info_board_image")
	private String basicInfoBoardImage;
	
	@Column(name="code_conduct_board")
	private String codeConductBoard;
	
	@Column(name="code_conduct_board_image")
	private String codeConductBoardImage;
	
	@Column(name="student_attendance_entitlement_board")
	private String studentAttendanceEntitlementBoard;
	
	@Column(name="student_attendance_entitlement_board_image")
	private String studentAttendanceEntitlementBoardImage;

	@Column(name = "created_on")
	private Date createdOn;

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "updated_on")
	private Date updatedOn;

	@Column(name = "updated_by")
	private String updatedBy;
}
