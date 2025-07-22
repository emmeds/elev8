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
import java.util.regex.Pattern;




@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        if (email == null || password == null || email.trim().isEmpty() || password.trim().isEmpty()) {
            req.setAttribute("erroreLogin", "Email e password sono obbligatorie.");
            req.getRequestDispatcher("/WEB-INF/results/login.jsp").forward(req, resp);
            return;
        }

        if (!EMAIL_PATTERN.matcher(email).matches()) {
            req.setAttribute("erroreLogin", "Formato email non valido. Inserisci un'email corretta.");
            req.getRequestDispatcher("/WEB-INF/results/login.jsp").forward(req, resp);
            return;
        }


        UtenteDAO dao = new UtenteDAO();
        Utente utente = dao.loginUtente(email, password);

        if (utente == null) {
            req.setAttribute("erroreLogin", "Email o password errate, riprova.");
            req.getRequestDispatcher("/WEB-INF/results/login.jsp").forward(req, resp);
            return;
        }

        if(!utente.isAttivo()){
            req.setAttribute("erroreLogin", "L'utente è stato disattivato.");
            req.getRequestDispatcher("/WEB-INF/results/login.jsp").forward(req, resp);
            return;
        }

        if (utente != null) {
            //allora il login è riuscito e creiamo la sessione
            HttpSession session = req.getSession();
            session.setAttribute("utente", utente);

            try {
                CarrelloDAO carrelloDAO = new CarrelloDAO();
                List<CarrelloDBItem> carrelloDB = carrelloDAO.recuperaCarrello(utente.getId());
                List<ItemCarrello> carrelloSession = (List<ItemCarrello>) session.getAttribute("carrello");

                if(carrelloSession==null){
                    carrelloSession = new ArrayList<>();
                }

                for(ItemCarrello itemSession : carrelloSession){
                    boolean trovato = false;
                    for (CarrelloDBItem dbItem : carrelloDB) {
                        if(dbItem.getProdottoId() == itemSession.getProdotto().getId()){
                            dbItem.setQuantita(dbItem.getQuantita());
                            trovato = true;
                            break;
                        }
                    }
                    if(!trovato){
                        CarrelloDBItem nuovoItem = new CarrelloDBItem();
                        nuovoItem.setUtenteId(utente.getId());
                        nuovoItem.setProdottoId(itemSession.getProdotto().getId());
                        nuovoItem.setQuantita(itemSession.getQuantita());
                        carrelloDAO.AggiungiOIncrementa(nuovoItem);
                    }
                }

                //sincronizzazione effettuata, ricarico il carrello aggiornato in sessione
                List<CarrelloDBItem> carrelloFinaleDB = carrelloDAO.recuperaCarrello(utente.getId());
                List<ItemCarrello> carrelloFinale = new ArrayList<>();
                for(CarrelloDBItem dbItem : carrelloFinaleDB){
                    carrelloFinale.add(new ItemCarrello(dbItem.getProdotto(), dbItem.getQuantita()));
                }

                session.setAttribute("carrello", carrelloFinale);
            } catch (Exception e) {
                e.printStackTrace();
            }

            if (utente.isAdmin()) {
                resp.sendRedirect(req.getContextPath() + "/AdminHome");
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

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
}
