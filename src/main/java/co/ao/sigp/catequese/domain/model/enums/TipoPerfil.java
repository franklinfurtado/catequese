package co.ao.sigp.catequese.domain.model.enums;

public enum TipoPerfil {
    ADMINISTRATIVO("Administrador", "Acesso total ao sistema"),
    COORDENADOR("Coordenador", "Gestão de catequese"),
    SECRETARIO("Secretário", "Gestão administrativa"),
    CATEQUISTA("Catequista", "Acesso limitado"),
    VISUALIZADOR("Visualizador", "Apenas leitura");

    private final String descricao;
    private final String permissoes;

    TipoPerfil(String descricao, String permissoes) {
        this.descricao = descricao;
        this.permissoes = permissoes;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getPermissoes() {
        return permissoes;
    }
}
