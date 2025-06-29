package model.dao;

import model.bean.Prodotto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdottoDAO {
    public List<Prodotto> GetAllProdotto() {
        List<Prodotto> prodotti = new ArrayList<Prodotto>();

        try (Connection con = ConPool.getConnection()){
            PreparedStatement ps = con.prepareStatement("SELECT * FROM prodotto ORDER BY data_aggiunta DESC");
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                Prodotto p = new Prodotto();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setDescrizione(rs.getString("descrizione"));
                p.setPrezzo(rs.getBigDecimal("prezzo"));
                p.setQuantitaDisponibile(rs.getInt("quantita_disponibile"));
                p.setSesso(rs.getString("sesso"));
                p.setCategoriaId(rs.getInt("categoria_id"));
                p.setDataAggiunta(rs.getTimestamp("data_aggiunta"));
                p.setImmagine_url(rs.getString("immagine_url"));

                prodotti.add(p);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return prodotti;
    };

    public List<Prodotto> GetProdottiByCategoria(int categoriaId) {
        List<Prodotto> prodotti= new ArrayList<Prodotto>();

        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM prodotto WHERE categoria_id = ?");
            ps.setInt(1, categoriaId);

            ResultSet rs = ps.executeQuery();
            while(rs.next()){

                Prodotto p = new Prodotto();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setDescrizione(rs.getString("descrizione"));
                p.setPrezzo(rs.getBigDecimal("prezzo"));
                p.setQuantitaDisponibile(rs.getInt("quantita_disponibile"));
                p.setSesso(rs.getString("sesso"));
                p.setCategoriaId(rs.getInt("categoria_id"));
                p.setDataAggiunta(rs.getTimestamp("data_aggiunta"));
                p.setImmagine_url(rs.getString("immagine_url"));

                prodotti.add(p);
            }
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        return prodotti;
    }

    public Prodotto getProdottoById(int id) {
        try(Connection con = ConPool.getConnection()){
            PreparedStatement ps = con.prepareStatement("SELECT * FROM prodotto WHERE id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if(rs.next())
            {
                Prodotto p = new Prodotto();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setDescrizione(rs.getString("descrizione"));
                p.setPrezzo(rs.getBigDecimal("prezzo"));
                p.setQuantitaDisponibile(rs.getInt("quantita_disponibile"));
                p.setSesso(rs.getString("sesso"));
                p.setCategoriaId(rs.getInt("categoria_id"));
                p.setDataAggiunta(rs.getTimestamp("data_aggiunta"));
                p.setImmagine_url(rs.getString("immagine_url"));

                return p;
            }
        }
        catch (SQLException e){
            throw new RuntimeException("Errore nel recupero del prodotto con id: "+ id, e);
        }
        return null;
    }

    public void aggiornaQuantitaDisponibile(int idProdotto, int quantitaDaScalare) throws SQLException {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE prodotto SET quantita_disponibile = quantita_disponibile - ? WHERE id = ?"
            );
            ps.setInt(1, quantitaDaScalare);
            ps.setInt(2, idProdotto);
            ps.executeUpdate();
        }
    }

    public void rimuoviProdotto(int idProdotto) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM prodotto WHERE id = ?");
            ps.setInt(1, idProdotto);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Errore durante l'eliminazione del prodotto con id: " + idProdotto, e);
        }
    }

    public boolean updateProdotto(Prodotto prodotto) {
        try(Connection con = ConPool.getConnection()){
            PreparedStatement ps = con.prepareStatement("UPDATE prodotto SET nome = ?, descrizione = ?, prezzo = ?, quantita_disponibile = ?, categoria_id = ?, immagine_url = ? WHERE id = ?");
            ps.setString(1, prodotto.getNome());
            ps.setString(2, prodotto.getDescrizione());
            ps.setBigDecimal(3, prodotto.getPrezzo());
            ps.setInt(4, prodotto.getQuantitaDisponibile());
            ps.setInt(5, prodotto.getCategoriaId());
            ps.setString(6, prodotto.getImmagine_url());
            ps.setInt(7, prodotto.getId());
            return ps.executeUpdate()>0;
        }catch(SQLException e){
            throw new RuntimeException("Errore aggiornamento prodotto.", e);
        }
    }

    public boolean inserisciProdotto(Prodotto p) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("INSERT INTO prodotto (nome, descrizione, prezzo, quantita_disponibile, categoria_id, sesso, immagine_url) VALUES (?, ?, ?, ?, ?, ?, ?)");
            ps.setString(1, p.getNome());
            ps.setString(2, p.getDescrizione());
            ps.setBigDecimal(3, p.getPrezzo());
            ps.setInt(4, p.getQuantitaDisponibile());
            ps.setInt(5, p.getCategoriaId());
            ps.setString(6, p.getSesso());
            ps.setString(7, p.getImmagine_url());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Errore inserimento prodotto.", e);
        }
    }
}
