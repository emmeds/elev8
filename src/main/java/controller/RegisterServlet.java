package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.bean.Utente;
import model.dao.UtenteDAO;
import model.utils.PasswordUtils;

import java.io.IOException;
import java.util.regex.Pattern;

@WebServlet("/registerServlet")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String nome = req.getParameter("nome");
        String cognome = req.getParameter("cognome");
        String indirizzo = req.getParameter("indirizzo");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

        //Validazione lato server
        if(email == null || nome == null || cognome == null || indirizzo == null || password == null || confirmPassword == null || email.isBlank() || nome.isBlank() || cognome.isBlank() || indirizzo.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
            req.setAttribute("errore", "Tutti i campi sono obbligatori");
            req.getRequestDispatcher("/WEB-INF/results/register.jsp").forward(req, resp);
            return;
        }

        if(!password.equals(confirmPassword)) {
            req.setAttribute("errore", "Le password non coincidono");
            req.getRequestDispatcher("/WEB-INF/results/register.jsp").forward(req, resp);
            return;
        }

        if(!STRONG_PASSWORD_PATTERN.matcher(password).matches()) {
            req.setAttribute("errore", "La password deve contenere almeno una lettera maiuscola, almeno un numero, almeno un carattere speciale e deve contenere in totale almeno 6 caratteri.");
            req.getRequestDispatcher("/WEB-INF/results/register.jsp").forward(req, resp);
            return;
        }

        if (!EMAIL_PATTERN.matcher(email).matches()) {
            req.setAttribute("errore", "Formato email non valido. Inserisci un'email corretta.");
            req.getRequestDispatcher("/WEB-INF/results/register.jsp").forward(req, resp);
            return;
        }


        //creazione oggetto utente
        Utente nuovoUtente = new Utente();
        nuovoUtente.setEmail(email);
        String hashedPassword = PasswordUtils.encryptPassword(password);
        nuovoUtente.setPasswordHash(hashedPassword);
        nuovoUtente.setNome(nome);
        nuovoUtente.setCognome(cognome);
        nuovoUtente.setIndirizzo(indirizzo);
        nuovoUtente.setAdmin(false);

        UtenteDAO dao = new UtenteDAO();
        if(dao.esisteEmail(email)) {
            req.setAttribute("errore", "Utente già registrato");
            req.getRequestDispatcher("/WEB-INF/results/register.jsp").forward(req, resp);
            return;
        }

        boolean registrazioneEsito = dao.registraUtente(nuovoUtente);

        if(registrazioneEsito) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
        }
        else {
            req.setAttribute("errore", "Errore durante la registrazione, riprova.");
            req.getRequestDispatcher("/WEB-INF/results/register.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    private static final Pattern STRONG_PASSWORD_PATTERN = Pattern.compile("^(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-={}\\[\\]:;\"'<>,.?/\\\\|~`]).{6,}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");

}
