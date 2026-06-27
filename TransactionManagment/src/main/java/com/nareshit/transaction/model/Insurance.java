package com.nareshit.transaction.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "nareshit_insurance")
public class Insurance {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "ins_id")
	private Integer InsuranceId;

	@Column(name = "ins_name")
	private String schemeName;
	
	@Column(name = "emp_id")
	private Integer empId;
	
	@Column(name = "coverage_amount")
	private Integer converageAmount;

	public Integer getInsuranceId() {
		return InsuranceId;
	}

	public void setInsuranceId(Integer insuranceId) {
		InsuranceId = insuranceId;
	}

	public String getSchemeName() {
		return schemeName;
	}

	public void setSchemeName(String schemeName) {
		this.schemeName = schemeName;
	}

	public Integer getEmpId() {
		return empId;
	}

	public void setEmpId(Integer empId) {
		this.empId = empId;
	}

	public Integer getConverageAmount() {
		return converageAmount;
	}

	public void setConverageAmount(Integer converageAmount) {
		this.converageAmount = converageAmount;
	}

	public Insurance(String schemeName, Integer empId, Integer converageAmount) {
		super();
		this.schemeName = schemeName;
		this.empId = empId;
		this.converageAmount = converageAmount;
	}
	
	
	public Insurance() {}

	@Override
	public String toString() {
		return "Insurance [InsuranceId=" + InsuranceId + ", schemeName=" + schemeName + ", empId=" + empId
				+ ", converageAmount=" + converageAmount + "]";
	}
	
	
}
