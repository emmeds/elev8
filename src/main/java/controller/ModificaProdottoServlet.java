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

@WebServlet("/AdminModificaProdotto")
public class ModificaProdottoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        ProdottoDAO dao = new ProdottoDAO();
        Prodotto prodotto = dao.getProdottoById(id);

        req.setAttribute("prodotto", prodotto);
        req.getRequestDispatcher("WEB-INF/admin/modificaProdotti.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Prodotto p = new Prodotto();
        p.setId(Integer.parseInt(req.getParameter("id")));
        p.setDescrizione(req.getParameter("descrizione"));
        p.setNome(req.getParameter("nome"));
        p.setPrezzo(new BigDecimal(req.getParameter("prezzo")));
        p.setQuantitaDisponibile(Integer.parseInt(req.getParameter("quantita")));
        p.setImmagine_url(req.getParameter("immagine_url"));
        p.setCategoriaId(Integer.parseInt(req.getParameter("categoriaId")));

        boolean ok = new ProdottoDAO().updateProdotto(p);
        if(ok){
            resp.sendRedirect(req.getContextPath()+"/AdminProdotti");
        }
        else{
            req.setAttribute("errore", "Modifica non riuscita");
            req.setAttribute("prodotto", p);
            req.getRequestDispatcher("/WEB-INF/admin/modificaProdotti.jsp").forward(req, resp);
        }

    }
}
