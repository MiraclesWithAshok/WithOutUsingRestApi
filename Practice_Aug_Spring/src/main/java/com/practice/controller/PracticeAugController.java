package com.practice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.practice.entity.PracticeAug;
import com.practice.service.PracticeAugService;

@RestController
public class PracticeAugController {
	@Autowired
PracticeAugService practiceAugService;
//	@RequestMapping("register")
////	@ResponseBody
//	  public String registraction() {
//		return "register";
//		  
//	  }
//	
//	@RequestMapping("/save")
//	//@ResponseBody
//	public String saveTheData(@RequestParam("name") String name
//			,@RequestParam("age") int age,
//			@RequestParam("practiceEmail") String practiceEmail,
//			@RequestParam("password") String password,
//			Model model)
//	
//	{
//		PracticeAug practiceAug=new PracticeAug();
////		practiceAug.setName(name);
////		//System.out.println(practiceAug.);
////		String name1=practiceAug.getName();
////		System.out.println(name1);
//		practiceAug.setName(name);
//		practiceAug.setAge(age);
//		practiceAug.setPracticeEmail(practiceEmail);
//		practiceAug.setPassword(password);
//		practiceAugService.savingTheData(practiceAug);
//		model.addAttribute("user",practiceAug);
//		return"save";
//		
//		//return "success saving in database";
//		
//	}
//	
//	@RequestMapping("showAllUsers")
//	public String fetchAllData(Model model) {
//		List<PracticeAug>AllData=practiceAugService.fetchingAllUsers();
//		model.addAttribute("allUsers",AllData);
//		return "showAll";
//		
//	}
//	@RequestMapping("/searchById")
//	public String searchById() {
//		return "searchById";
//		
//	}
//	@RequestMapping("/fetchById")
//	public String findByuserbasedOnPrimaryKey(@RequestParam("id") int id,Model model) {
//		PracticeAug data= practiceAugService.findingByuserbasedOnPrimaryKey(id);
//		model.addAttribute("user",data);
//		return "save";
//		
//		
//		
//	}
//	@RequestMapping("/searchByName")
//	public String searchByName() {
//		return "searchByName";
//		
//	}
//	@RequestMapping("/fetchByName")
//	public String findByuserbasedOnName(@RequestParam("name") String name,Model model) {
//		PracticeAug data= practiceAugService.findingByuserbasedOnCustomField(name);
//		model.addAttribute("user",data);
//		return "save";
//		
//		
//		
//	}
//	@RequestMapping("/searchByNameAndAge")
//	public String searchByNameAndAge() {
//		return "searchByNameAndAge";
//		
//	}
////	@RequestMapping("/fetchByNameAndAge")
////	public String findByuserbasedOnNameAndAge(@RequestParam("name") String name,@RequestParam("age") int age,Model model) {
////		PracticeAug data= practiceAugService.findingByuserbasedOnCustomFields(name,age);
////		model.addAttribute("user",data);
////		return "save";
////		
////		
////		
////	}
//	@RequestMapping("/fetchByNameAndAge")
//	public String findByuserbasedOnNameOrAge(@RequestParam("name") String name,@RequestParam("age") int age,Model model) {
//		List<PracticeAug> data= practiceAugService.findingByuserbasedOnCustomFields(name,age);
//		model.addAttribute("allUsers",data);
//		return "showAll";
//		
//		
//		
//	}
	
	
	
	//////////////////////////now using RestAPI////////////////////////////////
	
	
//	@PostMapping("/user")
//	public PracticeAug saveUser(@RequestBody PracticeAug practiceAug) {
//		return practiceAugService.savingTheData(practiceAug);
//	}
	@GetMapping("/users")
	public List<PracticeAug> getAllUsers() {

	    return practiceAugService.fetchingAllUsers();
	}
	
//	@GetMapping("/users/{id}")
//	public PracticeAug getUserById(@PathVariable Integer id) {
//
//	    return practiceAugService.findingByuserbasedOnPrimaryKey(id);
//	}
	@GetMapping("/users/name/{name}")
	public PracticeAug getUserByName(@PathVariable String name) {

	    return practiceAugService.findingByuserbasedOnCustomField(name);
	}
	@GetMapping("/users/search")
	public List<PracticeAug> searchUser(
	        @RequestParam String name,
	        @RequestParam int age) {

	    return practiceAugService.findingByuserbasedOnCustomFields(name, age);
	}
	
	@PutMapping("/users/update/{id}")
	public PracticeAug updateUsingId(@PathVariable int id,@RequestBody PracticeAug practiceAug) {
		return practiceAugService.updateUser(id,practiceAug);
		
	}
	//with responseEntity tho ...////
	@PostMapping("/user")
	public ResponseEntity< PracticeAug> saveUser(@RequestBody PracticeAug practiceAug) {
		PracticeAug data=practiceAugService.savingTheData(practiceAug);
		return ResponseEntity.status(201).body(data);
	}
	@GetMapping("/users/{id}")
	public ResponseEntity<?> getUserById(@PathVariable Integer id) {
try {
	PracticeAug user=practiceAugService.findingByuserbasedOnPrimaryKey(id);
	return ResponseEntity.ok(user);
}catch(Exception e) {
	return ResponseEntity.status(404).body("user not found with id:"+id);
	
}
	   
	}

}
