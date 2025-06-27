package model.dao;

import model.bean.DettaglioOrdine;
import model.bean.ItemCarrello;
import model.bean.Ordine;
import model.bean.Prodotto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrdineDAO {
    public int inserisciOrdine(Ordine ordine) {
        int idOrdine = -1;
        try(Connection con = ConPool.getConnection()){
            PreparedStatement ps = con.prepareStatement("INSERT INTO ordine (utente_id, totale, indirizzo_spedizione) VALUES (?,?,?)");
            ps.setInt(1, ordine.getUtenteId());
            ps.setBigDecimal(2, ordine.getTotale());
            ps.setString(3, ordine.getIndirizzoSpedizione());
            ps.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement("SELECT MAX(id) AS id FROM ordine WHERE utente_id = ?");
            ps2.setInt(1, ordine.getUtenteId());
            ResultSet rs = ps2.executeQuery();

            if(rs.next()){
                idOrdine = rs.getInt("id");
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return idOrdine;
    }

    public void inserisciDettagliOrdine(int idOrdine, List<ItemCarrello> carrello){
        try(Connection con = ConPool.getConnection()){
            PreparedStatement ps = con.prepareStatement("INSERT INTO dettagli_ordine (ordine_id, prodotto_id, prezzo_unitario, quantita) VALUES (?, ?, ?,?)");

            for(ItemCarrello itemCarrello : carrello){
                ps.setInt(1, idOrdine);
                ps.setInt(2, itemCarrello.getProdotto().getId());
                ps.setBigDecimal(3,itemCarrello.getProdotto().getPrezzo());
                ps.setInt(4, itemCarrello.getQuantita());
                ps.addBatch();
            }

            ps.executeBatch();

            ProdottoDAO prodottoDAO = new ProdottoDAO();
            for (ItemCarrello item : carrello) {
                prodottoDAO.aggiornaQuantitaDisponibile(item.getProdotto().getId(), item.getQuantita());
            }

        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    public List<Ordine> getOrdiniByUtenteId(int utenteId) {
        List<Ordine> ordini = new ArrayList<>();
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM ordine WHERE utente_id = ? ORDER BY data_ordine DESC"
            );
            ps.setInt(1, utenteId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Ordine o = new Ordine();
                o.setId(rs.getInt("id"));
                o.setUtenteId(rs.getInt("utente_id"));
                o.setDataOrdine(rs.getTimestamp("data_ordine"));
                o.setStato(rs.getString("stato"));
                o.setTotale(rs.getBigDecimal("totale"));
                o.setIndirizzoSpedizione(rs.getString("indirizzo_spedizione"));
                ordini.add(o);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Errore nel recupero degli ordini", e);
        }
        return ordini;
    }

    public List<DettaglioOrdine> getDettagliOrdine(int ordineId) {
        List<DettaglioOrdine> dettagli = new ArrayList<>();
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("""
            SELECT do.quantita, do.prezzo_unitario, 
                   p.id, p.nome, p.immagine_url
            FROM dettagli_ordine do
            JOIN prodotto p ON do.prodotto_id = p.id
            WHERE do.ordine_id = ?
        """);
            ps.setInt(1, ordineId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Prodotto prodotto = new Prodotto();
                prodotto.setId(rs.getInt("id"));
                prodotto.setNome(rs.getString("nome"));
                prodotto.setImmagine_url(rs.getString("immagine_url"));

                DettaglioOrdine dettaglio = new DettaglioOrdine();
                dettaglio.setQuantita(rs.getInt("quantita"));
                dettaglio.setPrezzoUnitario(rs.getBigDecimal("prezzo_unitario"));
                dettaglio.setProdotto(prodotto);
                dettagli.add(dettaglio);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Errore nel recupero dettagli ordine", e);
        }

        return dettagli;
    }

}
