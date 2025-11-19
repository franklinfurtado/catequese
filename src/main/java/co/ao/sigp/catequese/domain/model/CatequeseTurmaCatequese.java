package co.ao.sigp.catequese.domain.model;

public class CatequeseTurmaCatequese {
    private Integer id;
    private String nomeTurma;
    private boolean novoRegisto = true;
    private Integer capacidadeMaxima;
    private CatequeseCentroCatequese idCentroCatequese;
    private CatequeseAnoLetivo idAnoLetivo;
    private Integer idHorarioCatequese;
    private CatequeseEtapaCatequese idEtapaCatequese;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNomeTurma() { return nomeTurma; }
    public void setNomeTurma(String nomeTurma) { this.nomeTurma = nomeTurma; }

    public boolean isNovoRegisto() { return novoRegisto; }
    public void setNovoRegisto(boolean novoRegisto) { this.novoRegisto = novoRegisto; }

    public void prepararNovoRegisto() { this.novoRegisto = false; }
    public void prepararEditarRegisto() { /* no-op stub */ }

    public Integer getCapacidadeMaxima() { return capacidadeMaxima; }
    public void setCapacidadeMaxima(Integer capacidadeMaxima) { this.capacidadeMaxima = capacidadeMaxima; }

    public CatequeseCentroCatequese getIdCentroCatequese() { return idCentroCatequese; }
    public void setIdCentroCatequese(CatequeseCentroCatequese centro) { this.idCentroCatequese = centro; }

    public CatequeseAnoLetivo getIdAnoLetivo() { return idAnoLetivo; }
    public void setIdAnoLetivo(CatequeseAnoLetivo ano) { this.idAnoLetivo = ano; }

    public Integer getIdHorarioCatequese() { return idHorarioCatequese; }
    public void setIdHorarioCatequese(Integer idHorarioCatequese) { this.idHorarioCatequese = idHorarioCatequese; }

    public CatequeseEtapaCatequese getIdEtapaCatequese() { return idEtapaCatequese; }
    public void setIdEtapaCatequese(CatequeseEtapaCatequese etapa) { this.idEtapaCatequese = etapa; }

    public void apagar(co.ao.sigp.catequese.domain.model.enums.EstadoDeRegisto estado) { /* no-op stub */ }
    public void recuperar() { /* no-op stub */ }
}
