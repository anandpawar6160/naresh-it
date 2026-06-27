package com.nareshit.collections.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nareshit.collections.dao.PersonDao;
import com.nareshit.collections.model.Person;

@Service
public class PersonService {
	
	@Autowired
	private PersonDao personDao;
	
	
	public Iterable<Person> saveAllPersons(Iterable<Person> personsList){
		return personDao.saveAll(personsList);
	}

	
	public Iterable<Person> getMultiplePersons(Iterable<Integer> personIds)
	{
		return personDao.findAllById(personIds);
	}
}
