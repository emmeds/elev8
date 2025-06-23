package model.bean;

public class CarrelloDBItem {
    public CarrelloDBItem() {
    }

    public CarrelloDBItem(int utenteId, int prodottoId, int quantita) {
        this.utenteId = utenteId;
        this.prodottoId = prodottoId;
        this.quantita = quantita;
    }

    //getter
    public Prodotto getProdotto() {
        return prodotto;
    }

    public int getId() {
        return id;
    }

    public int getUtenteId() {
        return utenteId;
    }

    public int getProdottoId() {
        return prodottoId;
    }

    public int getQuantita() {
        return quantita;
    }

    //setter
    public void setProdotto(Prodotto prodotto) {
        this.prodotto = prodotto;
    }

    public void setUtenteId(int utenteId) {
        this.utenteId = utenteId;
    }

    public void setProdottoId(int prodottoId) {
        this.prodottoId = prodottoId;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    private int id;
    private int utenteId;
    private int prodottoId;
    private int quantita;
    private Prodotto prodotto;
}
