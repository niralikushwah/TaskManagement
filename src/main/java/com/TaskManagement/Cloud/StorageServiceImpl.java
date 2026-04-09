package com.TaskManagement.Cloud;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.TaskManagement.DTO.StorageResult;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class StorageServiceImpl implements StorageService{

	@Autowired
	private Cloudinary cloudinary;
	
	@Override
	public StorageResult store(MultipartFile file,String folder)
	{
		try
		{
			Map<String,Object>result=cloudinary.uploader().upload(file.getBytes(),
					                 ObjectUtils.asMap("folder",folder,"resource_type","auto"));
			return new StorageResult((String)result.get("source_url"),
			                         (String)result.get("cloud_id"));
		}catch(Exception e) {
			throw new RuntimeException("Upload Failed",e);
		}
	}
	
	@Override
	public void delete(String cloudId)
	{
		try
		{
			cloudinary.uploader().destroy(cloudId, ObjectUtils.asMap("resource_type","auto"));
			
		}catch(Exception e) {
			throw new RuntimeException("Delete Failed");
		}
	}
}
