package com.TaskManagement.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.TaskManagement.Entity.Issue;
import com.TaskManagement.Entity.Sprint;
import com.TaskManagement.Enum.IssueStatus;
import com.TaskManagement.Enum.SprintState;
import com.TaskManagement.Repository.IssueRepository;
import com.TaskManagement.Repository.SprintRepository;



@Service
public class SprintService
{
   @Autowired
   private SprintRepository sprintRepo;
    
   @Autowired
   private IssueRepository issueRepo;
   
   public Sprint createSprint(Sprint sprint)
   {
	   sprint.setState(SprintState.PLANNED);
	        return sprintRepo.save(sprint);
   }
   
   @Transactional
   public Issue assignIssueSprint(Long sprintId,Long issueId)
   {
	  Sprint sprint= sprintRepo.findById(sprintId).orElseThrow(()-> new RuntimeException("Sprint not found"));
	  
	  Issue issue= issueRepo.findById(issueId).orElseThrow(()-> new RuntimeException("Issue not Found"));
	  
	  if(sprint.getState()==SprintState.COMPLETE)
	  {
		 throw new RuntimeException("Cannot add task to complete sprint");
	  }
	  issue.setSprintId(sprintId);
	  return issueRepo.save(issue);
   }
 
   @Transactional
   public Sprint startSprint(Long sprintId)
   {
	   Sprint sprint= sprintRepo.findById(sprintId).orElseThrow(()-> new RuntimeException("Sprint not found"));
	   if(sprint.getState() !=SprintState.PLANNED)
	   {
		   throw new  RuntimeException("Sprint not started yet");
	   }
	   
	   sprint.setState(SprintState.ACTIVE);
	   
	   if(sprint.getStartDate()==null)
	   {
		   sprint.setStartDate(LocalDate.now());
	   }
	   
	   return sprintRepo.save(sprint);
	   
   }
   
   @Transactional
   public Sprint closeSprint(Long sprintId)
   {
	   Sprint sprint= sprintRepo.findById(sprintId).orElseThrow(()-> new RuntimeException("Sprint not found"));
	   
	   sprint.setState(SprintState.COMPLETE);
	   if(sprint.getEndDate() ==null)
	   {
		   sprint.setEndDate(LocalDate.now());
	   }
	   
	   List<Issue>issues = issueRepo.findBySprintId(sprintId);
	   for(Issue i:issues)
	   {
		   if(i.getIssueStatus()!=IssueStatus.DONE)
		   {
			   i.setSprintId(null);
			   issueRepo.save(i);
		   }
	   }
	   return sprintRepo.save(sprint);
   }
   
   public Map<String,Object>getBurnDownData(Long sprintId)
   {
	   Sprint sprint= sprintRepo.findById(sprintId).orElseThrow(()-> new RuntimeException("Sprint not found"));
	   LocalDate start=sprint.getStartDate();
	   LocalDate end = sprint.getEndDate()!=null?sprint.getEndDate():LocalDate.now();
	   
	   List<Issue>issues=issueRepo.findBySprintId(sprintId);
	   int totalIssues=issues.size();
	   
	   Map<String,Object> chart=new LinkedHashMap<>();
	   
	   LocalDate cursor=start;
	   while(cursor.isAfter(end))
	   {
		   int completed=(int)issues.stream().filter(i->i.getIssueStatus()==IssueStatus.DONE).count();
		   
		   chart.put(cursor.toString(),totalIssues-completed);
		   cursor=cursor.plusDays(1);
		   
	   }
	   Map<String,Object>response=new HashMap<>();
	   response.put("SprintId",sprintId);
	   response.put("StartDate",start);
	   response.put("EndDate",end);
	   response.put("BurnDownData",chart);
	   
	   return response;
	   
   }
   
}
