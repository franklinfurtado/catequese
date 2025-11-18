package co.ao.sigp.catequese.domain.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "catequese_contactos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString(exclude = {"dadosPessoais", "endereco"})
public class Contactos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dados_pessoais_id", nullable = false)
    private DadosPessoais dadosPessoais;

    @Column(name = "telefone_principal", length = 20)
    private String telefonePrincipal;

    @Column(name = "telefone_alternativo", length = 20)
    private String telefoneAlternativo;

    @Column(name = "telefone_emergencia", length = 20)
    private String telefoneEmergencia;

    @Column(length = 100)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "endereco_id")
    private Endereco endereco;
}
