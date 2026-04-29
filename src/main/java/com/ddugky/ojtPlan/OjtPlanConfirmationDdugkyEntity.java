package com.ddugky.ojtPlan;

import java.time.LocalDateTime;
import java.util.Date;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "ojt_plan_confirmation_ddugky")
public class OjtPlanConfirmationDdugkyEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ojt_plan_confirmation_id")
    private Long ojtPlanConfirmationId;

    @Column(name = "ojt_plan_id")
    private Long ojtPlanId;

    @Column(name = "batch_id")
    private Long batchId;

    @Column(name = "batch_size")
    private Integer batchSize;

    @Column(name = "candidate_id")
    private String candidateId;

    @Column(name = "employer_id")
    private Integer employerId;
    
    @Column(name = "workplace_id")
    private Integer workPlaceId;

    @Column(name = "ojt_letter_file_name")
    private String ojtLetterFileName;

    @Column(name = "ojt_confirmation_date")
    private Date ojtConfirmationDate;

    @Column(name = "date_of_acceptance")
    private Date dateOfAcceptance;

    @Column(name = "stipend")
    private String stipend;

    @Column(name = "pia_name")
    private String piaName;

    @Column(name = "sanction_order")
    private String sanctionOrder;

    @Column(name = "sanction_order_date")
    private String sanctionOrderDate; 
    // If this should be a date, change to LocalDate

    @Column(name = "state_code")
    private String stateCode;

    @Column(name = "pia_code")
    private String piaCode;

    @Column(name = "hr_id")
    private String hrId;

    @Column(name = "org_id")
    private String orgId;

    @Column(name = "entity_code")
    private String entityCode;

//    @Column(name = "created_on")
//    private LocalDateTime createdOn;

    

    @CreationTimestamp
    private LocalDateTime created_on= LocalDateTime.now();

    
    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "updated_on")
    private LocalDateTime updatedOn;

    @Column(name = "updated_by")
    private String updatedBy;

    @Column(name = "status")
    private String status;

	

	public Long getOjtPlanConfirmationId() {
		return ojtPlanConfirmationId;
	}

	public void setOjtPlanConfirmationId(Long ojtPlanConfirmationId) {
		this.ojtPlanConfirmationId = ojtPlanConfirmationId;
	}

	public Long getOjtPlanId() {
		return ojtPlanId;
	}

	public void setOjtPlanId(Long ojtPlanId) {
		this.ojtPlanId = ojtPlanId;
	}

	

	public Long getBatchId() {
		return batchId;
	}

	public void setBatchId(Long batchId) {
		this.batchId = batchId;
	}

	public Integer getBatchSize() {
		return batchSize;
	}

	public void setBatchSize(Integer batchSize) {
		this.batchSize = batchSize;
	}

	public String getCandidateId() {
		return candidateId;
	}

	public void setCandidateId(String candidateId) {
		this.candidateId = candidateId;
	}

	public Integer getEmployerId() {
		return employerId;
	}

	public void setEmployerId(Integer employerId) {
		this.employerId = employerId;
	}

	public String getOjtLetterFileName() {
		return ojtLetterFileName;
	}

	public void setOjtLetterFileName(String ojtLetterFileName) {
		this.ojtLetterFileName = ojtLetterFileName;
	}

	

	public Date getOjtConfirmationDate() {
		return ojtConfirmationDate;
	}

	public void setOjtConfirmationDate(Date ojtConfirmationDate) {
		this.ojtConfirmationDate = ojtConfirmationDate;
	}

	public Date getDateOfAcceptance() {
		return dateOfAcceptance;
	}

	public void setDateOfAcceptance(Date dateOfAcceptance) {
		this.dateOfAcceptance = dateOfAcceptance;
	}

	public String getStipend() {
		return stipend;
	}

	public void setStipend(String stipend) {
		this.stipend = stipend;
	}

	public String getPiaName() {
		return piaName;
	}

	public void setPiaName(String piaName) {
		this.piaName = piaName;
	}

	public String getSanctionOrder() {
		return sanctionOrder;
	}

	public void setSanctionOrder(String sanctionOrder) {
		this.sanctionOrder = sanctionOrder;
	}

	public String getSanctionOrderDate() {
		return sanctionOrderDate;
	}

	public void setSanctionOrderDate(String sanctionOrderDate) {
		this.sanctionOrderDate = sanctionOrderDate;
	}

	public String getStateCode() {
		return stateCode;
	}

	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	public String getPiaCode() {
		return piaCode;
	}

	public void setPiaCode(String piaCode) {
		this.piaCode = piaCode;
	}

	public String getHrId() {
		return hrId;
	}

	public void setHrId(String hrId) {
		this.hrId = hrId;
	}

	public String getOrgId() {
		return orgId;
	}

	public void setOrgId(String orgId) {
		this.orgId = orgId;
	}

	public String getEntityCode() {
		return entityCode;
	}

	public void setEntityCode(String entityCode) {
		this.entityCode = entityCode;
	}

	

	public LocalDateTime getCreated_on() {
		return created_on;
	}

	public void setCreated_on(LocalDateTime created_on) {
		this.created_on = created_on;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public LocalDateTime getUpdatedOn() {
		return updatedOn;
	}

	public void setUpdatedOn(LocalDateTime updatedOn) {
		this.updatedOn = updatedOn;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Integer getWorkPlaceId() {
		return workPlaceId;
	}

	public void setWorkPlaceId(Integer workPlaceId) {
		this.workPlaceId = workPlaceId;
	}
    
    
    
    
}

	
	
	
	
