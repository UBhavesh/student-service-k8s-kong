package com.studentservice.student_service.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.studentservice.student_service.entity.Students;
import com.studentservice.student_service.model.PageModel;
import com.studentservice.student_service.model.PaginationRequest;
import com.studentservice.student_service.model.StudentsDtoResponse;
import com.studentservice.student_service.repository.StudentRepository;

@Service
public class StudentService {

//	ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
//	String json = ow.writeValueAsString(student);
//	System.out.println(json);

	@Autowired
	private StudentRepository studentRepository;

	public List<Students> getAllStudents() throws JsonProcessingException {
//		List<Students> s = new ArrayList<Students>();
//		Students s2 = new Students();
//		s2.setAddress("RJ1");
//		s2.setName("ankit1");
//		s.add(s2);
//		s2.setMobile_number(111);
//		ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
//		String json = ow.writeValueAsString(s);
//		
//		System.out.println(json);
		return studentRepository.findAll();
	}

	public Optional<Students> getStudentById(Long id) {
		return studentRepository.findById(id);
	}

	public void deleteResourceById(Long id) {
		studentRepository.deleteById(id);
	}

	public Students addNewStudent(Students student) {
//		{
//			  "student_id" : 0,
//			  "name" : null,
//			  "mobile_number" : 0,
//			  "address" : null
//			}
		Students newStudent = new Students();
		newStudent.setName(student.getName());
		newStudent.setAddress(student.getAddress());
		newStudent.setMobile_number(student.getMobile_number());

		return studentRepository.save(newStudent);

	}

	public Students updateStudentDetails(Students student) {
		return studentRepository.save(student);
	}

	public List<Students> saveMultipleStudents(List<Students> students){ 
//		[ {
//
//			  "name" : "ankit1",
//			  "mobile_number" : 111,
//			  "address" : "RJ1"
//			},
//			{
//
//			  "name" : "ankit2",
//			  "mobile_number" : 112,
//			  "address" : "RJ2"
//			} ]
		return studentRepository.saveAll(students);
	}
	
	public StudentsDtoResponse pagination(PaginationRequest paginationRequest){
		StudentsDtoResponse response = new StudentsDtoResponse();
		
		Sort sort= null;
		if(paginationRequest.getSortDir().equalsIgnoreCase("asc")) {
			sort= Sort.by(paginationRequest.getSortBy()).ascending();
		}
		else {
			sort= Sort.by(paginationRequest.getSortBy()).descending();
		}
		
		
		Pageable p = PageRequest.of(paginationRequest.getPageModel().getPageNo(), paginationRequest.getPageModel().getPageSize(),sort); 
		Page<Students> pageAllStudents= studentRepository.findAll(p);
		
		List<Students> allStudents =pageAllStudents.getContent(); 
		
		response.setAllStudents(allStudents);
		response.setTotalElements(allStudents.size());
	
		System.out.println("list" + allStudents.toString());
		System.out.println("list" + allStudents.size());
		return response;
		
	}
	
	
}
