package com.TaskManagement.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="user_profile_update")

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserProfileUpdate
{
   @Id
   @GeneratedValue(strategy=GenerationType.IDENTITY)
   private long id;
   
   public long getId() {
	return id;
}
   public void setId(long id) {
	this.id = id;
   }
   public String getUserName() {
	return userName;
   }
   public void setUserName(String userName) {
	this.userName = userName;
   }
   public String getOfficialEmail() {
	return officialEmail;
   }
   public void setOfficialEmail(String OfficialEmail) {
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
   public LocalDateTime getCreatedAt() {
	return createdAt;
   }
   public void setCreatedAt(LocalDateTime createdAt) {
	this.createdAt = createdAt;
   }
   @Column(nullable=false)
   private String userName;
   @Column(unique=true,nullable=false)
   private String officialEmail;
   
   private String department;
   private String designation;
   private String organizationName;
   
   private boolean active=true;
   private LocalDateTime createdAt= LocalDateTime.now();
}
