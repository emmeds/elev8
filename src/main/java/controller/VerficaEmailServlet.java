package controller;

import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.dao.UtenteDAO;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/VerificaEmail")
public class VerficaEmailServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        Map<String, Boolean> risultato = new HashMap<>();

        resp.setContentType("application/json");

        if(email == null||email.trim().isEmpty()) {
            risultato.put("disponibilita", false);
        }else{
            UtenteDAO dao = new UtenteDAO();
            boolean giaesiste = dao.esisteEmail(email);
            risultato.put("disponibilita", !giaesiste);
        }

        new Gson().toJson(risultato, resp.getWriter());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
