package com.TaskManagement.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="epics")
public class Epic
{  
   @Id
   @GeneratedValue(strategy=GenerationType.IDENTITY)
   private long id;
   
   private String title;
   private String summery;
   public long getId() {
	return id;
   }
   public void setId(long id) {
	this.id = id;
   }
   public String getTitle() {
	return title;
   }
   public void setTitle(String title) {
	this.title = title;
   }
   public String getSummery() {
	return summery;
   }
   public void setSummery(String summery) {
	this.summery = summery;
   }
   
}

