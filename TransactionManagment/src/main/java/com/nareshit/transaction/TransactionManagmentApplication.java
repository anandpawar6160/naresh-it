package com.nareshit.transaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.nareshit.transaction.model.Employee;
import com.nareshit.transaction.model.Insurance;
import com.nareshit.transaction.service.OrganizationService;

@SpringBootApplication
public class TransactionManagmentApplication implements CommandLineRunner{
	
	@Autowired
	private OrganizationService orgService;

	public static void main(String[] args) {
		SpringApplication.run(TransactionManagmentApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		Employee emp=new Employee();
		emp.setEmpName("Vijay");
		
		
		Insurance ins=new Insurance();
		ins.setSchemeName("CovidTopUp");
		ins.setConverageAmount(300000);
		
		
		orgService.onBoardEmployee(emp, ins);
		
		
	}

}
