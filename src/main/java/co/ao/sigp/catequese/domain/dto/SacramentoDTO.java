package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para Sacramento
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SacramentoDTO {
    private Integer id;
    private String nome;
    private String descricao;
    private Boolean obrigatorio;
    private Integer ordemRecepcao;
}
