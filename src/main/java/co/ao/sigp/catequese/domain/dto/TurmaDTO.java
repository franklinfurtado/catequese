package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TurmaDTO {
    
    private Integer id;
    private String codigoTurma;
    private String designacao;
    private String anoLetivo;
    private String etapa;
    private String centro;
    private String horario;
    private String sala;
    private LocalTime horaInicio;
    private LocalTime horaFim;
    private String diaSemana;
    private Integer capacidadeMaxima;
    private Integer totalCatecumenos;
    private Integer vagasDisponiveis;
    private String catequistaResponsavel;
    private Boolean ativa;
    private String observacoes;
}
