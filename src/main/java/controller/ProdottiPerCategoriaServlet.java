package controller;

import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Prodotto;
import model.dao.ProdottoDAO;

import java.io.IOException;
import java.util.List;

@WebServlet("/ProdottiPerCategoria")
public class ProdottiPerCategoriaServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("categoriaId");

        try{
            int idCategoria = Integer.parseInt(idParam);
            ProdottoDAO dao = new ProdottoDAO();
            List<Prodotto> prodotti = dao.GetProdottiByCategoria(idCategoria);
            resp.setContentType("application/json");
            new Gson().toJson(prodotti, resp.getWriter());
        }catch(Exception e){
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"errore\":\"Parametro non valido\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
