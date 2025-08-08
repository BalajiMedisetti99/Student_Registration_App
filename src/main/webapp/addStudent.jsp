<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Student</title>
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
            background: #2ecc71;
            color: white;
            padding: 10px;
            width: 100%;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        .btn-submit:hover {
            background: #27ae60;
        }
        .error {
            color: red;
            margin-top: 10px;
            padding: 10px;
            background: #ffe6e6;
            border-radius: 4px;
        }
    </style>
</head>
<body>
    <div class="form-container">
        <h2>Add Student</h2>

        <% 
            String error = (String) request.getAttribute("error");
            if (error != null) { 
        %>
            <div class="error"><%= error %></div>
        <% } %>

        <!-- IMPORTANT: matches controller mapping /students?action=insert -->
        <form action="<%= request.getContextPath() %>/students?action=insert" method="post">
            <label for="name">Name:</label>
            <input type="text" id="name" name="name"
                   value="<%= request.getAttribute("name") != null ? request.getAttribute("name") : "" %>" required>

            <label for="email">Email:</label>
            <input type="email" id="email" name="email"
                   value="<%= request.getAttribute("email") != null ? request.getAttribute("email") : "" %>" required>

            <label for="course">Course:</label>
            <input type="text" id="course" name="course"
                   value="<%= request.getAttribute("course") != null ? request.getAttribute("course") : "" %>" required>

            <button type="submit" class="btn-submit">Save</button>
        </form>
    </div>
</body>
</html>
