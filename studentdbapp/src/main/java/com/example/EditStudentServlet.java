package com.example;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/students/edit")
public class EditStudentServlet extends HttpServlet {
    private final StudentDAO dao = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String idStr = req.getParameter("id");
        if (idStr == null) {
            resp.sendRedirect(req.getContextPath() + "/students");
            return;
        }
        try {
            int id = Integer.parseInt(idStr);
            List<Student> students = dao.listStudents();
            Student student = students.stream().filter(s -> s.getId() == id).findFirst().orElse(null);
            if (student == null) {
                resp.sendRedirect(req.getContextPath() + "/students");
                return;
            }
            req.setAttribute("student", student);
            req.getRequestDispatcher("/editStudent.jsp").forward(req, resp);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/students");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String idStr = req.getParameter("id");
        String name = req.getParameter("name");
        String ageStr = req.getParameter("age");
        if (idStr == null || name == null || name.isBlank() || ageStr == null || ageStr.isBlank()) {
            req.getSession().setAttribute("msg", "All fields are required.");
            resp.sendRedirect(req.getContextPath() + "/students/edit?id=" + idStr);
            return;
        }
        try {
            int id = Integer.parseInt(idStr);
            int age = Integer.parseInt(ageStr);
            dao.updateStudent(id, name.trim(), age);
            resp.sendRedirect(req.getContextPath() + "/students");
        } catch (NumberFormatException e) {
            req.getSession().setAttribute("msg", "Invalid input.");
            resp.sendRedirect(req.getContextPath() + "/students/edit?id=" + idStr);
        }
    }
}
