package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Categoria;
import model.bean.Prodotto;
import model.dao.CategoriaDAO;
import model.dao.ProdottoDAO;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/Shop")
public class ShowShopServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ProdottoDAO dao = new ProdottoDAO();
        CategoriaDAO categoria = new CategoriaDAO();

        String catParam = req.getParameter("categoria");
        List<Prodotto> prodotti;

        if (catParam != null) {
            try{
                int idCategoria = Integer.parseInt(catParam);
                prodotti = dao.GetProdottiByCategoria(idCategoria);
            }
            catch (NumberFormatException e) {
                prodotti = dao.GetAllProdotto();
            }
        }
        else {
            prodotti = dao.GetAllProdotto();
        }
        List<Categoria> categorie = categoria.getAllCategorie();
        req.setAttribute("prodotti", prodotti);
        req.setAttribute("categorie", categorie);
        req.getRequestDispatcher("/WEB-INF/results/shop.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
