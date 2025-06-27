package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.Utente;
import model.dao.UtenteDAO;

import java.io.IOException;

@WebServlet("/EliminaProfilo")
public class EliminaProfiloServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Utente utente = (Utente) session.getAttribute("utente");

        if (utente != null) {
            int idUtente = utente.getId();

            UtenteDAO utenteDAO = new UtenteDAO();
            boolean eliminato = utenteDAO.doDelete(idUtente);

            if (eliminato) {
                session.invalidate();
                req.getRequestDispatcher("WEB-INF/results/login.jsp").forward(req, resp);
            }
            else{
                resp.sendRedirect("profilo.jsp?erroreEliminazione=true");
            }

        }
        else{
            req.getRequestDispatcher("WEB-INF/results/login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
