package com.TaskManagement.DTO;

import lombok.*;

@Data

@Builder
public class StorageResult {

	private final String url;
	private final String cloudId;
	
	public StorageResult(String url,String cloudId)
	{
		this.url=url;
		this.cloudId=cloudId;
	}
	
	public String getUrl() {
		return url;
	}
	public String getCloudId() {
		return cloudId;
	}
	
	
}
