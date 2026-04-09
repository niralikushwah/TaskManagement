package com.TaskManagement.Entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="work_flows")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkFlow
{
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  
  @Column(unique=true,nullable=false)
  private String workFlowName;
  
  @Column(length=1000)
  private String description;
  
  private LocalDateTime createdAt = LocalDateTime.now();
  
  @OneToMany(mappedBy="workFlow")
  private List<WorkFlowTransaction> transactions = new ArrayList<>();
  
  public Long getId()
  {
	  return id;
  }
  
  public void setId(Long id) {
		this.id = id;
	  }

  public String getWorkFlowName() {
	return workFlowName;
  }

  public void setWorkFlowName(String workFlowName) {
	this.workFlowName = workFlowName;
  }

  public String getDescription() {
	return description;
  }

  public void setDescription(String description) {
	this.description = description;
  }

  public LocalDateTime getCreatedAt() {
	return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
	this.createdAt = createdAt;
  }

  public List<WorkFlowTransaction> getTransactions() {
	return transactions;
  }

  public void setTransactions(List<WorkFlowTransaction> transactions) {
	this.transactions = transactions;
  }

 
}
