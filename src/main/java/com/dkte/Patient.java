package com.dkte;

public class Patient {

	private int patientId;
	private String patientName;
	private int age;
	private String gender;
	private long mobile;
	private String address;
	public Patient() {}
	public Patient(int patientId, String patientName, int age,String gender, long mobile, String address) {
		this.patientId = patientId;
		this.patientName = patientName;
		this.age = age;
		this.gender=gender;
		this.mobile = mobile;
		this.address = address;
	}
	public int getPatientId() {
		return patientId;
	}
	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public long getMobile() {
		return mobile;
	}
	public void setMobile(long mobile) {
		this.mobile = mobile;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "Patient [patientId=" + patientId + ", patientName=" + patientName + ", age=" + age + ", gender="
				+ gender + ", mobile=" + mobile + ", address=" + address + "]";
	}
	
	
	
	
	
	
	
}
