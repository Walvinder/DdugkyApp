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
@Table(name = "training_center_academic_area_Details")
public class TrainingCenterAcademicAreaDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tc_academic_area_details_id")
	private Long tcAcademicAreaDetailsId;
	
	@Column(name = "tc_id")
	private int tcId;
	
	@Column(name = "section_no")
	private int sectionNo;
	
	@Column(name="org_id")
	private String orgId;
	
	@Column(name="hr_id")
	private int hrId;
	
	@Column(name = "sanction_order")
	private String sanctionOrder;
	
	@Column(name="entity_code")
	private String entityCode;
		
	@Column(name = "imei_no")
	private String imeiNo;
	
	@Column(name="room_no")
	private int roomNo;
	
	@Column(name="room_type")
	private String roomType;
	
	@Column(name="room_length")
	private double roomLength;
	
	@Column(name="room_width")
	private double roomWidth;
	
	@Column(name="room_Area")
	private double roomArea;
	
	@Column(name="max_permissible_candidates")
	private int maxPermissiblecandidates;
	
	@Column(name="lan_enabled_computers")
	private int lanEnabledComputers;
	
	@Column(name="lan_enabled_computers_attachment")
	private String lanEnabledComputersAttachment;
	
	@Column(name="internet_connection")
	private String internetConnection;
	
	@Column(name="internet_connection_attachment")
	private String internetConnectionAttachment;
	
	@Column(name="typing_tutor_computers")
	private String typingTuterComputers;
	
	@Column(name="typing_tutor_computers_attachment")
	private String typingTuterComputersAttachment;
	
	@Column(name="tablets")
	private int tablets;
	
	@Column(name="tablets_attachment")
	private String tabletsAttachment;
	
	@Column(name="office_table")
	private int officeTable;
	
	@Column(name="office_table_attachment")
	private String officeTableAttachment;

	@Column(name="office_chair")
	private int officeChair;
	
	@Column(name="office_chair_attachment")
	private String officeChairAttachment;
	
	@Column(name="office_computer_table")
	private String officeComputerTable;
	
	@Column(name="office_computer_table_attachment")
	private String officeComputerTableAttachment;
	
	@Column(name="domain_related_equipment")
	private int domainRelatedEquipment;
	
	@Column(name="domain_related_equipment_attachment")
	private String domainRelatedEquipmentAttachment;	
	
	@Column(name="storage_securing_document")
	private String storageSecuringDocument;
	
	@Column(name="storage_securing_document_attachment")
	private String storageSecuringDocumentAttachment;	
	
	@Column(name="roof_type")
	private String roofType;
	
	@Column(name="roof_type_attachment")
	private String roofTypeAttachment;
	
	@Column(name="false_ceiling")
	private String falseCeiling;
	
	@Column(name="false_ceiling_attachment")
	private String falseCeilingAttachment;
	
	@Column(name="ceiling_height")
	private double ceilingHeight;
	
	@Column(name="ceiling_height_attachment")
	private String ceilingHeightAttachment;
	
	@Column(name="ventilation_area")
	private double ventilationArea;
	
	@Column(name="ventilation_area_attachment")
	private String ventilationAreaAttachment;
	
	@Column(name="sound_level_specifications")
	private String soundLevelSpecifications;
	
	@Column(name="sound_level")
	private double soundLevel;
	
	@Column(name="sound_level_attachment")
	private String soundLevelAttachment;
	
	@Column(name="center_sound_proofed")
	private String centerSoungProofed;
	
	@Column(name="center_sound_proofed_attachment")
	private String centerSoungProofedAttachment;
	
	@Column(name="room_info_board")
	private String roomInfoBoard;
	
	@Column(name="room_info_board_attachment")
	private String roomInfoBoardAttachment;
	
	@Column(name="internal_signage")
	private String internalSignage;
	
	@Column(name="internal_signage_attachment")
	private String internalSignageAttachment;
	
	@Column(name="audio_camera")
	private String audioCamera;
	
	@Column(name="audio_camera_attachment")
	private String audioCameraAttachment;
	
	@Column(name="printer_scanner")
	private int printerScannerAcademic;
	
	@Column(name="printer_scanner_attachment")
	private String printerScannerlAttachment;
	
	@Column(name="digital_camera")
	private int digitalCameraAcademic;
	
	@Column(name="digital_camera_attachment")
	private String digitalCameraAttachment;
	
	@Column(name="digital_projector")
	private String digitalProjector;
	
	@Column(name="digital_projector_attachment")
	private String digitalProjectorAttachment;
	
	@Column(name="candidates_chair")
	private int candidatesChair;
	
	@Column(name="candidates_chair_attachment")
	private String candidatesChairAttachment;
	
	@Column(name="trainers_chair")
	private String trainersChair;
	
	@Column(name="trainers_chair_attachment")
	private String trainersChairAttachment;
	
	@Column(name="trainers_table")
	private String trainersTable;
	
	@Column(name="trainers_table_attachment")
	private String trainersTableAttachment;
	
	@Column(name="writing_board")
	private String writingBoard;
	
	@Column(name="writing_board_attachment")
	private String writingBoardAttachment;
	
	@Column(name="lights")
	private int lights;
	
	@Column(name="lights_attachment")
	private String lightsAttachment;

	@Column(name="fans")
	private int fans;
	
	@Column(name="fans_attachment")
	private String fansAttachment;
	
	@Column(name="electrical_power_backup")
	private String electricalPowerBackup;
	
	@Column(name="electrical_power_backup_attachment")
	private String electricalPowerBackupAttachment;
	
	@Column(name="room_photograph")
	private String roomPhotograph;
	
	@Column(name="room_photograph_attachment")
	private String roomPhotographAttachment;
	
	@Column(name="air_conditioning_room")
	private String airConditioningRoom;
	
	@Column(name="air_conditioning_room_attachment")
	private String airConditioningRoomAttachment;
	
	@Column(name = "created_on")
	private Date createdOn;

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "updated_on")
	private Date updatedOn;

	@Column(name = "updated_by")
	private String updatedBy;

}
