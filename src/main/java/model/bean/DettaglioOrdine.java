package model.bean;

import java.math.BigDecimal;

public class DettaglioOrdine {
    public DettaglioOrdine() {
    }

    public DettaglioOrdine(int ordineId, int prodottoId, BigDecimal prezzoUnitario, int quantita, Prodotto prodotto) {
        this.ordineId = ordineId;
        this.prodottoId = prodottoId;
        this.prezzoUnitario = prezzoUnitario;
        this.quantita = quantita;
        this.prodotto = prodotto;
    }

    //getter
    public int getId() {
        return id;
    }

    public int getOrdineId() {
        return ordineId;
    }

    public int getProdottoId() {
        return prodottoId;
    }

    public BigDecimal getPrezzoUnitario() {
        return prezzoUnitario;
    }

    public int getQuantita() {
        return quantita;
    }

    public Prodotto getProdotto() {
        return prodotto;
    }

    //setter
    public void setId(int id) {
        this.id = id;
    }

    public void setOrdineId(int ordineId) {
        this.ordineId = ordineId;
    }

    public void setProdottoId(int prodottoId) {
        this.prodottoId = prodottoId;
    }

    public void setPrezzoUnitario(BigDecimal prezzoUnitario) {
        this.prezzoUnitario = prezzoUnitario;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    public void setProdotto(Prodotto prodotto) {
        this.prodotto = prodotto;
    }

    private int id;
    private int ordineId;
    private int prodottoId;
    private BigDecimal prezzoUnitario;
    private int quantita;
    private Prodotto prodotto;
}
