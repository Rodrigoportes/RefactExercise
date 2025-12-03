package br.com.infnet;

public enum InvoiceType {
    SIMPLES("Nota fiscal simples"),
    COM_IMPOSTO("Nota fiscal com imposto"),
    FANTASMA("Nota fiscal fantasma"),
    DESCONHECIDO("Tipo desconhecido");

    private final String descricao;

    InvoiceType(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
