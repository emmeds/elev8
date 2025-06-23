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
import model.dao.UtenteDAO;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        UtenteDAO dao = new UtenteDAO();
        Utente utente = dao.loginUtente(email, password);

        if (utente != null) {
            //allora il login è riuscito e creiamo la sessione
            HttpSession session = req.getSession();
            session.setAttribute("utente", utente);

            try {
                CarrelloDAO carrelloDAO = new CarrelloDAO();
                List<CarrelloDBItem> carrelloDB = carrelloDAO.recuperaCarrello(utente.getId());
                List<ItemCarrello> carrelloSession = new ArrayList<>();

                for (CarrelloDBItem dbItem : carrelloDB) {
                    carrelloSession.add(new ItemCarrello(dbItem.getProdotto(), dbItem.getQuantita()));
                }

                session.setAttribute("carrello", carrelloSession);
            } catch (Exception e) {
                e.printStackTrace();
            }

            if (utente.isAdmin()) {
                resp.sendRedirect(req.getContextPath() + "/AdminHome"); //da fare ancora
            } else {
                resp.sendRedirect(req.getContextPath() + "/Shop");
            }

        }
        else
            {
                req.setAttribute("erroreLogin", "Email o password errate, riprova.");
                req.getRequestDispatcher("/WEB-INF/results/login.jsp").forward(req, resp);
            }
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
