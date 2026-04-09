package com.TaskManagement.Entity;

import java.time.LocalDateTime;

import com.TaskManagement.Enum.IssuePriority;
import com.TaskManagement.Enum.IssueStatus;
import com.TaskManagement.Enum.IssueType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.*;

@Entity
@Table(name="issues")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Issue
{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    
    private String issueTitle;
    private String issueKey;
    @Column(length=2000)
    private String description;
    
    @Enumerated(EnumType.STRING)
    private IssueType issueType;
    
    @Enumerated(EnumType.STRING)
    private IssueStatus issueStatus;
    
    @Enumerated(EnumType.STRING)
    private IssuePriority priority;
    
    private String assigneeEmail;
    private String reporterEmali;
    
    private Long epicId;
    private Long sprintId;
    private Long workFlowId;
    private Long projectId;
    private Long parentIssueId;
    public Long getParentIssueId() {
		return parentIssueId;
	}
	public void setParentIssueId(Long parentIssueId) {
		this.parentIssueId = parentIssueId;
	}
	private Integer backlogPosition;
    
    public Integer getBacklogPosition() {
		return backlogPosition;
	}
	public void setBacklogPosition(Integer backlogPosition) {
		this.backlogPosition = backlogPosition;
	}
	public Long getWorkFlowId() {
		return workFlowId;
	}
	public void setWorkFlowId(Long workFlowId) {
		this.workFlowId = workFlowId;
	}
	public Long getProjectId() {
		return projectId;
	}
	public void setProjectId(Long projectId) {
		this.projectId = projectId;
	}
	private LocalDateTime createdA=LocalDateTime.now();
    private LocalDateTime updatedAt=LocalDateTime.now();
    private LocalDateTime dueDate;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getIssueTitle() {
		return issueTitle;
	}
	public void setIssueTitle(String issueTitle) {
		this.issueTitle = issueTitle;
	}
	public String getIssueKey() {
		return issueKey;
	}
	public void setIssueKey(String issueKey) {
		this.issueKey = issueKey;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public IssueType getIssueType() {
		return issueType;
	}
	public void setIssueType(IssueType issueType) {
		this.issueType = issueType;
	}
	public IssueStatus getIssueStatus() {
		return issueStatus;
	}
	public void setIssueStatus(IssueStatus issueStatus) {
		this.issueStatus = issueStatus;
	}
	public IssuePriority getPriority() {
		return priority;
	}
	public void setPriority(IssuePriority priority) {
		this.priority = priority;
	}
	public String getAssigneeEmail() {
		return assigneeEmail;
	}
	public void setAssigneeEmail(String assigneeEmail) {
		this.assigneeEmail = assigneeEmail;
	}
	public String getReporterEmali() {
		return reporterEmali;
	}
	public void setReporterEmali(String reporterEmali) {
		this.reporterEmali = reporterEmali;
	}
	public Long getEpicId() {
		return epicId;
	}
	public void setEpicId(Long epicId) {
		this.epicId = epicId;
	}
	public Long getSprintId() {
		return sprintId;
	}
	public void setSprintId(Long sprintId) {
		this.sprintId = sprintId;
	}
	public LocalDateTime getCreatedA() {
		return createdA;
	}
	public void setCreatedA(LocalDateTime createdA) {
		this.createdA = createdA;
	}
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	public LocalDateTime getDueDate() {
		return dueDate;
	}
	public void setDueDate(LocalDateTime dueDate) {
		this.dueDate = dueDate;
	} 
}
