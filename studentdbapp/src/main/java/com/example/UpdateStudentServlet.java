package com.example;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/students/update")
public class UpdateStudentServlet extends HttpServlet {
    private final StudentDAO dao = new StudentDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String idStr = req.getParameter("id");
        String name = req.getParameter("name");
        String ageStr = req.getParameter("age");


        if (idStr == null || idStr.isBlank() ||
            name == null || name.isBlank() ||
            ageStr == null || ageStr.isBlank()) {

            req.getSession().setAttribute("msg", "All fields are required.");
            resp.sendRedirect(req.getContextPath() + "/updateStudent.jsp");
            return;
        }

        try {
            int id = Integer.parseInt(idStr);
            int age = Integer.parseInt(ageStr);

            dao.updateStudent(id, name, age);

            resp.sendRedirect(req.getContextPath() + "/students");
        } catch (NumberFormatException e) {
            req.getSession().setAttribute("msg", "ID and Age must be numbers.");
            resp.sendRedirect(req.getContextPath() + "/updateStudent.jsp");
        }
    }
}