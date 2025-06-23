package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.CarrelloDBItem;
import model.bean.ItemCarrello;
import model.bean.Utente;
import model.dao.CarrelloDAO;

import java.io.IOException;
import java.util.List;

@WebServlet("/RimuoviDalCarrelloServlet")
public class RimuoviDalCarrelloServlet extends HttpServlet {
    @SuppressWarnings("unchecked")
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int idProdotto = Integer.parseInt(req.getParameter("id"));
        HttpSession session = req.getSession();
        List<ItemCarrello> carrello = (List<ItemCarrello>) session.getAttribute("carrello");

        if(carrello != null) {
            carrello.removeIf(item -> item.getProdotto().getId() == idProdotto);
        }

        Utente utente = (Utente) session.getAttribute("utente");
        if(utente != null) {
            CarrelloDAO dao = new CarrelloDAO();
            CarrelloDBItem item = new CarrelloDBItem();
            item.setUtenteId(utente.getId());
            item.setProdottoId(idProdotto);

            try{
                dao.rimuoviElemento(item);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        req.getRequestDispatcher("/WEB-INF/results/carrello.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
