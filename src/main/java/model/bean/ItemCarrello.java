package model.bean;

import java.math.BigDecimal;

public class ItemCarrello {
    public ItemCarrello() {
    }

    public ItemCarrello(Prodotto prodotto, int quantita) {
        this.prodotto = prodotto;
        this.quantita = quantita;
    }

    public Prodotto getProdotto() {
        return prodotto;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    public BigDecimal getSubTotale() {
        return prodotto.getPrezzo().multiply(BigDecimal.valueOf(quantita));
    }

    private Prodotto prodotto;
    private int quantita;
}
