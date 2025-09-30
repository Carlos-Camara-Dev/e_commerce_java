package e_commerce;

public class Cliente {
    private int id;
    private String nome;
    private int cep;

    public Cliente(int id, String nome, int cep) {
        this.id = id;
        this.nome = nome;
        this.cep = cep;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) { 
            this.nome = nome;
        }
    }

    public int getCep() {
        return cep;
    }

    public void setCep(int cep) {
        this.cep = cep;
    }
}