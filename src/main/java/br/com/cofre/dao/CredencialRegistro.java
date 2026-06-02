package br.com.cofre.dao;

import br.com.cofre.model.Credencial;

public class CredencialRegistro {
    private final Credencial credencial;
    private final String senhaCriptografada;

    public CredencialRegistro(Credencial credencial, String senhaCriptografada) {
        this.credencial = credencial;
        this.senhaCriptografada = senhaCriptografada;
    }

    public Credencial getCredencial() {
        return credencial;
    }

    public String getSenhaCriptografada() {
        return senhaCriptografada;
    }
}
