package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CentroCatequeseDTO {
    
    private Integer id;
    private String designacao;
    private String paroquia;
    private String endereco;
    private String telefone;
    private String email;
    private String responsavel;
    private Integer capacidadeTotal;
    private Boolean ativo;
    private String observacoes;
}
