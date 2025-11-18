package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnoLetivoDTO {
    
    private Integer id;
    private String designacao;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private Boolean ativo;
    private String observacoes;
}
