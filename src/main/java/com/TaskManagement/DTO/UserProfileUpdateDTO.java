package com.TaskManagement.DTO;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserProfileUpdateDTO 
{
  public String userName;
  public String officialEmail;
  public String department;
  
  public String getUserName() {
	return userName;
  }
  public void setUserName(String userName) {
	this.userName = userName;
  }
  public String getOfficialEmail() {
	return officialEmail;
  }
  public void setOfficialEmail(String officialEmail) {
	this.officialEmail = officialEmail;
  }
  public String getDepartment() {
	return department;
  }
  public void setDepartment(String department) {
	this.department = department;
  }
  public String getDesignation() {
	return designation;
  }
  public void setDesignation(String designation) {
	this.designation = designation;
  }
  public String getOrganizationName() {
	return organizationName;
  }
  public void setOrganizationName(String organizationName) {
	this.organizationName = organizationName;
  }
  public boolean isActive() {
	return active;
  }
  public void setActive(boolean active) {
	this.active = active;
  }
  public String designation;
  public String organizationName;
  public boolean active;
}
