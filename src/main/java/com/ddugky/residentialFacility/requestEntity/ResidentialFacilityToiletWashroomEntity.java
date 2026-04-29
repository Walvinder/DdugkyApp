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
@Table(name = "residential_toilet_washroom")
public class ResidentialFacilityToiletWashroomEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "rf_toilet_id")
	private Long rfToiletId;

	@Column(name = "facility_id")
	private int facilityId;
	
	@Column(name = "training_centre")
    private int trainingCentre;
	
	@Column(name = "sanction_order")
    private String sanctionOrder;
	
	@Column(name = "urinal")
	private int urinal;
	
	@Column(name = "washbasin")
	private int washbasin;
	
	@Column(name = "overhead_tank")
	private String overheadTank;

	@Column(name = "urinal_file")
	private String urinalFile;
	
	@Column(name = "washbasin_file")
	private String washbasinFile;
	
	@Column(name = "overhead_tank_file")
	private String overheadTankFile;
	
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
