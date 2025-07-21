package model.dao;

import model.bean.Utente;
import model.utils.PasswordUtils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UtenteDAO {

    public Utente doRetrieveById(int idUtente) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM utente WHERE id = ?");
            ps.setInt(1, idUtente);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Utente utente = new Utente();
                utente.setId(rs.getInt("id"));
                utente.setEmail(rs.getString("email"));
                utente.setPasswordHash(rs.getString("password_hash"));
                utente.setNome(rs.getString("nome"));
                utente.setCognome(rs.getString("cognome"));
                utente.setIndirizzo(rs.getString("indirizzo"));
                utente.setAdmin(rs.getBoolean("is_admin"));
                return utente;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Errore nel recupero utente con ID " + idUtente, e);
        }
        return null;
    }


    //REGISTRAZIONE
    public boolean registraUtente(Utente utente) {
        
        try(Connection conn = ConPool.getConnection()) {
            PreparedStatement statement =
                    conn.prepareStatement("INSERT INTO utente (email, password_hash, nome, cognome, is_admin, indirizzo) VALUES (?,?,?,?,?,?)");
            statement.setString(1, utente.getEmail());
            statement.setString(2, utente.getPasswordHash());
            statement.setString(3, utente.getNome());
            statement.setString(4, utente.getCognome());
            statement.setBoolean(5, utente.isAdmin());
            statement.setString(6, utente.getIndirizzo());

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    //LOGIN
    public Utente loginUtente(String email, String password) {

        try(Connection conn = ConPool.getConnection()) {
            PreparedStatement statement = conn.prepareStatement("SELECT * FROM utente WHERE email = ? AND password_hash = ?");
            statement.setString(1, email);
            statement.setString(2, PasswordUtils.encryptPassword(password));

            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                Utente utente = new Utente();
                utente.setId(rs.getInt("id"));
                utente.setEmail(rs.getString("email"));
                utente.setPasswordHash(rs.getString("password_hash"));
                utente.setNome(rs.getString("nome"));
                utente.setCognome(rs.getString("cognome"));
                utente.setAdmin(rs.getBoolean("is_admin"));
                utente.setIndirizzo(rs.getString("indirizzo"));
                utente.setAttivo(rs.getBoolean("attivo"));
                return utente;
            }
            return null;
        } catch(SQLException e)
            {
                throw new RuntimeException(e);
            }
    }

    public void updateUtente(Utente utente) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE utente SET nome = ?, cognome = ?, indirizzo = ?, password_hash = ? WHERE id = ?"
            );
            ps.setString(1, utente.getNome());
            ps.setString(2, utente.getCognome());
            ps.setString(3, utente.getIndirizzo());
            ps.setString(4, utente.getPasswordHash());
            ps.setInt(5, utente.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Errore durante aggiornamento utente", e);
        }
    }

    public boolean doDelete(int id) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM utente WHERE id = ?");
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Utente> getUtentiConNumeroOrdini(){
        List<Utente> utenti = new ArrayList<Utente>();

        try(Connection con = ConPool.getConnection()){
            PreparedStatement ps = con.prepareStatement("SELECT u.*, COUNT(o.id) as numero_ordini FROM utente u LEFT JOIN ordine o ON u.id = o.utente_id WHERE u.attivo = TRUE GROUP BY u.id ORDER BY u.nome, u.cognome");
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                Utente utente = new Utente();
                utente.setId(rs.getInt("id"));
                utente.setEmail(rs.getString("email"));
                utente.setNome(rs.getString("nome"));
                utente.setCognome(rs.getString("cognome"));
                utente.setIndirizzo(rs.getString("indirizzo"));
                utente.setAdmin(rs.getBoolean("is_admin"));
                utente.setAttivo(rs.getBoolean("attivo"));
                utente.setNumeroOrdini(rs.getInt("numero_ordini"));
                utenti.add(utente);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Errore nel recupero utenti.",e);
        }
        return utenti;
    }

    public void disabilitaUtente(int idUtente) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("UPDATE utente SET attivo = FALSE WHERE id = ?");
            ps.setInt(1, idUtente);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Errore disabilitazione utente", e);
        }
    }

    public boolean esisteEmail(String email) {
        try(Connection con = ConPool.getConnection()){
            PreparedStatement ps = con.prepareStatement("SELECT id FROM utente WHERE email = ?");
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            return rs.next(); //che sarà true se esiste almeno un risultato
        }catch(SQLException e){
            throw new RuntimeException("Errore nella verifica email.", e);
        }
    }

}
    


