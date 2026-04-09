package com.TaskManagement.Entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.TaskManagement.Enum.SprintState;

import jakarta.persistence.*;

@Entity
@Table(name="sprints")
public class Sprint
{
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private long id;
  
  private String sprintName;
  private LocalDate startDate;
  private LocalDate endDate;
  private LocalDateTime createdAt=LocalDateTime.now();
  public LocalDateTime getCreatedAt() {
	return createdAt;
}
  public void setCreatedAt(LocalDateTime createdAt) {
	this.createdAt = createdAt;
  }
  public Long getProjectId() {
	return projectId;
  }
  public void setProjectId(Long projectId) {
	this.projectId = projectId;
  }
  public SprintState getState() {
	return state;
  }
  public void setState(SprintState state) {
	this.state = state;
  }
  private Long projectId;
  private SprintState state;
  
  
  
  public long getId() {
	return id;
  }
  public void setId(long id) {
	this.id = id;
  }
  public String getSprintName() {
	return sprintName;
  }
  public void setSprintName(String sprintName) {
	this.sprintName = sprintName;
  }
  public LocalDate getStartDate() {
	return startDate;
  }
  public void setStartDate(LocalDate startDate) {
	this.startDate = startDate;
  }
  public LocalDate getEndDate() {
	return endDate;
  }
  public void setEndDate(LocalDate endDate) {
	this.endDate = endDate;
  }
}
