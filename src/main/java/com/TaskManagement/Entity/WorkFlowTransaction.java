package com.TaskManagement.Entity;

import java.util.HashSet;
import java.util.Set;

import com.TaskManagement.Enum.IssueStatus;
import com.TaskManagement.Enum.Role;

import jakarta.persistence.*;

@Entity
@Table(name="work_flow_transactions",indexes= {@Index(name="idx_wf_from_to",columnList="workflow_id,fromStatus,toStatus")})
public class WorkFlowTransaction
{
 
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  
  @ManyToOne(fetch=FetchType.LAZY)
  @JoinColumn(name="workflow_id",nullable=false)
  private WorkFlow workFlow;
  
  @Column(nullable=false)
  private IssueStatus fromStatus;
  
  @Column(nullable=false)
  private IssueStatus toStatus;
  
  public WorkFlow getWorkFlow() {
	return workFlow;
}

  public void setWorkFlow(WorkFlow workFlow) {
	this.workFlow = workFlow;
  }

  public IssueStatus getFromStatus() {
	return fromStatus;
  }

  public void setFromStatus(IssueStatus fromStatus) {
	this.fromStatus = fromStatus;
  }

  public IssueStatus getToStatus() {
	return toStatus;
  }

  public void setToStatus(IssueStatus toStatus) {
	this.toStatus = toStatus;
  }

  public String getName() {
	return name;
  }

  public void setName(String name) {
	this.name = name;
  }

  public Set<Role> getAllowedRole() {
	return allowedRole;
  }

  public void setAllowedRole(Set<Role> allowedRole) {
	this.allowedRole = allowedRole;
  }

  private String name;
  
  private Set<Role>allowedRole = new HashSet<>();
  
  
}
