package model.bean;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Prodotto {

    public Prodotto() {
    }

    public Prodotto(String nome, String descrizione, BigDecimal prezzo, int quantitaDisponibile, String sesso, int categoriaId, Timestamp dataAggiunta) {
        this.nome = nome;
        this.descrizione = descrizione;
        this.prezzo = prezzo;
        this.quantitaDisponibile = quantitaDisponibile;
        this.sesso = sesso;
        this.categoriaId = categoriaId;
        this.dataAggiunta = dataAggiunta;
    }

    //Getter
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public BigDecimal getPrezzo() {
        return prezzo;
    }

    public int getQuantitaDisponibile() {
        return quantitaDisponibile;
    }

    public String getSesso() {
        return sesso;
    }

    public int getCategoriaId() {
        return categoriaId;
    }

    public Timestamp getDataAggiunta() {
        return dataAggiunta;
    }

    public String getImmagine_url() {
        return immagine_url;
    }

    //Setter
    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public void setPrezzo(BigDecimal prezzo) {
        this.prezzo = prezzo;
    }

    public void setQuantitaDisponibile(int quantitaDisponibile) {
        this.quantitaDisponibile = quantitaDisponibile;
    }

    public void setSesso(String sesso) {
        this.sesso = sesso;
    }

    public void setCategoriaId(int categoriaId) {
        this.categoriaId = categoriaId;
    }

    public void setDataAggiunta(Timestamp dataAggiunta) {
        this.dataAggiunta = dataAggiunta;
    }

    public void setImmagine_url(String immagine_url) {
        this.immagine_url = immagine_url;
    }

    private int id;
    private String nome;
    private String descrizione;
    private BigDecimal prezzo;
    private int quantitaDisponibile;
    private String sesso;
    private int categoriaId;
    private Timestamp dataAggiunta;
    private String immagine_url;
}
