package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.Ordine;
import model.bean.Utente;
import model.dao.OrdineDAO;

import java.io.IOException;
import java.util.List;

@WebServlet("/OrdiniUtente")
public class OrdiniUtenteServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Utente utente = (Utente) session.getAttribute("utente");

        if (utente == null) {
            resp.sendRedirect(req.getContextPath() + "/Login");
            return;
        }

        OrdineDAO dao = new OrdineDAO();
        List<Ordine> ordini = dao.getOrdiniByUtenteId(utente.getId());

        req.setAttribute("ordini", ordini);
        req.getRequestDispatcher("/WEB-INF/results/ordiniUtente.jsp").forward(req, resp);
    }
}
