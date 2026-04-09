package com.TaskManagement.Repository;


import java.util.List;
import java.util.Optional;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TaskManagement.Entity.FileAttachment;

@Repository
public interface AttachmentRepository extends JpaRepository<FileAttachment,Long> {
	
	
	Optional<FileAttachment>findByCloudId(String cloudId);
	List<FileAttachment>findByIssueId(Long issueId);
	

}



