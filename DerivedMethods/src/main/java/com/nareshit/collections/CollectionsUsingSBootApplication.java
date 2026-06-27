package com.nareshit.collections;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.nareshit.collections.model.Person;
import com.nareshit.collections.service.PersonService;

@SpringBootApplication
public class CollectionsUsingSBootApplication implements CommandLineRunner {

	@Autowired
	private PersonService personService;

	public static void main(String[] args) {
		SpringApplication.run(CollectionsUsingSBootApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		// createPersons();
		// getPersonByIds();
		
		//findByLastNameOrFirstName();
		//findByLastNameAndFirstName();
		
		//findByLastNameOrderByCreatedDateDesc();
		//findByAgeLessThanEqual();
		//findByFirstNameLike();
		//findByLastNameAndAgeLessThanEqual();
		findByCreatedDateBetween();
	}

	private void createPersons() {

		/*
		 * List<Person> personList=new ArrayList<Person>();
		 *
		 * personList.add(new Person("Kiran", "kumar", "kiran@gmail.com", 20));
		 *
		 * personList.add(new Person("Kiran1", "kumar", "kiran@gmail.com", 20));
		 *
		 * personList.add(new Person("Kiran2", "kumar", "kiran@gmail.com", 20));
		 * personList.add(new Person("Kiran3", "kumar", "kiran@gmail.com", 20));
		 * personList.add(new Person("Kiran4", "kumar", "kiran@gmail.com", 20));
		 * personList.add(new Person("Kiran5", "kumar", "kiran@gmail.com", 20));
		 * personList.add(new Person("Kiran7", "kumar", "kiran@gmail.com", 20));
		 * personList.add(new Person("Kiran8", "kumar", "kiran@gmail.com", 20));
		 *
		 * personService.saveAllpersons(personList);
		 *
		 * personList=null;
		 */

		// List<Person> personList=new ArrayList<Person>();
		// Person per=new Person();

		List<Person> personList = Arrays.asList(new Person("Kiran", "kumar", "kiran@gmail.com", 20),
				new Person("Ram", "kumar", "ram@gmail.com", 22),
				new Person("RamKiran", "LaxmiKiran", "sita@gmail.com", 30),
				new Person("Lakshamn", "Seth", "seth@gmail.com", 50),
				new Person("Sita", "Kumar", "lakshman@gmail.com", 50),
				new Person("Ganesh", "Kumar", "ganesh@gmail.com", 50),
				new Person("KiranKiran", "kumar", "kiran@yahoo.com", 20),
				new Person("RamRam", "kumar", "ram@yahoo.com", 22),
				new Person("RamKiranRamKiran", "LaxmiKiran", "sita@yahoo.com", 30),
				new Person("RamKiranRamKiran", "Seth", "seth@yahoo.com", 50),
				new Person("SitaSita", "Kumar", "lakshman@yahoo.com", 50),
				new Person("GaneshSita", "Kumar", "ganesh@yahoo.com", 50));

		Iterable<Person> list = personService.saveAllPersons(personList);
		for (Person person : list) {
			System.out.println("Person Object" + person.toString());

		}
	}

	private void getPersonByIds() {
		List<Integer> personList = new ArrayList<Integer>();
		personList.add(1);
		personList.add(2);
		personList.add(12);
		personList.add(5);
		personList.add(6);
		personList.add(20);
		personList.add(40);
		personList.add(11);
		personList.add(15);
		personList.add(3);
		personList.add(4);

		// findPerson ==> select * from tbl_person where person_id in
		// (1,2,12,5,6......);
		Iterable<Person> personsList = personService.getMultiplePersons(personList);
		for (Person person : personsList) {
			System.out.println("Person Object" + person.toString());

		}
	}

	private void findByLastNameOrFirstName() {

		Iterable<Person> personsList = personService.findByLastNameOrFirstName("kumar", "Ram");
		for (Person person : personsList) {
			System.out.println("Person Object" + person.toString());

		}
	}

	private void findByLastNameAndFirstName() {

		Person personObj = personService.findByLastNameAndFirstName("kumar", "Ram");
		System.out.println("Person Object" + personObj.toString());

	}
	
	private void findByLastNameOrderByCreatedDateDesc() {

		Iterable<Person> personsList = personService.findByLastNameOrderByCreatedDateDesc("kumar");
		for (Person person : personsList) {
			System.out.println("Person Object" + person.toString());

		}
	}
	
	private void findByAgeLessThanEqual() {

		//select * from tbl_person where age<=40
		Iterable<Person> personsList = personService.findByAgeLessThanEqual(40);
		for (Person person : personsList) {
			System.out.println("Person Object" + person.toString());

		}
	}
	
	private void findByFirstNameLike() {

		//select * from tbl_person where first_name like '%kiran%';
		Iterable<Person> personsList = personService.findByFirstNameLike("%kiran%");
		for (Person person : personsList) {
			System.out.println("Person Object" + person.toString());

		}
	}
	
	private void findByLastNameAndAgeLessThanEqual() {

		//select * from tbl_person where last_name='kumar' and age<=40;
		Iterable<Person> personsList = personService.findByLastNameAndAgeLessThanEqual("kumar",40);
		for (Person person : personsList) {
			System.out.println("Person Object" + person.toString());

		}
	}
	
	
	private void findByCreatedDateBetween() {

		//select * from tbl_person where last_name='kumar' and age<=40;
		Iterable<Person> personsList = personService.findByCreatedDateBetween(getDatewithTime("2023-07-12 20:23:38"),
																			  getDatewithTime("2023-07-12 20:23:44"));
		for (Person person : personsList) {
			System.out.println("Person Object" + person.toString());

		}
	}
	
	
	
	
	private Date getDatewithTime(String dateString) {
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

		try {
			return format.parse(dateString);
		} catch (ParseException pe) {
			throw new RuntimeException(pe);
		}
	}

	

}
