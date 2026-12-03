package com.studentservice.student_service.model;

import java.util.List;

import com.studentservice.student_service.entity.Students;

public class StudentsDtoResponse {
	
	private List<Students> allStudents;
	private long totalElements;
	public List<Students> getAllStudents() {
		return allStudents;
	}
	public void setAllStudents(List<Students> allStudents) {
		this.allStudents = allStudents;
	}
	public long getTotalElements() {
		return totalElements;
	}
	public void setTotalElements(long totalElements) {
		this.totalElements = totalElements;
	}
	
	
	
	

}
