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

@Entity
@Data
@Table(name = "residential_infrastructure")
public class SecondInfrastructureDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "infrastructure_id")
	private Integer infrastructureId;

	@Column(name = "facility_id")
	private Integer facilityId;
	
	@Column(name = "training_centre")
    private int trainingCentre;
	
	@Column(name = "sanction_order")
    private String sanctionOrder;

	@Column(name = "ownership")
	private String ownership;
	
	@Column(name = "building_area")
	private String buildingArea;
	
	@Column(name = "roof")
	private String roof;
	
	@Column(name = "plastering")
	private String plastering;
	
	@Column(name = "emp_letter_file")
	private String empLetterFile;
	
	@Column(name = "building_plan")
	private String buildingPlan;
	
	@Column(name = "photos_building")
	private String photosBuilding;
	
	@Column(name = "photos_walls")
	private String photosWalls;

	@Column(name = "org_id")
	private String orgId;

	@Column(name = "hr_id")
	private String hrId;

	@Column(name = "entity_code")
	private String entityCode;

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

}
