package com.srm.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.srm.model.Student;
import com.srm.utils.DBConnection;

public class StudentInterfImpl implements StudentDAO {
	
	static final String insert  = "INSERT INTO students(name, email, course) VALUES (?, ?, ?)";
	static final String selectAll = "SELECT * FROM students";
	static final String update = "UPDATE students SET name = ?, email = ?, course = ? WHERE id = ?";
	static final String delete = "DELETE FROM students WHERE id = ?";

	@Override
	public boolean addNewStudent(Student s) {
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(insert, PreparedStatement.RETURN_GENERATED_KEYS)) {

	        ps.setString(1, s.getName());
	        ps.setString(2, s.getEmail());
	        ps.setString(3, s.getCourse());

	        int rows = ps.executeUpdate();
	        if (rows > 0) {
	            try (ResultSet rs = ps.getGeneratedKeys()) {
	                if (rs.next()) {
	                    s.setId(rs.getInt(1));
	                }
	            }
	        }
	        return rows > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}

	@Override
	public List<Student> getAllStudents() {
	    List<Student> list = new ArrayList<>();
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(selectAll);
	         ResultSet rs = ps.executeQuery()) {

	        while (rs.next()) {
	            Student s = new Student();
	            s.setId(rs.getInt("id"));
	            s.setName(rs.getString("name"));
	            s.setEmail(rs.getString("email"));
	            s.setCourse(rs.getString("course"));

	            list.add(s);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}

	@Override
	public boolean updateStudent(Student s) {
		try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(update)) {

	            ps.setString(1, s.getName());
	            ps.setString(2, s.getEmail());
	            ps.setString(3, s.getCourse());
	            ps.setInt(4, s.getId());

	            return ps.executeUpdate() > 0;

	        } catch (Exception e) {
	            e.printStackTrace();
	            return false;
	        }
	}
	
	@Override
	public Student getStudentById(int id) {
	    String sql = "SELECT * FROM students WHERE id = ?";
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, id);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                return new Student(
	                    rs.getString("name"),
	                    rs.getString("email"),
	                    rs.getString("course")
	                );
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}



	@Override
	public boolean deleteStudent(int id) {
		try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(delete)) {

	            ps.setInt(1, id);
	            return ps.executeUpdate() > 0;

	        } catch (Exception e) {
	            e.printStackTrace();
	            return false;
	        }
	}	

}
