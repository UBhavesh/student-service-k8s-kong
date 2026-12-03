package com.studentservice.student_service.entity;



import org.hibernate.validator.constraints.Length;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;


@Entity
@Table(name="students")
public class Students {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private long studentId;
	
	@Column
	@NotBlank(message = "Name is mandatory")
	@NotNull(message = "Name should not be null")
	private String name;
	
	 @Column(name = "mobile_number")
	@NotBlank(message = "Mobile Number is mandatory")
	@NotNull(message = "Mobile Number should not be null")
	private String mobileNumber;
	
	@Column
	@NotBlank(message = "address is mandatory")
	@NotNull(message = "Address should not be null")
	private String address;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getStudent_id() {
		return studentId;
	}

	public void setStudent_id(long student_id) {
		this.studentId = student_id;
	}

	public String getMobile_number() {
		return mobileNumber;
	}

	public void setMobile_number(String mobile_number) {
		this.mobileNumber = mobile_number;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	
	
	
}
