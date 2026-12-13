package spring.estudo2.estudo2;


import jakarta.persistence.*;

@Entity
@Table(name = "tb_clientes")
public class ClienteModel {

    @Id // indica que o atributo id é a chave primária da tabela
    @GeneratedValue(strategy = GenerationType.IDENTITY) // gera um id automaticamente
    private Long id;
    private String nome;
    private String email;
    private int idade;

    public ClienteModel() {
    }

    public ClienteModel(Long id, String nome, String email, int idade) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
