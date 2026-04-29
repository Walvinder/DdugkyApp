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
@Table(name = "residential_hostel_facility")
public class NinthFormRequestEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "hostel_id")
	private Integer hostelId;

	@Column(name = "facility_id")
	private Integer facilityId;
	
	@Column(name = "training_centre")
    private int trainingCentre;
	
	@Column(name = "sanction_order")
    private String sanctionOrder;

	@Column(name = "hostels_separated")
	private String hostelsSeparated;
	
	@Column(name = "warden_caretaker_male")
	private String wardenCaretakerMale;
	
	@Column(name = "warden_caretaker_female")
	private String wardenCaretakerFemale;
	
	@Column(name = "security_guards")
	private String securityGuards;
	
	@Column(name = "male_doctor")
	private String maleDoctor;
	
	@Column(name = "female_doctor")
	private String femaleDoctor;
	
	@Column(name = "hostels_separated_file")
	private String hostelsSeparatedFile;
	
	@Column(name = "warden_caretaker_male_file")
	private String wardenCaretakerMaleFile;
	
	@Column(name = "warden_caretaker_female_file")
	private String wardenCaretakerFemaleFile;
	
	@Column(name = "security_guards_file")
	private String securityGuardsFile;
	
	@Column(name = "male_doctor_file")
	private String maleDoctorFile;
	
	@Column(name = "female_doctor_file")
	private String femaleDoctorFile;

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
