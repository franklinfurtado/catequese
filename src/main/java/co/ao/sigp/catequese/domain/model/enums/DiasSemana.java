package co.ao.sigp.catequese.domain.model.enums;

public enum DiasSemana {
    SEGUNDA("Segunda-feira", 1),
    TERCA("Terça-feira", 2),
    QUARTA("Quarta-feira", 3),
    QUINTA("Quinta-feira", 4),
    SEXTA("Sexta-feira", 5),
    SABADO("Sábado", 6),
    DOMINGO("Domingo", 7);

    private final String descricao;
    private final int ordem;

    DiasSemana(String descricao, int ordem) {
        this.descricao = descricao;
        this.ordem = ordem;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getOrdem() {
        return ordem;
    }
}
