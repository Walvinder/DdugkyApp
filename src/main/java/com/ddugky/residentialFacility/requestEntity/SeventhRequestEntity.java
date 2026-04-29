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
@Table(name = "residential_non_living")
public class SeventhRequestEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "non_living_id")
	private Integer nonLivingId;
	
	@Column(name = "facility_id")
	private Integer facilityId;
	
	@Column(name = "training_centre")
    private int trainingCentre;
	
	@Column(name = "sanction_order")
    private String sanctionOrder;
	
	@Column(name = "prepared_food")
	private String preparedFood;
	
	@Column(name = "kitchen_length")
	private double kitchenLength;
	
	@Column(name = "kitchen_width")
	private double kitchenWidth;
	
	@Column(name = "kitchen_area")
	private double kitchenArea;
	
	@Column(name = "separate_areas")
	private String separateAreas;
	
	@Column(name = "no_of_seats")
	private Integer noOfSeats;
	
	@Column(name = "wash_area")
	private String washArea;
	
	@Column(name = "tv_available")
	private String tvAvailable;
	
	@Column(name = "dining_length")
	private double diningLength;
	
	@Column(name = "dining_width")
	private double diningWidth;
	
	@Column(name = "dining_area")
	private double diningArea;
	
	@Column(name = "dining_recreation_length")
	private double diningRecreationLength;
	
	@Column(name = "dining_recreation_width")
	private double diningRecreationWidth;
	
	@Column(name = "dining_recreation_area")
	private double diningRecreationArea;
	
	@Column(name = "recreation_length")
	private double recreationLength;
	
	@Column(name = "recreation_width")
	private double recreationWidth;
	
	@Column(name = "recreation_area")
	private double recreationArea;
	
	@Column(name = "reception_area")
	private String receptionArea;
	
	@Column(name = "dining_area_file")
	private String diningAreaFile;
	
	@Column(name = "recreation_area_file")
	private String recreationAreaFile;
	
	@Column(name = "dining_recreation_area_file")
	private String diningRecreationAreaFile;
	
	@Column(name = "prepared_food_file")
	private String preparedFoodFile;
	
	@Column(name = "reception_area_file")
	private String receptionAreaFile;
	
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
