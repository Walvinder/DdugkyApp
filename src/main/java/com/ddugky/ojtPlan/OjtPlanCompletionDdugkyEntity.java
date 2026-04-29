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
@Table(name = "ojt_plan_completion_ddugky", schema = "public")
public class OjtPlanCompletionDdugkyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ojt_plan_completion_id")
    private Long ojtPlanCompletionId;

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
    private Integer workplaceId;

    @Column(name = "ojt_completion_certificate_file_name")
    private String ojtCompletionCertificateFileName;
    
    @Column(name = "ojt_start_date")
    private Date ojtStartDate;
    
    @Column(name = "ojt_end_date")
    private Date ojtEndDate;
    
    @Column(name = "training_center_id")
    private Long trainingCenterId;
    
    @Column(name = "ojt_certificate_issue_date")
    private Date ojtCertificateIssueDate;

    @Column(name = "grade")
    private String grade;

    @Column(name = "sanction_order")
    private String sanctionOrder;

    @Column(name = "state_code")
    private String stateCode;

    @Column(name = "pia_code", length = 20)
    private String piaCode;

    @Column(name = "hr_id", length = 20)
    private String hrId;

    @Column(name = "org_id", length = 20)
    private String orgId;

    @Column(name = "entity_code", length = 20)
    private String entityCode;
    
    
    
    @CreationTimestamp
    private LocalDateTime created_on= LocalDateTime.now();
    

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "updated_on")
    private LocalDateTime updatedOn;

    @Column(name = "updated_by")
    private String updatedBy;

    @Column(name = "status", length = 5)
    private String status;

	public Long getOjtPlanCompletionId() {
		return ojtPlanCompletionId;
	}

	public void setOjtPlanCompletionId(Long ojtPlanCompletionId) {
		this.ojtPlanCompletionId = ojtPlanCompletionId;
	}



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

	public Integer getWorkplaceId() {
		return workplaceId;
	}

	public void setWorkplaceId(Integer workplaceId) {
		this.workplaceId = workplaceId;
	}

	public String getOjtCompletionCertificateFileName() {
		return ojtCompletionCertificateFileName;
	}

	public void setOjtCompletionCertificateFileName(String ojtCompletionCertificateFileName) {
		this.ojtCompletionCertificateFileName = ojtCompletionCertificateFileName;
	}

	

	public Date getOjtCertificateIssueDate() {
		return ojtCertificateIssueDate;
	}

	public void setOjtCertificateIssueDate(Date ojtCertificateIssueDate) {
		this.ojtCertificateIssueDate = ojtCertificateIssueDate;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public String getSanctionOrder() {
		return sanctionOrder;
	}

	public void setSanctionOrder(String sanctionOrder) {
		this.sanctionOrder = sanctionOrder;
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

	public Date getOjtStartDate() {
		return ojtStartDate;
	}

	public void setOjtStartDate(Date ojtStartDate) {
		this.ojtStartDate = ojtStartDate;
	}

	public Date getOjtEndDate() {
		return ojtEndDate;
	}

	public void setOjtEndDate(Date ojtEndDate) {
		this.ojtEndDate = ojtEndDate;
	}

	public Long getTrainingCenterId() {
		return trainingCenterId;
	}

	public void setTrainingCenterId(Long trainingCenterId) {
		this.trainingCenterId = trainingCenterId;
	}
    
    
    
    


    
    
    
}

	
	
	
	
