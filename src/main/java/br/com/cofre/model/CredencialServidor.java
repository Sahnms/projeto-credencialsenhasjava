package br.com.cofre.model;

import java.util.regex.Pattern;

public class CredencialServidor extends Credencial {
    private static final Pattern IPV4 = Pattern.compile(
            "^(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)(\\.(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)){3}$"
    );

    private final String ip;
    private final String protocolo;

    public CredencialServidor(Integer id, String titulo, String usuario, String senha, String ip, String protocolo) {
        super(id, titulo, usuario, senha);
        this.ip = ip == null ? "" : ip.trim();
        this.protocolo = protocolo == null ? "" : protocolo.trim().toUpperCase();
    }

    public String getIp() {
        return ip;
    }

    public String getProtocolo() {
        return protocolo;
    }

    @Override
    public TipoCredencial getTipo() {
        return TipoCredencial.SERVIDOR;
    }

    @Override
    public String getCampoPrincipal() {
        return ip;
    }

    @Override
    public String getCampoSecundario() {
        return protocolo;
    }

    @Override
    protected void validarDadosEspecificos() {
        if (!IPV4.matcher(ip).matches()) {
            throw new IllegalArgumentException("Informe um IP IPv4 valido.");
        }
        if (protocolo.isBlank()) {
            throw new IllegalArgumentException("Informe o protocolo do servidor.");
        }
    }
}
