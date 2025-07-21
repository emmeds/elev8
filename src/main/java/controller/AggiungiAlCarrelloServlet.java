package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.CarrelloDBItem;
import model.bean.ItemCarrello;
import model.bean.Prodotto;
import model.bean.Utente;
import model.dao.CarrelloDAO;
import model.dao.ProdottoDAO;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/AggiungiAlCarrelloServlet")
public class AggiungiAlCarrelloServlet extends HttpServlet {
    @SuppressWarnings("unchecked")
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        int idProdotto;

        try{
            idProdotto = Integer.parseInt(req.getParameter("id"));
        } catch (NumberFormatException e){
            resp.sendRedirect(req.getContextPath() + "/Shop");
            return;
        }

        ProdottoDAO dao = new ProdottoDAO();
        Prodotto p = dao.getProdottoById(idProdotto);

        if (p == null) {
            resp.sendRedirect(req.getContextPath() + "/Shop");
            return;
        }

        //Recupero o inizializzo la lista in sessione
        List<ItemCarrello> carrello = (List<ItemCarrello>) session.getAttribute("carrello");
        if (carrello == null) {
            carrello = new ArrayList<>();
            session.setAttribute("carrello", carrello);
        }

        boolean trovato = false;
        for (ItemCarrello item : carrello) {
            if(item.getProdotto().getId() == idProdotto) {
                item.setQuantita(item.getQuantita() + 1);
                trovato = true;
                break;
            }
        }

        if(!trovato){
            carrello.add(new ItemCarrello(p, 1));
        }

        //se l'utente è loggato aggiorno anche nel database
        Utente utente = (Utente) session.getAttribute("utente");
        if(utente != null){
            CarrelloDAO carrelloDAO = new CarrelloDAO();
            CarrelloDBItem dbItem = new CarrelloDBItem();
            dbItem.setUtenteId(utente.getId());
            dbItem.setProdottoId(idProdotto);
            dbItem.setQuantita(1);

            try{
                carrelloDAO.AggiungiOIncrementa(dbItem);
            } catch (Exception e){
                e.printStackTrace();
            }

        }

        session.setAttribute("successMessage", "Prodotto aggiunto al carrello!");
        resp.sendRedirect(req.getContextPath() + "/Shop");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
