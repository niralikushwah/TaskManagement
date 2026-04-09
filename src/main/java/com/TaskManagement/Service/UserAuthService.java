package com.TaskManagement.Service;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.TaskManagement.DTO.AuthResponseDTO;
import com.TaskManagement.DTO.ForgotPasswordRequestDTO;
import com.TaskManagement.DTO.LoginRequestDTO;
import com.TaskManagement.DTO.RegisterRequestDTO;
import com.TaskManagement.DTO.ResetPasswordRequestDTO;
import com.TaskManagement.Email.EmailService;
import com.TaskManagement.Entity.UserAuth;
import com.TaskManagement.Repository.UserAuthRepository;
import com.TaskManagement.Security.JWTToken;
import com.TaskManagement.Security.TokenBlockListService;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class UserAuthService {

	@Autowired
	private UserAuthRepository userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JWTToken jwt;
	
	@Autowired
	private EmailService emailService;
	
	@Autowired
	private TokenBlockListService tokenBlock;
	
	public String register(RegisterRequestDTO register)
	{
		Optional<UserAuth>existingEmail=userRepo.findByUserOfficialEmail(register.userOfficialEmail);
		if(existingEmail.isPresent())
		{
			throw new RuntimeException("User already exist");
		}
		
		UserAuth user = new UserAuth();
		user.setUserName(register.userName);
		user.setUserOfficialEmail(register.userOfficialEmail);
		user.setPassword(passwordEncoder.encode(register.password));
		user.setRole(register.role);
		
		userRepo.save(user);
		
		return "Registeration Successful"; 
	}
	
	public AuthResponseDTO login(LoginRequestDTO login)
	{
	   UserAuth user = userRepo.findByUserOfficialEmail(login.userOfficialEmail).orElseThrow(()-> new RuntimeException("User Not Found"));	
	   
	   if(passwordEncoder.matches(login.password,user.getPassword()))
	   {
		   throw new RuntimeException("Invalid Credential");
	   }
	   String token=jwt.generateToken(user);
	   return new AuthResponseDTO(token,"Logged in successfully");
	}
	
	public void forgotPassword(ForgotPasswordRequestDTO forgotPassword)
	{
		 UserAuth user = userRepo.findByUserOfficialEmail(forgotPassword.userOfficialEmail).orElseThrow(()->new RuntimeException("User Not Found"));
		 String token = UUID.randomUUID().toString();
		 user.setResetToken(token);
		 user.getResetTokenExpire();
		 new Date(System.currentTimeMillis()+10*60*1000);
		 
		 userRepo.save(user);
		 
		 String resetLink="http://localhost:7777/auth/reset-password?token="+token;
		 emailService.passwordMail(user.getUserOfficialEmail(),resetLink);
		 System.out.println("Reset Token : "+token);
	}
	
	public void resetPassword(ResetPasswordRequestDTO resetPassword)
	{
		UserAuth user = userRepo.findByResetToken(resetPassword.token).orElseThrow(()-> new RuntimeException("Invalid Token "));
		if(user.getResetTokenExpire().before(new Date()))
		{
			throw new RuntimeException("Token got Expired");
		}
		user.setPassword(passwordEncoder.encode(resetPassword.newPassword));
		user.setResetToken(null);
		user.setResetTokenExpire(null);
		
		userRepo.save(user);
	}
	public String loggedOut(HttpServletRequest request)
	{
		String header = request.getHeader("Authorization");
		String token = jwt.extractToken(header);
		
		if(token!=null)
		{
			tokenBlock.blockToken(token);
		}
		return "Logged Out Successfully...";
	}
}
