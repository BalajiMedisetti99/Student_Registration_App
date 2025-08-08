package com.srm.controller;


import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.srm.dao.StudentDAO;
import com.srm.dao.StudentInterfImpl;
import com.srm.model.Student;

@WebServlet("/students")
public class StudentController extends HttpServlet {

	private static final long serialVersionUID = 1L;
	
	private final StudentDAO studentDAO = new StudentInterfImpl();
	


	    @Override
	    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	        String action = req.getParameter("action");

	        try {
	            if (action == null || action.equals("list")) {
	                listStudents(req, resp);
	            } else if (action.equals("new")) {
	                req.getRequestDispatcher("addStudent.jsp").forward(req, resp);
	            } else if (action.equals("edit")) {
	                showEditForm(req, resp);
	            } else if (action.equals("delete")) {
	                deleteStudent(req, resp);
	            } else {
	                listStudents(req, resp);
	            }
	        } catch (Exception e) {
	            throw new ServletException(e);
	        }
	    }

	    @Override
	    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	        String action = req.getParameter("action");

	        try {
	            if (action == null) {
	                listStudents(req, resp);
	                return;
	            }

	            switch (action) {
	                case "insert":
	                    insertStudent(req, resp);
	                    break;
	                case "update":
	                    updateStudent(req, resp);
	                    break;
	                default:
	                    listStudents(req, resp);
	                    break;
	            }
	        } catch (Exception e) {
	            throw new ServletException(e);
	        }
	    }

	    private void listStudents(HttpServletRequest req, HttpServletResponse resp) throws Exception {
	        List<Student> students = studentDAO.getAllStudents();
	        req.setAttribute("students", students);
	        req.getRequestDispatcher("listStudents.jsp").forward(req, resp);
	    }

	    private void showEditForm(HttpServletRequest req, HttpServletResponse resp) throws Exception {
	        int id = Integer.parseInt(req.getParameter("id"));
	        Student existing = studentDAO.getStudentById(id);
	        req.setAttribute("student", existing);
	        req.getRequestDispatcher("editStudent.jsp").forward(req, resp);
	    }



	    private void insertStudent(HttpServletRequest req, HttpServletResponse resp) throws Exception {

	        String name = req.getParameter("name");
	        String email = req.getParameter("email");
	        String course = req.getParameter("course");

	        String validationError = validate(name, email, course);
	        if (validationError != null) {
	            req.setAttribute("error", validationError);
	            req.setAttribute("name", name);
	            req.setAttribute("email", email);
	            req.setAttribute("course", course);
	            req.getRequestDispatcher("addStudent.jsp").forward(req, resp);
	            return;
	        }

	        Student s = new Student(name, email, course);
	        studentDAO.addNewStudent(s);

	        System.out.println(">>> Student added successfully with ID: " + s.getId());
	        resp.sendRedirect("students?action=list");
	    }


	    private void updateStudent(HttpServletRequest req, HttpServletResponse resp) throws Exception {
	        int id = Integer.parseInt(req.getParameter("id"));
	        
	        String name = req.getParameter("name");
	        String email = req.getParameter("email");
	        String course = req.getParameter("course");

	        String validationError = validate(name, email, course);
	        if (validationError != null) {
	            Student st = new Student(name, email, course);
	            req.setAttribute("error", validationError);
	            req.setAttribute("student", st);
	            req.getRequestDispatcher("editStudent.jsp").forward(req, resp);
	            return;
	        }

	        Student s = new Student(name, email, course);
	        studentDAO.updateStudent(s);
	        resp.sendRedirect("students?action=list");
	    }

	    private void deleteStudent(HttpServletRequest req, HttpServletResponse resp) throws Exception {
	        int id = Integer.parseInt(req.getParameter("id"));
	        studentDAO.deleteStudent(id);
	        resp.sendRedirect("students?action=list");
	    }


	    private Student getStudentById(int id) {
	        return studentDAO.getAllStudents().stream()
	                .filter(s -> s.getId() == id)
	                .findFirst()
	                .orElse(null);
	    }

	    private String validate(String name, String email, String course) {
	        if (name == null || name.trim().isEmpty()) return "Name is required.";
	        if (name.length() < 2 || name.length() > 100) return "Name must be 2-100 characters.";

	        if (email == null || email.trim().isEmpty()) return "Email is required.";
	        if (email.length() < 5 || email.length() > 100) return "Email length must be 5-100 characters.";

	        if (course == null || course.trim().isEmpty()) return "Course is required.";
	        if (course.length() > 100) return "Course name is too long.";

	        return null;
	    }


}
