package com.TaskManagement.Cloud;

import org.springframework.web.multipart.MultipartFile;

import com.TaskManagement.DTO.StorageResult;

public interface StorageService {
   StorageResult store(MultipartFile file,String folder);
   void delete(String cloudId);
}
