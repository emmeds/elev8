package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.DettaglioOrdine;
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
            OrdineDAO dao = new OrdineDAO();
            List<DettaglioOrdine> dettagli = dao.getDettagliOrdine(idOrdineInt);

            req.setAttribute("dettagli", dettagli);
            req.setAttribute("idOrdine", idOrdineInt);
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
