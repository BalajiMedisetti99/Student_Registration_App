<%@ page import="com.srm.model.Student" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%
    Student student = (Student) request.getAttribute("student");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Student</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            padding: 20px;
        }
        .form-container {
            max-width: 500px;
            margin: 50px auto;
            background: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }
        h2 {
            text-align: center;
            color: #2c3e50;
        }
        label {
            font-weight: bold;
            display: block;
            margin-top: 15px;
        }
        input[type="text"], input[type="email"] {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            border-radius: 4px;
            border: 1px solid #ccc;
        }
        .btn-submit {
            margin-top: 20px;
            background: #f39c12;
            color: white;
            padding: 10px;
            width: 100%;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        .btn-submit:hover {
            background: #d68910;
        }
        .error {
            color: red;
            margin-top: 5px;
        }
    </style>
</head>
<body>
    <div class="form-container">
        <h2>Edit Student</h2>
        <form action="students?action=update" method="post">
            <input type="hidden" name="id" value="<%= student.getId() %>">
            
            <label>Name:</label>
            <input type="text" name="name" value="<%= student.getName() %>">
            
            <label>Email:</label>
            <input type="email" name="email" value="<%= student.getEmail() %>">
            
            <label>Course:</label>
            <input type="text" name="course" value="<%= student.getCourse() %>">

            <c:if test="${not empty error}">
                <div class="error">${error}</div>
            </c:if>

            <button type="submit" class="btn-submit">Update</button>
        </form>
    </div>
</body>
</html>
