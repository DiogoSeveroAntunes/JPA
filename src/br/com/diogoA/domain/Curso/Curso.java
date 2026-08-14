package br.com.diogoA.domain.Curso;

import jakarta.persistence.*;

@Entity
@Table(name = "TB_CURSO")
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "serelepe_sq" )// O GENERATOR aqui, funciona como se fosse o identificador que sera puxado
    //como NAME no sequence generator, é só para identificar mesmo
    @SequenceGenerator(name = "serelepe_sq", sequenceName = "sq_curso", initialValue = 1, allocationSize = 1)// já o sequenceName aqui, sera o nome que realmente
    //aparecera na tabela, o initialValue né, tu ta tlgd, só muda que o INCREMENTS, aqui vira allocationSize, mas é a mesma coisa, so com nome diferente
    private Long id;
    @Column(name = "codigo", length = 15, unique = true, nullable = false)
    private Long codigo;
    @Column(name = "nome", length = 50, nullable = false)
    private String nome;
    @Column(name = "descricao", length = 150, nullable = false)
    private String descricao;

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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
