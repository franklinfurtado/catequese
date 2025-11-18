package co.ao.sigp.catequese.domain.model.enums;

public enum TipoInscricao {
    NOVA_INSCRICAO("Nova Inscrição"),
    CONFIRMACAO_MATRICULA("Confirmação de Matrícula");

    private final String descricao;

    TipoInscricao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
