package co.ao.sigp.catequese.domain.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class CatequeseInscricoes {
    private Integer id;
    private String numeroInscricao;
    private String tipoPessoa;
    private CatequeseAnoLetivo idAnoLetivo;
    private CatequeseCentroCatequese idCentro;
    private CatequeseEtapaCatequese idEtapa;
    private CatequeseHorarioCatequese idHorario;
    private String tipoInscricao;
    private String tipoResidencia;
    private LocalDate dataInscricao;
    private String status;
    private String observacoes;

    public Integer getId() { return id; }
}
