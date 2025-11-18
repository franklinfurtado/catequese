package co.ao.sigp.catequese.domain.model.enums;

public enum StatusPresenca {
    PRESENTE("Presente"),
    AUSENTE("Ausente"),
    FALTA_JUSTIFICADA("Falta Justificada"),
    ATRASADO("Atrasado");

    private final String descricao;

    StatusPresenca(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
