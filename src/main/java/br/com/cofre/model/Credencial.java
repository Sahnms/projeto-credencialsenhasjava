package br.com.cofre.model;

import java.util.Objects;

public abstract class Credencial {
    private Integer id;
    private String titulo;
    private String usuario;
    private String senha;

    protected Credencial(Integer id, String titulo, String usuario, String senha) {
        this.id = id;
        this.titulo = limpar(titulo);
        this.usuario = limpar(usuario);
        this.senha = senha == null ? "" : senha;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getSenhaParaUso() {
        return senha;
    }

    public void alterarSenha(String senhaAtual, String novaSenha) {
        if (!Objects.equals(this.senha, senhaAtual)) {
            throw new IllegalArgumentException("Senha atual incorreta.");
        }
        this.senha = novaSenha == null ? "" : novaSenha;
    }

    public final void validar() {
        if (titulo.isBlank()) {
            throw new IllegalArgumentException("Informe um titulo.");
        }
        if (usuario.isBlank()) {
            throw new IllegalArgumentException("Informe o usuario.");
        }
        if (senha.isBlank()) {
            throw new IllegalArgumentException("Informe a senha.");
        }
        validarDadosEspecificos();
    }

    public abstract TipoCredencial getTipo();

    public abstract String getCampoPrincipal();

    public abstract String getCampoSecundario();

    protected abstract void validarDadosEspecificos();

    private String limpar(String valor) {
        return valor == null ? "" : valor.trim();
    }
}
