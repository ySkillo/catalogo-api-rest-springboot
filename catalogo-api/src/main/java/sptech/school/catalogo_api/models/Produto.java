package sptech.school.catalogo_api.models;


public class Produto {

    private Integer id;
    private String nome;
    private Double preco;

    // Construtor padrão (necessário para frameworks e mapeamento)
    public Produto() {
    }

    // Construtor com todos os campos
    public Produto(Integer id, String nome, Double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    // Construtor sem id (útil para inserções, já que o id é auto_increment)
    public Produto(String nome, Double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    // Getters e Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    // toString() (opcional, útil para logs)
    @Override
    public String toString() {
        return "Produto{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", preco=" + preco +
                '}';
    }
}