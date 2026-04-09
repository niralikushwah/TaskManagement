package com.TaskManagement.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.TaskManagement.Entity.Issue;
import com.TaskManagement.Service.BacklogService;

@RestController
@RequestMapping
public class BacklogController {
    @Autowired
    private BacklogService backlogService;
    
    @GetMapping("/{projectId}")
    public ResponseEntity<List<Issue>>getBacklog(@PathVariable Long projectId)
    {
    	return ResponseEntity.ok(backlogService.getBacklog(projectId));
    }
    
    @PostMapping("/{projectId}/record")
    public ResponseEntity<String>recorder(@PathVariable Long projectId,@RequestBody List<Long>orderedIssueId)
    {
    	backlogService.recorderBacklog(projectId,orderedIssueId);
    	return ResponseEntity.ok("Backlog recorded");
    }
    
    @PutMapping("/add-tp-sprint/{issueId}/{sprintId}")
    public ResponseEntity<Issue>addIssueToSprint(@PathVariable Long issueId,@PathVariable Long sprintId)
    {
        return ResponseEntity.ok(backlogService.addIssueToSprint(issueId,sprintId));	
    }
    
    @GetMapping("/{projectId}/hierarchy")
    public ResponseEntity<Map<String,Object>>getHierarchy(@PathVariable Long projectId)
    {
    	return ResponseEntity.ok(backlogService.getBacklogHierArchy(projectId));
    }
}
