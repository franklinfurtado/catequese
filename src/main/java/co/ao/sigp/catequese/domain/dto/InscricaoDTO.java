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
public class InscricaoDTO {
    
    private Integer id;
    private String numeroInscricao;
    private String tipoPessoa; // CATECUMENO ou CATEQUISTA
    private String nomeCompleto;
    private String anoLetivo;
    private String centro;
    private String etapa; // Para catecumenos
    private String horario;
    private String tipoInscricao; // NOVA ou RENOVACAO (para catecumenos)
    private String tipoResidencia; // AUXILIAR ou RESIDENTE (para catequistas)
    private LocalDate dataInscricao;
    private String status; // PENDENTE, CONFIRMADA, CANCELADA
    private String observacoes;
}
