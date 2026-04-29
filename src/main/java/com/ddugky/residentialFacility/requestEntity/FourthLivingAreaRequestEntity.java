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
@Table(name = "residential_living_area")
public class FourthLivingAreaRequestEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "living_area_id")
	private Long livingAreaId;

	@Column(name = "facility_id")
	private Integer facilityId;
	
	@Column(name = "training_centre")
    private int trainingCentre;
	
	@Column(name = "sanction_order")
    private String sanctionOrder;

	@Column(name = "room_number")
	private int roomNumber;
	
	@Column(name = "roof_type")
	private String roofType;
	
	@Column(name = "false_ceiling")
	private String falseCeiling;
	
	@Column(name = "ceiling_height")
	private Float ceilingHeight;
	
	@Column(name = "length")
	private Float length;
	
	@Column(name = "width")
	private Float width;
	
	@Column(name = "area")
	private Float area;
	
	@Column(name = "window_area")
	private Float windowArea;
	
	@Column(name = "air_conditioning")
	private String airConditioning;
	
	@Column(name = "cot")
	private Integer cot;
	
	@Column(name = "mattress")
	private Integer mattress;
	
	@Column(name = "bed_sheet")
	private Integer bedSheet;
	
	@Column(name = "storage")
	private String storage;
	
	@Column(name = "info_board")
	private String infoBoard;
	
	@Column(name = "students_permitted")
	private Integer studentsPermitted;
	
	@Column(name = "lights")
	private Integer lights;
	
	@Column(name = "fans")
	private Integer fans;

	@Column(name = "type_of_roof_file_path")
	private String typeOfRoofFilePath;
	
	@Column(name = "false_ceiling_file_path")
	private String falseCeilingFilePath;
	
	@Column(name = "ceiling_height_file_path")
	private String ceilingHeightFilePath;
	
	@Column(name = "area_file_path")
	private String areaFilePath;
	
	@Column(name = "window_area_file_path")
	private String windowAreaFilePath;
	
	@Column(name = "air_conditioning_file_path")
	private String airConditioningFilePath;
	
	@Column(name = "cot_file_path")
	private String cotFilePath;
	
	@Column(name = "mattress_file_path")
	private String mattressFilePath;
	
	@Column(name = "bed_sheet_file_path")
	private String bedSheetFilePath;
	
	@Column(name = "storage_file_path")
	private String storageFilePath;
	
	@Column(name = "info_board_file_path")
	private String infoBoardFilePath;
	
	@Column(name = "lights_file_path")
	private String lightsFilePath;
	
	@Column(name = "fans_file_path")
	private String fansFilePath;
	
	@Column(name = "rf_room_capacity")
	private int rfRoomCapacity;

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
