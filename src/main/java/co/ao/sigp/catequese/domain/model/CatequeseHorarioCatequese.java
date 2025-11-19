package co.ao.sigp.catequese.domain.model;

import java.time.LocalTime;

public class CatequeseHorarioCatequese {
    private Integer id;
    private LocalTime inicio;
    private LocalTime fim;
    private String designacao;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getDesignacao() { return designacao; }
    public void setDesignacao(String designacao) { this.designacao = designacao; }
}
