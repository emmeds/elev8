package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.Utente;
import model.dao.UtenteDAO;
import model.utils.PasswordUtils;

import java.io.IOException;

@WebServlet("/ModificaProfilo")
public class ModificaProfiloServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Utente utente = (Utente) session.getAttribute("utente");

        if(utente == null) {
            resp.sendRedirect(req.getContextPath() + "/Login");
            return;
        }

        req.setAttribute("utente", utente);
        req.getRequestDispatcher("WEB-INF/results/modificaProfilo.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Utente utente = (Utente) session.getAttribute("utente");
        if(utente == null) {
            resp.sendRedirect(req.getContextPath() + "/Login");
            return;
        }

        String nome = req.getParameter("nome");
        String cognome = req.getParameter("cognome");
        String indirizzo = req.getParameter("indirizzo");
        String password = req.getParameter("password");

        UtenteDAO utenteDAO = new UtenteDAO();

        Utente nuovo = new Utente();
        nuovo.setId(utente.getId());
        nuovo.setNome(nome);
        nuovo.setCognome(cognome);
        nuovo.setEmail(utente.getEmail());
        nuovo.setIndirizzo(indirizzo);
        if (password != null && !password.trim().isEmpty()) {
            String hash = PasswordUtils.encryptPassword(password);
            nuovo.setPasswordHash(hash);
        }
        else {
            nuovo.setPasswordHash(utente.getPasswordHash());
        }

        utenteDAO.updateUtente(nuovo);
        session.setAttribute("utente", nuovo);

        req.setAttribute("successo", "Dati aggiornati con successo!");
        req.getRequestDispatcher("WEB-INF/results/modificaProfilo.jsp").forward(req, resp);

    }
}
