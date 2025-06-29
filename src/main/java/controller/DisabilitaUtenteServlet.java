package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.dao.UtenteDAO;

import java.io.IOException;

@WebServlet("/DisabilitaUtente")
public class DisabilitaUtenteServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int idUtente = Integer.parseInt(req.getParameter("idUtente"));

        UtenteDAO dao = new UtenteDAO();
        dao.disabilitaUtente(idUtente);

        resp.sendRedirect(req.getContextPath() + "/AdminUtenti");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req,resp);
    }
}
