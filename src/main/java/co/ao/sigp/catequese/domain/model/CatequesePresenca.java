package co.ao.sigp.catequese.domain.model;

import java.time.LocalDate;

public class CatequesePresenca {
    private Integer id;
    private LocalDate dataAula;
    private Integer idCatecumeno;
    private boolean novoRegisto = true;
    private String tipoPresenca;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getIdCatecumeno() { return idCatecumeno; }
    public void setIdCatecumeno(Integer idCatecumeno) { this.idCatecumeno = idCatecumeno; }

    public LocalDate getDataAula() { return dataAula; }
    public void setDataAula(LocalDate dataAula) { this.dataAula = dataAula; }

    public boolean isNovoRegisto() { return novoRegisto; }
    public void setNovoRegisto(boolean novoRegisto) { this.novoRegisto = novoRegisto; }

    public void prepararNovoRegisto() { this.novoRegisto = false; }
    public void prepararEditarRegisto() { /* no-op */ }

    public String getTipoPresenca() { return tipoPresenca; }
    public void setTipoPresenca(String tipoPresenca) { this.tipoPresenca = tipoPresenca; }

    public void recuperar() { /* no-op stub */ }
}
