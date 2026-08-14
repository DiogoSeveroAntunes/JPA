package br.com.diogoA.domain.Matricula;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "TB_MATRICULA")
public class Matricula {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gerador_sq")
    @SequenceGenerator(name = "gerador_sq", sequenceName = "sq_matricula_id", initialValue = 1, allocationSize = 1)
    private Long id;
    @Column(name = "codigo", length = 11, nullable = false, unique = true)
    private Long codigo;
    @Column(name = "nome", length = 50, nullable = false)
    private String nome;
    @Column(name = "preco", length = 10, nullable = false)
    private Long preco;
    @Column(name = "data", nullable = false)
    private Instant data;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getPreco() {
        return preco;
    }

    public void setPreco(Long preco) {
        this.preco = preco;
    }

    public Instant getData() {
        return data;
    }

    public void setData(Instant data) {
        this.data = data;
    }
}
