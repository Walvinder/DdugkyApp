package com.ddugky.residentialFacility.requestEntity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;

@Data
@Entity
@Table(name = "residential_conformance")
public class ThirdConformanceOfStandard {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "conformance_id")
	private Long conformanceId;

	@Column(name = "facility_id")
	private Integer facilityId;
	
	@Column(name = "training_centre")
    private int trainingCentre;
	
	@Column(name = "sanction_order")
    private String sanctionOrder;

	@Column(name = "leakages")
	private String leakages;
	
	@Column(name = "conformance_ddu")
	private String conformanceDDU;
	
	@Column(name = "protection_stairs")
	private String protectionStairs;

	@Column(name = "circulating_area")
	private String circulatingArea;
	
	@Column(name = "corridor")
	private String corridor;
	
	@Column(name = "securing_wires_done")
	private String securingWiresDone;
	
	@Column(name = "switch_boards_panel_boards")
	private String switchBoardsPanelBoards;
	
	@Column(name = "hostel_name_board")
	private String hostelNameBoard;
	
	@Column(name = "student_entitlement_board")
	private String studentEntitlementBoard;
	
	@Column(name = "contact_detail_important_people")
	private String contactDetailImportantPeople;
	
	@Column(name = "basic_information_board")
	private String basicInformationBoard;
	
	@Column(name = "food_specification_board")
	private String foodSpecificationBoard;
	
	@Column(name = "open_space_area")
	private String openSpaceArea;	
	
	@Column(name = "leakages_proof")
	private String leakagesProof;
	
	@Column(name = "conformance_ddu_proof")
	private String conformanceDDUProof;
	
	@Column(name = "protection_stairs_proof")
	private String protectionStairsProof;
	
	@Column(name = "circulating_area_proof")
	private String circulatingAreaProof;
	
	@Column(name = "corridor_proof")
	private String corridorProof;
	
	@Column(name = "securing_wires_done_proof")
	private String securingWiresDoneProof;
	
	@Column(name = "switch_boards_panel_boards_proof")
	private String switchBoardsPanelBoardsProof;
	
	@Column(name = "hostel_name_board_proof")
	private String hostelNameBoardProof;
	
	@Column(name = "student_entitlement_board_proof")
	private String studentEntitlementBoardProof;
	
	@Column(name = "contact_detail_important_peopleproof")
	private String contactDetailImportantPeopleproof;
	
	@Column(name = "basic_information_boardproof")
	private String basicInformationBoardproof;
	
	@Column(name = "food_specification_boardproof")
	private String foodSpecificationBoardproof;

	@Column(name = "created_by")
	private String createdBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "created_on")
	private Date createdOn;

	@Column(name = "modify_by")
	private String modifyBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "modify_on")
	private Date modifyOn;

	@Column(name = "org_id")
	private String orgId;

	@Column(name = "hr_id")
	private String hrId;

	@Column(name = "entity_code")
	private String entityCode;
	
	@Column(name = "saction_status")
	private int sactionStatus;
}
