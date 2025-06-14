package model.bean;

public class Utente {

    public Utente() {
    }

    public Utente(int id, String email, String passwordHash, String nome, String cognome, boolean admin, String indirizzo) {
        this.id = id;
        this.email = email;
        this.passwordHash = passwordHash;
        this.nome = nome;
        this.cognome = cognome;
        this.admin = admin;
        this.indirizzo = indirizzo;
    }

    //getters...
    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public boolean isAdmin() {
        return admin;
    }

    public String getIndirizzo() {
        return indirizzo;
    }

    //setters...
    public void setId(int id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }

    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }

    private int id;
    private String email;
    private String passwordHash;
    private String nome;
    private String cognome;
    private boolean admin;
    private String indirizzo;


}
