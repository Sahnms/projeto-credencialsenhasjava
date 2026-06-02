package br.com.cofre.model;

public class CredencialWeb extends Credencial {
    private final String url;

    public CredencialWeb(Integer id, String titulo, String usuario, String senha, String url) {
        super(id, titulo, usuario, senha);
        this.url = url == null ? "" : url.trim();
    }

    public String getUrl() {
        return url;
    }

    @Override
    public TipoCredencial getTipo() {
        return TipoCredencial.WEB;
    }

    @Override
    public String getCampoPrincipal() {
        return url;
    }

    @Override
    public String getCampoSecundario() {
        return "";
    }

    @Override
    protected void validarDadosEspecificos() {
        if (!url.startsWith("https://")) {
            throw new IllegalArgumentException("A URL web deve comecar com https://.");
        }
    }
}
