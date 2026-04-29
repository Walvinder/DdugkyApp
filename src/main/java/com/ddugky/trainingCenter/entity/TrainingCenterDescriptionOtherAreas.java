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
@Table(name = "training_center_description_other_areas")
public class TrainingCenterDescriptionOtherAreas {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tc_desc_other_areas_id")
	private Long tcDescOtherAreasId;
	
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
	
	@Column(name="corridor_no")
	private String corridorNo;
	
	@Column(name="length")
	private double length;
	
	@Column(name="width")
	private double width;
	
	@Column(name="areas")
	private double areas;
	
	@Column(name="lights")
	private int lights;
	
	@Column(name="fans")
	private int fans;
	
	@Column(name="proof_image")
	private String proofImage;
	
	@Column(name="circulation_area")
	private double circulationArea;
	
	@Column(name="circulation_area_image")
	private String circulationAreaImage;
	
	@Column(name="open_space")
	private String openSpace;
	
	@Column(name="open_space_image")
	private String openSpaceImage;
	
	@Column(name="parking_space")
	private int parkingSpace;
	
	@Column(name="parking_space_image")
	private String parkingSpaceImage;

	@Column(name = "created_on")
	private Date createdOn;

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "updated_on")
	private Date updatedOn;

	@Column(name = "updated_by")
	private String updatedBy;

}
