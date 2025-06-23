package model.dao;

import model.bean.ItemCarrello;
import model.bean.Ordine;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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
}
