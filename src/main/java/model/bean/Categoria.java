package model.bean;

public class Categoria {

    public Categoria() {
    }

    public Categoria(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    //getter
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    //setter
    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    private int id;
    private String nome;
}
