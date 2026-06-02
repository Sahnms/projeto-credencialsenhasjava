package br.com.cofre.model;

public class CredencialBancoDados extends Credencial {
    private final String sgbd;
    private final int porta;

    public CredencialBancoDados(Integer id, String titulo, String usuario, String senha, String sgbd, int porta) {
        super(id, titulo, usuario, senha);
        this.sgbd = sgbd == null ? "" : sgbd.trim();
        this.porta = porta;
    }

    public String getSgbd() {
        return sgbd;
    }

    public int getPorta() {
        return porta;
    }

    @Override
    public TipoCredencial getTipo() {
        return TipoCredencial.BANCO_DADOS;
    }

    @Override
    public String getCampoPrincipal() {
        return sgbd;
    }

    @Override
    public String getCampoSecundario() {
        return String.valueOf(porta);
    }

    @Override
    protected void validarDadosEspecificos() {
        if (sgbd.isBlank()) {
            throw new IllegalArgumentException("Informe o SGBD.");
        }
        if (porta < 1 || porta > 65535) {
            throw new IllegalArgumentException("Informe uma porta entre 1 e 65535.");
        }
    }
}
