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

@WebServlet("/AggiornaQuantitaCarrelloServlet")
public class AggiornaQuantitaCarrelloServlet extends HttpServlet {
    @SuppressWarnings("unchecked")
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int idProdotto = Integer.valueOf(req.getParameter("id"));
        String azione = req.getParameter("azione");

        HttpSession session = req.getSession();
        List<ItemCarrello> carrello = (List<ItemCarrello>) session.getAttribute("carrello");

        if (carrello != null && azione != null) {
            for (int i = 0; i < carrello.size(); i++) {
                ItemCarrello item = carrello.get(i);
                if (item.getProdotto().getId() == idProdotto) {

                    int nuovaQuantita = item.getQuantita();
                    if ("incr".equals(azione)) {
                        nuovaQuantita++;
                    } else if ("decr".equals(azione)) {
                        nuovaQuantita--;
                    }

                    if(nuovaQuantita <= 0){
                        carrello.remove(i);
                    } else {
                        item.setQuantita(nuovaQuantita);
                    }

                    //se l'utente è loggato aggiorno anche nel DB
                    Utente utente = (Utente) session.getAttribute("utente");
                    if (utente != null) {
                        CarrelloDAO carrelloDAO = new CarrelloDAO();
                        CarrelloDBItem dbItem = new CarrelloDBItem(utente.getId(), idProdotto, nuovaQuantita);

                        try{
                            if(nuovaQuantita <= 0){
                                carrelloDAO.rimuoviElemento(dbItem);
                            }
                            else{
                                carrelloDAO.aggiornaQuantita(dbItem);
                            }
                        }catch (Exception e){
                            e.printStackTrace();
                        }
                    }
                    break;
                }
            }
        }

        req.getRequestDispatcher("/WEB-INF/results/carrello.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
