package model.dao;

import model.bean.CarrelloDBItem;
import model.bean.Prodotto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CarrelloDAO {
    public void AggiungiOIncrementa(CarrelloDBItem item) throws SQLException {
        try(Connection con = ConPool.getConnection())
        {
            PreparedStatement ps = con.prepareStatement("insert into carrello(utente_id, prodotto_id, quantita) values(?,?,?) ON DUPLICATE KEY UPDATE quantita = quantita + VALUES(quantita)");
            ps.setInt(1, item.getUtenteId());
            ps.setInt(2, item.getProdottoId());
            ps.setInt(3, item.getQuantita());
            ps.executeUpdate();
        }
    }

    public void aggiornaQuantita(CarrelloDBItem item) throws SQLException {
        try(Connection con = ConPool.getConnection())
        {
            PreparedStatement ps = con.prepareStatement("UPDATE carrello SET quantita = ? WHERE utente_id = ? AND prodotto_id = ?");
            ps.setInt(1, item.getQuantita());
            ps.setInt(2, item.getUtenteId());
            ps.setInt(3, item.getProdottoId());
            ps.executeUpdate();
        }
    }

    public void rimuoviElemento(CarrelloDBItem item) throws SQLException {
        try(Connection con = ConPool.getConnection())
        {
            PreparedStatement ps = con.prepareStatement("DELETE FROM carrello WHERE utente_id = ? AND prodotto_id = ?");
            ps.setInt(1, item.getUtenteId());
            ps.setInt(2, item.getProdottoId());
            ps.executeUpdate();
        }
    }

    public void svuotaCarrello(CarrelloDBItem item) throws SQLException {
        try(Connection con = ConPool.getConnection()){
            PreparedStatement ps = con.prepareStatement("DELETE FROM carrello WHERE utente_id = ?");
            ps.setInt(1, item.getUtenteId());
            ps.executeUpdate();
        }
    }

    public List<CarrelloDBItem> recuperaCarrello(int utenteId) throws SQLException {
        List<CarrelloDBItem> items = new ArrayList<>();
        try(Connection con = ConPool.getConnection()){
            PreparedStatement ps = con.prepareStatement("SELECT c.quantita, p.* FROM carrello c JOIN prodotto p ON c.prodotto_id = p.id WHERE c.utente_id = ?");
            ps.setInt(1, utenteId);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                Prodotto prodotto = new Prodotto();
                prodotto.setId(rs.getInt("id"));
                prodotto.setNome(rs.getString("nome"));
                prodotto.setDescrizione(rs.getString("descrizione"));
                prodotto.setPrezzo(rs.getBigDecimal("prezzo"));
                prodotto.setQuantitaDisponibile(rs.getInt("quantita_disponibile"));
                prodotto.setSesso(rs.getString("sesso"));
                prodotto.setCategoriaId(rs.getInt("categoria_id"));
                prodotto.setImmagine_url(rs.getString("immagine_url"));

                CarrelloDBItem item = new CarrelloDBItem();
                item.setUtenteId(utenteId);
                item.setProdotto(prodotto);
                item.setQuantita(rs.getInt("quantita"));
                items.add(item);
            }
        }
        return items;
    }

    public void svuotaCarrelloUtente(int utenteId) throws SQLException {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM carrello WHERE utente_id = ?");
            ps.setInt(1, utenteId);
            ps.executeUpdate();
        }
    }
}

