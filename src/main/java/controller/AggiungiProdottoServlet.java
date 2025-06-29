package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Prodotto;
import model.dao.ProdottoDAO;

import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/AggiungiProdotto")
public class AggiungiProdottoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Prodotto prodotto = new Prodotto();
        prodotto.setNome(req.getParameter("nome"));
        prodotto.setDescrizione(req.getParameter("descrizione"));
        prodotto.setPrezzo(new BigDecimal(req.getParameter("prezzo")));
        prodotto.setImmagine_url(req.getParameter("immagine_url"));
        prodotto.setCategoriaId(Integer.parseInt(req.getParameter("categoriaId")));
        prodotto.setSesso(req.getParameter("sesso"));
        prodotto.setQuantitaDisponibile(Integer.parseInt(req.getParameter("quantita")));

        boolean ok = new ProdottoDAO().inserisciProdotto(prodotto);
        if (ok) {
            resp.sendRedirect(req.getContextPath()+"/AdminProdotti");
        }
        else{
            req.setAttribute("errore", "Errore durante l'inserimento del prodotto.");
            req.getRequestDispatcher("/WEB-INF/admin/aggiungiProdotto.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
