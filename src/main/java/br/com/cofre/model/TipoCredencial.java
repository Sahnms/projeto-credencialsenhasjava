package br.com.cofre.model;

public enum TipoCredencial {
    WEB("Web"),
    SERVIDOR("Servidor"),
    BANCO_DADOS("Banco de Dados");

    private final String descricao;

    TipoCredencial(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
