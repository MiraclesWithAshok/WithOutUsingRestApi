package com.practice.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.practice.entity.PracticeAug;

public interface PracticeAugRepo extends JpaRepository<PracticeAug,Integer>{
//	Optional<PracticeAug> findByName(String name);
//	
//	//@Query("select a from PracticeAug a where a.name=:name And a.age=:age")
//	//Optional<PracticeAug> getByNameAndName(@Param("name")String name,@Param("age") int age);
//	@Query("select a from PracticeAug a where a.name=:name Or a.age=:age")
//	List<PracticeAug> getByNameAndName(@Param("name")String name,@Param("age") int age);//more than one record we got 
	
	///restapi////////////////
	
	Optional<PracticeAug> findByName(String name);
	@Query("SELECT a FROM PracticeAug a WHERE a.name = :name AND a.age = :age")
	List<PracticeAug> getByNameAndName(
	        @Param("name") String name,
	        @Param("age") int age);
}
