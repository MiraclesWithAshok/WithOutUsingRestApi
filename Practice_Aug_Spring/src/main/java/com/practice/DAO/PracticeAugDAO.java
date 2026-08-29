package com.practice.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.practice.entity.PracticeAug;
import com.practice.repository.PracticeAugRepo;

@Repository
public class PracticeAugDAO {
//	@Autowired
//	PracticeAugRepo practiceAugRepo;
//	public void savesTheData(PracticeAug practiceAug) {
//		practiceAugRepo.save(practiceAug);
//	}
//	public List<PracticeAug> fetchsAllUsers() {
//		return practiceAugRepo.findAll();
//	}
//	public PracticeAug findsByuserbasedOnPrimaryKey(int id) {
//		return practiceAugRepo.findById(id).get();
//	}
//	public PracticeAug findsByuserbasedOnCustomfield(String name) {
//		return practiceAugRepo.findByName(name).get();
//	}
//	public List<PracticeAug> findsByuserbasedOnCustomfields(String name,int age) {
//		return practiceAugRepo.getByNameAndName(name,age);
//	}
	
	/////restapi////////////////////
	@Autowired
	PracticeAugRepo practiceAugRepo;
	public PracticeAug savesTheData(PracticeAug practiceAug) {
		return practiceAugRepo.save(practiceAug);
	}
	
	public List<PracticeAug> fetchsAllUsers() {
		return practiceAugRepo.findAll();
	}
	public PracticeAug findsByuserbasedOnPrimaryKey(Integer id) {
		return practiceAugRepo.findById(id).get();
	}
	public PracticeAug findsByuserbasedOnCustomfield(String name) {
		return practiceAugRepo.findByName(name).get();
	}

	public List<PracticeAug> findsByuserbasedOnCustomfields(String name,int age) {
return practiceAugRepo.getByNameAndName(name,age); 
}
	
}
