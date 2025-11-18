package co.ao.sigp.catequese.domain.model;

import co.ao.sigp.catequese.domain.model.enums.EstadoCivil;
import co.ao.sigp.catequese.domain.model.enums.Sexo;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "geral_dados_pessoais")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString
public class DadosPessoais {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_completo", nullable = false, length = 150)
    private String nomeCompleto;

    @Column(name = "data_nascimento")
    private LocalDate dataNascimento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Sexo sexo;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_civil", length = 20)
    private EstadoCivil estadoCivil = EstadoCivil.SOLTEIRO;

    @Column(length = 50)
    private String nacionalidade;

    @Column(length = 100)
    private String naturalidade;

    @Column(name = "numero_bi", length = 50)
    private String numeroBi;

    @Column(name = "data_emissao_bi")
    private LocalDate dataEmissaoBi;

    @Column(name = "data_validade_bi")
    private LocalDate dataValidadeBi;

    @Column(name = "nome_pai", length = 150)
    private String nomePai;

    @Column(name = "nome_mae", length = 150)
    private String nomeMae;

    @Column(length = 100)
    private String profissao;

    @Column(name = "local_trabalho", length = 150)
    private String localTrabalho;

    @Column(length = 50)
    private String escolaridade;

    @Column(columnDefinition = "TEXT")
    private String observacoes;

    @Column(name = "foto_url", length = 255)
    private String fotoUrl;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (estadoCivil == null) {
            estadoCivil = EstadoCivil.SOLTEIRO;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
