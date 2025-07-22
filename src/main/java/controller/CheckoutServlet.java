package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.*;
import model.dao.CarrelloDAO;
import model.dao.OrdineDAO;
import model.dao.ProdottoDAO;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet {
    @SuppressWarnings("/unchecked")

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Utente utente = (Utente) session.getAttribute("utente");
        if(utente == null){
            resp.sendRedirect(req.getContextPath() + "/Login ");
            return;
        }

        List<ItemCarrello> carrello = (List<ItemCarrello>) session.getAttribute("carrello");
        ProdottoDAO prodottoDAO = new ProdottoDAO();
        boolean disponibilitaOk = true;
        String nomeProdottoNonDisponibile = null;

        for (ItemCarrello item : carrello) {
            int id = item.getProdotto().getId();
            int richiesta = item.getQuantita();

            // recupera dal DB lo stato aggiornato del prodotto
            Prodotto p = prodottoDAO.getProdottoById(id);

            if (p.getQuantitaDisponibile() < richiesta) {
                disponibilitaOk = false;
                nomeProdottoNonDisponibile = p.getNome();
                break;
            }
        }

        if (!disponibilitaOk) {
            req.setAttribute("errore", "Il prodotto \"" + nomeProdottoNonDisponibile + "\" non è disponibile nella quantità richiesta.");
            req.getRequestDispatcher("/WEB-INF/results/carrello.jsp").forward(req, resp);
            return;
        }


        if(carrello == null || carrello.isEmpty()){
            req.setAttribute("errore", "Il carrello è vuoto");
            req.getRequestDispatcher("/WEB-INF/results/carrello.jsp").forward(req, resp);
            return;
        }

        String indirizzoSpedizione = req.getParameter("indirizzo");
        if(indirizzoSpedizione == null || indirizzoSpedizione.trim().isEmpty()){
            req.setAttribute("errore", "Inserisci un indirizzo di spedizione valido.");
            req.getRequestDispatcher("/WEB-INF/results/carrello.jsp").forward(req, resp);
            return;
        }

        String numeroCarta = req.getParameter("carta");

        if (numeroCarta == null || !numeroCarta.matches("^\\d{13,19}$")) {
            req.setAttribute("errore", "Inserisci un numero di carta valido (13-19 cifre).");
            req.getRequestDispatcher("/WEB-INF/results/carrello.jsp").forward(req, resp);
            return;
        }


        //Calcolo del totale da pagare
        BigDecimal totale = BigDecimal.ZERO;
        for(ItemCarrello item : carrello){
            totale = totale.add(item.getSubTotale());
        }

        Ordine ordine = new Ordine();
        ordine.setUtenteId(utente.getId());
        ordine.setIndirizzoSpedizione(indirizzoSpedizione);
        ordine.setTotale(totale);

        List<DettaglioOrdine> dettagli = new ArrayList<>();
        for (ItemCarrello item : carrello) {
            DettaglioOrdine dettaglio = new DettaglioOrdine();
            dettaglio.setProdotto(item.getProdotto());
            dettaglio.setQuantita(item.getQuantita());
            dettaglio.setPrezzoUnitario(item.getProdotto().getPrezzo());
            dettagli.add(dettaglio);
        }
        ordine.setItems(dettagli);

        OrdineDAO ordineDAO = new OrdineDAO();
        CarrelloDAO carrelloDAO = new CarrelloDAO();

        try{
            int idOrdine = ordineDAO.inserisciOrdine(ordine);
            ordineDAO.inserisciDettagliOrdine(idOrdine, carrello);

            //svuoto nel database e...
            carrelloDAO.svuotaCarrelloUtente(utente.getId());

            //svuoto nella sessione
            session.setAttribute("carrello", null);

            req.setAttribute("Ordine confermato", true);
            req.getRequestDispatcher("/WEB-INF/results/confermaOrdine.jsp").forward(req, resp);
        }catch(Exception e){
            e.printStackTrace();
            req.setAttribute("errore", "Errore durante l'elaborazione dell'ordine. Riprova.");
            req.getRequestDispatcher("/WEB-INF/results/carrello.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
