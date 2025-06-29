package model.bean;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

public class Ordine {
    public Ordine() {
    }

    public Ordine(int utenteId, Timestamp dataOrdine, String stato, BigDecimal totale, String indirizzoSpedizione) {
        this.utenteId = utenteId;
        this.dataOrdine = dataOrdine;
        this.stato = stato;
        this.totale = totale;
        this.indirizzoSpedizione = indirizzoSpedizione;
    }

    //getter
    public int getId() {
        return id;
    }

    public int getUtenteId() {
        return utenteId;
    }

    public Timestamp getDataOrdine() {
        return dataOrdine;
    }

    public String getStato() {
        return stato;
    }

    public BigDecimal getTotale() {
        return totale;
    }

    public String getIndirizzoSpedizione() {
        return indirizzoSpedizione;
    }

    public List<DettaglioOrdine> getItems() {
        return items;
    }

    public String getNomeUtente() {
        return nomeUtente;
    }

    public Utente getUtente() {
        return utente;
    }

    //setter
    public void setId(int id) {
        this.id = id;
    }

    public void setUtenteId(int utenteId) {
        this.utenteId = utenteId;
    }

    public void setDataOrdine(Timestamp dataOrdine) {
        this.dataOrdine = dataOrdine;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }

    public void setTotale(BigDecimal totale) {
        this.totale = totale;
    }

    public void setIndirizzoSpedizione(String indirizzoSpedizione) {
        this.indirizzoSpedizione = indirizzoSpedizione;
    }

    public void setItems(List<DettaglioOrdine> items) {
        this.items = items;
    }

    public void setNomeUtente(String nomeUtente) {
        this.nomeUtente = nomeUtente;
    }

    public void setUtente(Utente utente) {
        this.utente = utente;
    }

    private int id;
    private int utenteId;
    private Timestamp dataOrdine;
    private String stato;
    private BigDecimal totale;
    private String indirizzoSpedizione;
    private List<DettaglioOrdine> items;
    private String nomeUtente;
    private Utente utente;
}
