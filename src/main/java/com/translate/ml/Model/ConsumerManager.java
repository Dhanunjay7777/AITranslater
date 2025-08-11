package com.translate.ml.Model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.translate.ml.repository.ConsumerRepository;

@Service
public class ConsumerManager 
{
	@Autowired
	ConsumerRepository CR;
	
	public String insertUser(Consumer C) 
	{
		try
		{
			if(CR.validateEmail(C.email)>0)
			return "alredyexist";
			
			if (CR.validateUsername(C.getUsername()) > 0)
	            return "alredytaken";
			
			CR.save(C);
			return "redirectLogin";
		}
		catch (Exception e)
		{
			return e.getMessage();
		}
	}

	public String verifyedotp(Long useridSession, String verifystatus) 
	{
		try 
		{
		int rowsAffected = CR.verifyotp(useridSession,verifystatus);
		if(rowsAffected>0)
		{
			return "200";
		}
		else
		{
			return "404";
		}
				
	}
	catch(Exception e) 
	{
		return e.getMessage();
	}
		

}

	public Consumer loginUser(String first, String password) {
		try
		{
			Consumer C = CR.loginvalidate(first, password);
			return C;
		}
		catch(Exception e)
		{
			return null;
		}
	}
	
	public String changePassword(Long userid, String newpwd) {
		try
		{
			int changepwdeffected = CR.changepass(userid,newpwd);
			if(changepwdeffected>0)
			{
				return "changed";
			}
			else
			{
				return "password failure";
			}
			
		}
		catch (Exception e) 
		{
			return e.getMessage();
		}	}

	public String resetPass(String email, String newPassword) {
		try 
		{
		int rowsAffected = CR.updatepassword(email,newPassword);
		if(rowsAffected>0)
		{
			return "success";
		}
		else
		{
			return "No User Exist";
		}
				
	}
	catch(Exception e) 
	{
		return e.getMessage();
	}
	
	}

	public String findEmail(String email) {
	    try {
	        if (CR.validateEmail(email) > 0) {
	            return "exist"; 
	        } else {
	            return "not_exist"; // Email does not exist
	        }
	    } catch (Exception e) {
	        // Log the error with a meaningful message
	        System.err.println("Error while checking email existence: " + e.getMessage());
	        return "error"; // Return an error indicator if something goes wrong
	    }
	}

	public String updateImage(String userid, String profileImage) {
		try 
		{
		int rowsAffected = CR.updateImage(userid,profileImage);
		if(rowsAffected>0)
		{
			return "200";
		}
		else
		{
			return "404";
		}
				
	}
	catch(Exception e) 
	{
		return e.getMessage();
	}
	}

		
	}
