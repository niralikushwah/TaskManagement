package com.TaskManagement.Entity;

import com.TaskManagement.Enum.IssueStatus;

import jakarta.persistence.*;

@Entity
@Table(name="subTasks")
public class SubTask
{
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private long id;
  
  private long parentIssueId;
  private String issueTitle;
  
  private IssueStatus issueStatus;

  public long getId() {
	return id;
  }

  public void setId(long id) {
	this.id = id;
  }

  public long getParentIssueId() {
	return parentIssueId;
  }

  public void setParentIssueId(long parentIssueId) {
	this.parentIssueId = parentIssueId;
  }

  public String getIssueTitle() {
	return issueTitle;
  }

  public void setIssueTitle(String issueTitle) {
	this.issueTitle = issueTitle;
  }

  public IssueStatus getIssueStatus() {
	return issueStatus;
  }

  public void setIssueStatus(IssueStatus issueStatus) {
	this.issueStatus = issueStatus;
  }
  
  
}
