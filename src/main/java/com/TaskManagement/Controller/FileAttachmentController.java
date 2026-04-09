package com.TaskManagement.Controller;
import java.io.InputStream;
import java.net.URL;

import org.apache.http.HttpHeaders;
import org.apache.tomcat.util.http.fileupload.FileUploadException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.TaskManagement.Entity.FileAttachment;
import com.TaskManagement.Service.FileAttachmentService;


@RestController
@RequestMapping("/api/attachment")
public class FileAttachmentController {
	
	@Autowired
	private FileAttachmentService attachmentService;
	
	
	@PostMapping("/upload/{issueID}")
	public ResponseEntity<FileAttachment>uploadFile(@RequestParam Long issueId,
			                                        @RequestParam MultipartFile file,
			                                        @RequestParam String uploaderBy){
		return ResponseEntity.ok(attachmentService.upload(issueId, file, uploaderBy));
	}
	
	@GetMapping("/downlodFile/{id}")
	public ResponseEntity<Void>download(@PathVariable Long id){
		FileAttachment attachment = attachmentService.getFileById(id);
		
		return ResponseEntity.status(HttpStatus.FOUND)
				             .header(HttpHeaders.LOCATION,attachment.getStoragePath())
				             .build();
	}
	
	@GetMapping("/downloadFile/stream/{id}")
	public ResponseEntity<Resource>downloadFileForSystem(@PathVariable Long id) throws Exception{
		
		FileAttachment attach = attachmentService.getFileById(id);
		URL url =new URL(attach.getStoragePath());
		InputStream is= url.openStream();
		
		InputStreamResource resource= new InputStreamResource(is);
		
		return ResponseEntity.ok().header(HttpHeaders.CONTENT_LOCATION, "attachment;FileName=\""+attach.getFileName()+"\"")
				                  .contentType(MediaType.parseMediaType(attach.getContentType()))
				                  .body(resource);
		
	}
	
	@DeleteMapping("/deleteFile/{id}")
	public ResponseEntity<String>deletefile(@PathVariable Long id) throws FileUploadException{
		attachmentService.deleteFile(id);
		return ResponseEntity.ok("Attachment deleted successfully");
	}
	


}
