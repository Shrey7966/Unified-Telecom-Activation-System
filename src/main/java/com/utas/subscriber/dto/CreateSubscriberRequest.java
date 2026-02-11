package com.utas.subscriber.dto;

public class CreateSubscriberRequest {

	private String msisdn;
	private String simNumber;
	private String planId;
	private String firstName;
	private String lastName;
	private boolean kycCompleted;
	private String nationalId;

	public String getMsisdn() {
		return msisdn;
	}

	public void setMsisdn(String msisdn) {
		this.msisdn = msisdn;
	}

	public String getSimNumber() {
		return simNumber;
	}

	public void setSimNumber(String simNumber) {
		this.simNumber = simNumber;
	}

	public String getPlanId() {
		return planId;
	}

	public void setPlanId(String planId) {
		this.planId = planId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public boolean isKycCompleted() {
		return kycCompleted;
	}

	public void setKycCompleted(boolean kycCompleted) {
		this.kycCompleted = kycCompleted;
	}

	public String getNationalId() {
		return nationalId;
	}

	public void setNationalId(String nationalId) {
		this.nationalId = nationalId;
	}
	
	

}
