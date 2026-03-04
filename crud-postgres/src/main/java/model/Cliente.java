package model;

public class Cliente {
    private int id;
    private String nome;
    private String email;
    private Integer idade; // pode ser null

    public Cliente() {}

    public Cliente(String nome, String email, Integer idade) {
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    public Cliente(int id, String nome, String email, Integer idade) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getIdade() { return idade; }
    public void setIdade(Integer idade) { this.idade = idade; }

    @Override
    public String toString() {
        return "Cliente {id=" + id + ", nome='" + nome + "', email='" + email + "', idade=" + idade + "}";
    }
}