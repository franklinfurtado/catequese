package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CatequistaDTO {
    
    private Integer id;
    private String codigoCatequista;
    private String nomeCompleto;
    private LocalDate dataNascimento;
    private String sexo;
    private String nacionalidade;
    private String nivelAcademico;
    private String profissao;
    private String tipoResidencia; // AUXILIAR ou RESIDENTE
    private List<String> telefones;
    private List<String> emails;
    private String endereco;
    private String centroAtual;
    private Boolean ativo;
    private LocalDate dataAdmissao;
    private List<String> formacoesRealizadas;
    private String observacoes;
}
