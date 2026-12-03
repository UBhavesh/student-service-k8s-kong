package com.studentservice.student_service.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.studentservice.student_service.entity.Students;
import com.studentservice.student_service.model.PageModel;
import com.studentservice.student_service.model.PaginationRequest;
import com.studentservice.student_service.model.StudentsDtoResponse;
import com.studentservice.student_service.repository.StudentRepository;
import com.studentservice.student_service.service.StudentService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/studentService")
@Validated 
@Tag(name = "Student Service Controller", description = "Manage All Students Records for School")
public class StudentServiceController {

	@Autowired
	private StudentService studentService;
	
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public Map<String, String> handleValidationExceptions(
	  MethodArgumentNotValidException ex) {
	    Map<String, String> errors = new HashMap<>();
	    ex.getBindingResult().getAllErrors().forEach((error) -> {
	        String fieldName = ((FieldError) error).getField();
	        String errorMessage = error.getDefaultMessage();
	        errors.put(fieldName, errorMessage);
	    });
	    return errors;
	}
	
	
	

	@GetMapping("/getAllStudents")
	public List<Students> getAllStudents() throws JsonProcessingException {
		return studentService.getAllStudents();
	}

	@GetMapping("/getStudentById/{id}")
	public ResponseEntity<Students> getStudentById(@PathVariable("id") Long id) {

//		return studentService.getStudentById(id).orElseThrow(() -> new R(id));
		// Retrieve the resource from the database
		Optional<Students> resourceOptional = studentService.getStudentById(id);

		// If the resource is not found, return a 404 (not found) status code
		if (!resourceOptional.isPresent()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}

		// Return the resource with a 200 (OK) status code
		return ResponseEntity.status(HttpStatus.OK).body(resourceOptional.get());

	}

	@DeleteMapping("deleteResourceById/{id}")
	public ResponseEntity<String> deleteResourceById(@PathVariable("id") Long id) {

		Optional<Students> resourceOptional = studentService.getStudentById(id);

		// If the resource is not found, return a 404 (not found) status code
		if (!resourceOptional.isPresent()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}

		// Return the resource with a 200 (OK) status code
		studentService.deleteResourceById(id);
		return ResponseEntity.status(HttpStatus.OK).body("Record Deleted Successfully.");

	}

	@PostMapping("/addNewStudent")
	public ResponseEntity<Students> addNewStudent(@Valid @RequestBody Students student) throws JsonProcessingException {

		Students savedStudent = studentService.addNewStudent(student);

		if (Objects.nonNull(savedStudent)) {
			return ResponseEntity.status(HttpStatus.OK).body(savedStudent);
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();

	}

	@PutMapping("/updateStudentDetails")
	public ResponseEntity<Students> updateStudentDetails( @Valid @RequestBody Students student) {

		// Check request params

//		if id not found
		Optional<Students> existingStudentDetails = studentService.getStudentById(student.getStudent_id());
		
		if (!existingStudentDetails.isPresent()) {
			ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}

		Students studentDetails = existingStudentDetails.get();
		studentDetails.setName(student.getName());
		studentDetails.setMobile_number(student.getMobile_number());
		studentDetails.setAddress(student.getAddress());

		Students updatedDetails = studentService.updateStudentDetails(studentDetails);

		return ResponseEntity.status(HttpStatus.OK).body(updatedDetails);

	}
	
//	public List<Students> saveMultipleStudents(List<Students> students){ 
//		return studentService.saveMultipleStudents(students);
//	}
	@PostMapping("/saveMultipleStudents")
	public ResponseEntity<String> saveMultipleStudents(@RequestBody  List<Students> students){ 
		 List<String> errorMessages = new ArrayList<>();

	        // Loop through the list of students and validate each one
	        for (int i = 0; i < students.size(); i++) {
	            Students student = students.get(i);
	            // Validate each field of the student object
	            if (student.getName() == null || student.getName().isEmpty()) {
	                errorMessages.add("students[" + i + "].name: Name is mandatory");
	            }

	            if (student.getMobile_number() == null || student.getMobile_number().isEmpty()) {
	                errorMessages.add("students[" + i + "].mobile_number: Mobile Number is mandatory");
	            } else if (!student.getMobile_number().matches("^\\d{10}$")) {
	                errorMessages.add("students[" + i + "].mobile_number: Mobile Number must be a 10-digit number");
	            }

	            if (student.getAddress() == null || student.getAddress().isEmpty()) {
	                errorMessages.add("students[" + i + "].address: Address is mandatory");
	            }
	        }

	        // If there are validation errors, return them as a response
	        if (!errorMessages.isEmpty()) {
	            return new ResponseEntity<>(String.join(", ", errorMessages), HttpStatus.BAD_REQUEST);
	        }
	        
	        studentService.saveMultipleStudents(students);
		return   new ResponseEntity<>("Students added successfully!", HttpStatus.OK);
	}
	
	
	//Pagination Implementation
	@PostMapping("/studentService/pagination")
	public StudentsDtoResponse pagination(@RequestBody PaginationRequest paginationRequest) {
		StudentsDtoResponse response =  studentService.pagination(paginationRequest);
		return response;
		
	}
	
	
}
