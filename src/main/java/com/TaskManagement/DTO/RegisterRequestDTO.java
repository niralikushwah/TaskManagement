package com.TaskManagement.DTO;


import lombok.*;
import com.TaskManagement.Enum.Role;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequestDTO {
  
	public String userName;
	public String userOfficialEmail;
	public String password;
	public Role role;
}
