package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Ordine;
import model.dao.OrdineDAO;

import java.io.IOException;

@WebServlet("/ModificaStatoOrdine")
public class ModificaStatoOrdineServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int idOrdine = Integer.parseInt(req.getParameter("idOrdine"));
            String nuovoStato = req.getParameter("stato");

            OrdineDAO ordineDAO = new OrdineDAO();

            Ordine ordine = ordineDAO.getOrdineById(idOrdine);
            if(ordine == null){
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Ordine non trovato.");
                return;
            }

            if("Annullato".equalsIgnoreCase(ordine.getStato())){
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Stato non modificabile.");
                return;
            }

            ordineDAO.aggiornaStatoOrdine(idOrdine, nuovoStato);
            resp.sendRedirect(req.getContextPath() + "/AdminOrdini");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Errore durante l'aggiornamento dello stato dell'ordine.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
