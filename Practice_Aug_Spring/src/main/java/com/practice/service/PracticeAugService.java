package com.practice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.DAO.PracticeAugDAO;
import com.practice.entity.PracticeAug;

@Service
public class PracticeAugService {

	@Autowired
	PracticeAugDAO practiceAugDAO;
//	public void savingTheData(PracticeAug practiceAug) {
//		practiceAugDAO.savesTheData(practiceAug);
//	}
//		public List<PracticeAug> fetchingAllUsers(){
//			return practiceAugDAO.fetchsAllUsers();
//			
//		}
//		public PracticeAug findingByuserbasedOnPrimaryKey(int num) {
//			return practiceAugDAO.findsByuserbasedOnPrimaryKey(num);
//		}
//		public PracticeAug findingByuserbasedOnCustomField(String name) {
//			return practiceAugDAO.findsByuserbasedOnCustomfield(name);
//		}
//		public List<PracticeAug> findingByuserbasedOnCustomFields(String name,int age) {
//			return practiceAugDAO.findsByuserbasedOnCustomfields(name,age);
//		}
	
	////restapi//////////////////////////
	public PracticeAug savingTheData(PracticeAug practiceAug) {
		return practiceAugDAO.savesTheData(practiceAug);
			}
	
	public List<PracticeAug> fetchingAllUsers(){
		return practiceAugDAO.fetchsAllUsers();
		
	}
	public PracticeAug findingByuserbasedOnPrimaryKey(Integer num) {
		return practiceAugDAO.findsByuserbasedOnPrimaryKey(num);
	}
	public PracticeAug findingByuserbasedOnCustomField(String name) {
		return practiceAugDAO.findsByuserbasedOnCustomfield(name);
	}
	public List<PracticeAug> findingByuserbasedOnCustomFields(String name,int age) {
		return practiceAugDAO.findsByuserbasedOnCustomfields(name,age);
		}
	
	public PracticeAug updateUser(int id,PracticeAug practiceAug) {
		 PracticeAug old=practiceAugDAO.findsByuserbasedOnPrimaryKey(id);
		 old.setName(practiceAug.getName());
		 old.setAge(practiceAug.getAge());
		 old.setPracticeEmail(practiceAug.getPracticeEmail());
		 old.setPassword(practiceAug.getPassword());
		 return practiceAugDAO.savesTheData(old);
		
	}
	
		
		
}
