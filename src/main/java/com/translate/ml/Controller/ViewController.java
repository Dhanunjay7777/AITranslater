package com.translate.ml.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.translate.ml.Model.ConsumerManager;

@Controller
@RequestMapping("/")
public class ViewController 
{
	@Autowired
	ConsumerManager CM;
	
	@GetMapping("/")
	public ModelAndView Mainhome()
	{
		ModelAndView MV = new ModelAndView();
		MV.setViewName("mainhome");
		return MV;
	}
	
	@GetMapping("/register")
	public ModelAndView register()
	{
		ModelAndView MV = new ModelAndView();
		MV.setViewName("Register");
		return MV;
	}
	
	
	@GetMapping("/login")
	public ModelAndView login()
	{
		ModelAndView MV = new ModelAndView();
		MV.setViewName("login");
		return MV;
	}
	
//	@GetMapping("/error")
//	public String handleError()
//	{
//		return "error";
//	}
//	
	@GetMapping("/myhome")
	public ModelAndView myhome()
	{
		ModelAndView MV = new ModelAndView();
		MV.setViewName("userhome");
		return MV;
	}
	@GetMapping("/device")
	public ModelAndView Scan()
	{
		ModelAndView MV = new ModelAndView();
		MV.setViewName("ScanTranslater");
		return MV;
	}
	@GetMapping("/result")
	public ModelAndView Translated()
	{
		ModelAndView MV = new ModelAndView();
		MV.setViewName("result");
		return MV;
	}
	@GetMapping("/speech")
	public ModelAndView SpeechTrans()
	{
		ModelAndView MV = new ModelAndView();
		MV.setViewName("speechtrans");
		return MV;
	}
	
	@GetMapping("/verify")
	public ModelAndView verify()
	{
		ModelAndView MV = new ModelAndView();
		MV.setViewName("verify");
		return MV;
	}
	
	@GetMapping("/changepwd")
	public ModelAndView changepass()
	{
		ModelAndView MV = new ModelAndView();
		MV.setViewName("changepwd");
		return MV;
	}
	
	@GetMapping("/forgot-password")
	public ModelAndView forgotpass()
	{
		ModelAndView MV = new ModelAndView();
		MV.setViewName("forgot-password");
		return MV;
	}
	
	@GetMapping("/forgot")
	public ModelAndView forgot()
	{
		ModelAndView MV = new ModelAndView();
		MV.setViewName("forgot");
		return MV;
	}
	
	@GetMapping("/myprofile")
	public ModelAndView myprofile()
	{
		ModelAndView MV = new ModelAndView();
		MV.setViewName("profile");
		return MV;
	}
	
	@GetMapping("/Logout")
	public ModelAndView Logout()
	{
		ModelAndView MV = new ModelAndView();
		MV.setViewName("Logout");
		return MV;
	}
	@GetMapping("/text")
	public ModelAndView Text()
	{
		ModelAndView MV = new ModelAndView();
		MV.setViewName("texttranslate");
		return MV;
	}
	
	
}
