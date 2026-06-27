package com.nareshit.transaction.service;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.nareshit.transaction.model.Employee;
import com.nareshit.transaction.model.Insurance;

@Service
public class OrganizationService {
	
	@Autowired
	private EmployeeService empService;
	
	
	@Autowired
	private InsuranceService insService;
	
	
	@Transactional(propagation = Propagation.REQUIRED)
	//This will create a temporary memory block
	// Default Propagation ==> 	REQUIRED ==> Always Creates a Transactional Block
	// If parent has a transactional block and child has either transaction or no trasaction ==> only parent can control
	public void onBoardEmployee(Employee empObj,Insurance insObj) {
		
		
		
		
		empService.saveEmployee(empObj); //DML1
		
		if(insObj.getSchemeName().length()<=4) {
			throw new RuntimeErrorException(null,"Exception in Insurance");
			
		}
		else
		{
				insObj.setEmpId(empObj.getEmpId());
				insService.registerInsurance(insObj); //DML2
		}
	}

}
