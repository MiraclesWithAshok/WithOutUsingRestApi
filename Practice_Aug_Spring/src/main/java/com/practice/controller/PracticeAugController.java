package com.practice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.practice.entity.PracticeAug;
import com.practice.service.PracticeAugService;

@Controller
public class PracticeAugController {
	@Autowired
	PracticeAugService practiceAugService;
	@RequestMapping("register")
//	@ResponseBody
	  public String registraction() {
		return "register";
		  
	  }
	
	@RequestMapping("/save")
	//@ResponseBody
	public String saveTheData(@RequestParam("name") String name
			,@RequestParam("age") int age,
			@RequestParam("practiceEmail") String practiceEmail,
			@RequestParam("password") String password,
			Model model)
	
	{
		PracticeAug practiceAug=new PracticeAug();
//		practiceAug.setName(name);
//		//System.out.println(practiceAug.);
//		String name1=practiceAug.getName();
//		System.out.println(name1);
		practiceAug.setName(name);
		practiceAug.setAge(age);
		practiceAug.setPracticeEmail(practiceEmail);
		practiceAug.setPassword(password);
		practiceAugService.savingTheData(practiceAug);
		model.addAttribute("user",practiceAug);
		return"save";
		
		//return "success saving in database";
		
	}
	
	@RequestMapping("showAllUsers")
	public String fetchAllData(Model model) {
		List<PracticeAug>AllData=practiceAugService.fetchingAllUsers();
		model.addAttribute("allUsers",AllData);
		return "showAll";
		
	}
	@RequestMapping("/searchById")
	public String searchById() {
		return "searchById";
		
	}
	@RequestMapping("/fetchById")
	public String findByuserbasedOnPrimaryKey(@RequestParam("id") int id,Model model) {
		PracticeAug data= practiceAugService.findingByuserbasedOnPrimaryKey(id);
		model.addAttribute("user",data);
		return "save";
		
		
		
	}
	@RequestMapping("/searchByName")
	public String searchByName() {
		return "searchByName";
		
	}
	@RequestMapping("/fetchByName")
	public String findByuserbasedOnName(@RequestParam("name") String name,Model model) {
		PracticeAug data= practiceAugService.findingByuserbasedOnCustomField(name);
		model.addAttribute("user",data);
		return "save";
		
		
		
	}
	@RequestMapping("/searchByNameAndAge")
	public String searchByNameAndAge() {
		return "searchByNameAndAge";
		
	}
//	@RequestMapping("/fetchByNameAndAge")
//	public String findByuserbasedOnNameAndAge(@RequestParam("name") String name,@RequestParam("age") int age,Model model) {
//		PracticeAug data= practiceAugService.findingByuserbasedOnCustomFields(name,age);
//		model.addAttribute("user",data);
//		return "save";
//		
//		
//		
//	}
	@RequestMapping("/fetchByNameAndAge")
	public String findByuserbasedOnNameOrAge(@RequestParam("name") String name,@RequestParam("age") int age,Model model) {
		List<PracticeAug> data= practiceAugService.findingByuserbasedOnCustomFields(name,age);
		model.addAttribute("allUsers",data);
		return "showAll";
		
		
		
	}

}
