package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para Etapa de Catequese
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EtapaCatequeseDTO {
    private Integer id;
    private String nomeEtapa;
    private String descricao;
    private Integer duracaoMeses;
    private Integer idadeMinima;
    private Integer idadeMaxima;
    private Integer ordemEtapa;
}
