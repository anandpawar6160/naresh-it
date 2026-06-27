package com.nareshit.collections.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.nareshit.collections.model.Person;

@Repository
public interface PersonDao extends CrudRepository<Person, Integer> {
	
	/*
	 * 
	 * saveAll,findAllById ==> Automatically CRUD Repository takes care
	 */

}
