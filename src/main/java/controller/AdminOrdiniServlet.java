package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Ordine;
import model.dao.OrdineDAO;

import java.io.IOException;
import java.util.List;

@WebServlet("/AdminOrdini")
public class AdminOrdiniServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String stato = req.getParameter("stato");

        OrdineDAO dao = new OrdineDAO();
        List<Ordine> ordini = dao.getAllOrdini();

        try{
            if((email != null && !email.trim().isEmpty()) || (stato != null && !stato.trim().isEmpty())){
                ordini = dao.filtraOrdini(email, stato);
            }
            else{
                ordini = dao.getAllOrdini();
            }

            req.setAttribute("ordini", ordini);
            req.getRequestDispatcher("/WEB-INF/admin/adminOrdini.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
