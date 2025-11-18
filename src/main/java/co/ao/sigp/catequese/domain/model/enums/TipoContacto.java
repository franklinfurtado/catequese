package co.ao.sigp.catequese.domain.model.enums;

public enum TipoContacto {
    TELEFONE_FIXO("Telefone Fixo"),
    TELEMOVEL("Telemóvel"),
    EMAIL("E-mail"),
    WHATSAPP("WhatsApp");

    private final String descricao;

    TipoContacto(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
