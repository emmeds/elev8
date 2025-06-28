package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.dao.ProdottoDAO;

import java.io.IOException;

@WebServlet("/EliminaProdotto")
public class EliminaProdottoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        if (idStr != null) {
            try{
                int id = Integer.parseInt(idStr);

                ProdottoDAO dao = new ProdottoDAO();
                dao.rimuoviProdotto(id);
            }catch(NumberFormatException e){
                e.printStackTrace();
            }
        }
        resp.sendRedirect(req.getContextPath() + "/AdminProdotti");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
