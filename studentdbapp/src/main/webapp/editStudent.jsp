<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.example.Student" %>
<%
  Student student = (Student) request.getAttribute("student");
  String msg = (String) session.getAttribute("msg");
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Edit Student</title>
</head>
<body>
  <h2>Edit Student</h2>
  <% if (msg != null) { %>
    <p style="color:red;"><%= msg %></p>
    <% session.removeAttribute("msg"); %>
  <% } %>
  <form method="post" action="<%= request.getContextPath() %>/students/edit">
    <input type="hidden" name="id" value="<%= student.getId() %>" />
    <label>Name: <input type="text" name="name" value="<%= student.getName() %>" required></label><br><br>
    <label>Age: <input type="number" name="age" value="<%= student.getAge() %>" min="1" required></label><br><br>
    <button type="submit">Update</button>
  </form>
  <a href="<%= request.getContextPath() %>/students">Back to List</a>
</body>
</html>
