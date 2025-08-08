<%@ page import="java.util.List" %>
<%@ page import="com.srm.model.Student" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%
    List<Student> students = (List<Student>) request.getAttribute("students");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Students List</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            padding: 20px;
        }
        h2 {
            text-align: center;
            color: #2c3e50;
        }
        table {
            border-collapse: collapse;
            width: 80%;
            margin: 20px auto;
            background: white;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }
        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        th {
            background: #3498db;
            color: white;
        }
        tr:hover {
            background: #f1f1f1;
        }
        .btn {
            text-decoration: none;
            padding: 6px 12px;
            color: white;
            border-radius: 4px;
            font-size: 14px;
        }
        .btn-edit {
            background: #f39c12;
        }
        .btn-delete {
            background: #e74c3c;
        }
        .btn-add {
            display: block;
            width: fit-content;
            margin: 10px auto;
            background: #2ecc71;
            padding: 8px 16px;
        }
    </style>
</head>
<body>
    <h2>Student List</h2>
    <a href="students?action=new" class="btn btn-add">Add New Student</a>
    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Course</th>
            <th>Actions</th>
        </tr>
        <% for (Student s : students) { %>
            <tr>
                <td><%= s.getId() %></td>
                <td><%= s.getName() %></td>
                <td><%= s.getEmail() %></td>
                <td><%= s.getCourse() %></td>
                <td>
                    <a href="students?action=edit&id=<%= s.getId() %>" class="btn btn-edit">Edit</a>
                    <a href="students?action=delete&id=<%= s.getId() %>" 
                       class="btn btn-delete" 
                       onclick="return confirm('Are you sure you want to delete this student?');">Delete</a>
                </td>
            </tr>
        <% } %>
    </table>
</body>
</html>
