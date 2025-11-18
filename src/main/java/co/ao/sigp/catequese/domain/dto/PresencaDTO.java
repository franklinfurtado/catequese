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
public class PresencaDTO {
    
    private Integer id;
    private String catecumeno;
    private String turma;
    private LocalDate dataAula;
    private String status; // PRESENTE, FALTA, FALTA_JUSTIFICADA
    private String justificativa;
    private String registradoPor;
    private String observacoes;
}
