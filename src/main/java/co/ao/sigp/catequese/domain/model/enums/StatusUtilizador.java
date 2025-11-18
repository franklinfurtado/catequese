package co.ao.sigp.catequese.domain.model.enums;

public enum StatusUtilizador {
    ATIVO("Ativo"),
    INATIVO("Inativo"),
    BLOQUEADO("Bloqueado"),
    PENDENTE("Pendente");

    private final String descricao;

    StatusUtilizador(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
