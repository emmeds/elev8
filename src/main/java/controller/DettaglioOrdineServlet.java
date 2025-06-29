package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.DettaglioOrdine;
import model.bean.Ordine;
import model.bean.Utente;
import model.dao.OrdineDAO;

import java.io.IOException;
import java.util.List;

@WebServlet("/DettaglioOrdine")
public class DettaglioOrdineServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idOrdine = req.getParameter("idOrdine");

        try{
            int idOrdineInt = Integer.parseInt(idOrdine);
            HttpSession session = req.getSession();
            Utente utente = (Utente) session.getAttribute("utente");

            if (utente == null) {
                resp.sendRedirect(req.getContextPath() + "/Login");
                return;
            }

            OrdineDAO dao = new OrdineDAO();
            Ordine ordine = dao.getOrdineById(idOrdineInt);

            if (ordine == null || (!utente.isAdmin() && ordine.getUtenteId() != utente.getId())) {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Accesso negato all'ordine.");
                return;
            }

            List<DettaglioOrdine> dettagli = dao.getDettagliOrdine(idOrdineInt);

            req.setAttribute("dettagli", dettagli);
            req.setAttribute("idOrdine", idOrdineInt);
            req.setAttribute("utente", utente);
            req.getRequestDispatcher("/WEB-INF/results/dettaglioOrdine.jsp").forward(req, resp);
        }catch(Exception e){
            e.printStackTrace();
            req.setAttribute("errore", "Errore nel recupero dei dettagli dell'ordine.");
            req.getRequestDispatcher("/WEB-INF/results/ordiniUtente.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
