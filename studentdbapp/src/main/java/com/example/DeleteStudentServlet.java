package com.example;


import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/students/del")
public class DeleteStudentServlet extends HttpServlet {
    private final StudentDAO dao = new StudentDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String idstr = req.getParameter("id");

        if (idstr == null || idstr.isBlank()) {
            req.getSession().setAttribute("msg", "ID is required.");
            resp.sendRedirect(req.getContextPath() + "/delStudent.jsp");
            return;
        }

        try {
            int id = Integer.parseInt(idstr);
            dao.delStudent(id);
            // redirect to list after insert (PRG pattern)
            resp.sendRedirect(req.getContextPath() + "/students");
        } catch (NumberFormatException nfe) {
            req.getSession().setAttribute("msg", "ID must be a number.");
            resp.sendRedirect(req.getContextPath() + "/delStudent.jsp");
        }
    }
}