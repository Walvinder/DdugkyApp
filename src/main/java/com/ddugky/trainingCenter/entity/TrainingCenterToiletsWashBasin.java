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
@Table(name = "training_center_toilets_wash_basin")
public class TrainingCenterToiletsWashBasin {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tc_toilet_washbasin_id")
	private Long tcToiletWashBasinId;
	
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
	
	@Column(name="male_toilet")
	private int maleToilet;
	
	@Column(name="male_toilet_proof")
	private String maleToiletProof;
	
	@Column(name="male_toilet_signage_proof")
	private String maleToiletSignageProof;
	
	@Column(name="female_toilet")
	private int femaleToilet;
	
	@Column(name="female_toilet_proof")
	private String femaleToiletProof;
	
	@Column(name="female_toilet_signage_proof")
	private String femaleToiletSignageProof;
	
	@Column(name="male_urinals")
	private int maleUrinals;
	
	@Column(name="male_urinals_image")
	private String maleUrinalsImage;
	
	@Column(name="male_wash_basin")
	private int maleWashBasin;
	
	@Column(name="male_wash_basin_image")
	private String maleWashBasinImage;
	
	@Column(name="female_wash_basin")
	private int femaleWashBasin;
	
	@Column(name="female_wash_basin_image")
	private String femaleWashBasinImage;
	
	@Column(name="female_capacity")
	private int femaleCapacity;
	
	@Column(name="male_capacity")
	private int maleCapacity;
	
	@Column(name="overhead_tanks")
	private String overheadTanks;
	
	@Column(name="overhead_tanks_image")
	private String overheadTanksImage;
	
	@Column(name="flooring_type")
	private String flooringType;
	
	@Column(name="flooring_type_image")
	private String flooringTypeImage;

	@Column(name = "created_on")
	private Date createdOn;

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "updated_on")
	private Date updatedOn;

	@Column(name = "updated_by")
	private String updatedBy;

}
