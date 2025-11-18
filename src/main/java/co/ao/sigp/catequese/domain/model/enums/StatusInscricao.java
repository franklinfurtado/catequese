package co.ao.sigp.catequese.domain.model.enums;

public enum StatusInscricao {
    PENDENTE("Pendente"),
    APROVADA("Aprovada"),
    MATRICULADO("Matriculado"),
    ALOCADO("Alocado"),
    REJEITADA("Rejeitada"),
    CANCELADA("Cancelada");

    private final String descricao;

    StatusInscricao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
