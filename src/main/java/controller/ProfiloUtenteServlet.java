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

@WebServlet("/ProfiloUtenteServlet")
public class ProfiloUtenteServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Utente utente = (Utente) session.getAttribute("utente");

        if (utente == null) {
            resp.sendRedirect(req.getContextPath() + "/Login");
            return;
        }


        UtenteDAO dao = new UtenteDAO();
        Utente utenteAggiornato = dao.doRetrieveById(utente.getId());

        if (utenteAggiornato != null) {
            session.setAttribute("utente", utenteAggiornato);
            req.setAttribute("utente", utenteAggiornato);
        } else {
            req.setAttribute("errore", "Errore nel recupero dei dati utente.");
        }

        req.getRequestDispatcher("/WEB-INF/results/profilo.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
