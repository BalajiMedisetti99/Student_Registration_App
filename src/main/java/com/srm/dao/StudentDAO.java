package com.srm.dao;

import java.util.List;

import com.srm.model.Student;

public interface StudentDAO {
		
	boolean addNewStudent(Student s);
	
    List<Student> getAllStudents();
    
    boolean updateStudent(Student s);
    
    boolean deleteStudent(int id);
    
    Student getStudentById(int id);


	}

