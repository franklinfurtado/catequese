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
public class CatecumenoDTO {
    
    private Integer id;
    private String codigoCatecumeno;
    private String nomeCompleto;
    private LocalDate dataNascimento;
    private String sexo;
    private String nacionalidade;
    private String naturalidade;
    private String nomePai;
    private String nomeMae;
    private String nomeEncarregado;
    private List<String> telefones;
    private List<String> emails;
    private String endereco;
    private String turmaAtual;
    private String centroAtual;
    private String etapaAtual;
    private Boolean ativo;
    private LocalDate dataCadastro;
    private String observacoes;
}
