package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para Sala de Catequese
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalaCatequeseDTO {
    private Integer id;
    private String nomeSala;
    private Integer capacidade;
    private String localizacao;
    private String recursos;
    private Boolean ativa;
    private String nomeCentro;
    private Integer centroId;
}
