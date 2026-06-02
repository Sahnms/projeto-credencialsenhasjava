package br.com.cofre.service;

import br.com.cofre.dao.CredencialDAO;
import br.com.cofre.dao.CredencialRegistro;
import br.com.cofre.model.Credencial;

import java.util.List;

public class CredencialService {
    private final CredencialDAO dao = new CredencialDAO();

    public List<CredencialRegistro> listar() {
        return dao.listar();
    }

    public void salvar(Credencial credencial) {
        credencial.validar();
        if (credencial.getId() == null) {
            dao.inserir(credencial);
        } else {
            dao.atualizar(credencial);
        }
    }

    public void excluir(CredencialRegistro registro) {
        if (registro != null && registro.getCredencial().getId() != null) {
            dao.excluir(registro.getCredencial().getId());
        }
    }
}
