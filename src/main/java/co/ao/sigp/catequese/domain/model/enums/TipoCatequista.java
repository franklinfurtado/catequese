package co.ao.sigp.catequese.domain.model.enums;

public enum TipoCatequista {
    RESIDENTE("Residente", "Pode lecionar em qualquer etapa"),
    AUXILIAR("Auxiliar", "Apenas Pré Catecumenado");

    private final String descricao;
    private final String restricao;

    TipoCatequista(String descricao, String restricao) {
        this.descricao = descricao;
        this.restricao = restricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getRestricao() {
        return restricao;
    }
}
