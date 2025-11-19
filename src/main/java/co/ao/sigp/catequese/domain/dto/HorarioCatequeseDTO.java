package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

/**
 * DTO para Horário de Catequese
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HorarioCatequeseDTO {
    private Integer id;
    private String diaSemana;
    private LocalTime horaInicio;
    private LocalTime horaFim;
    private String periodo;
    private String observacoes;
}
