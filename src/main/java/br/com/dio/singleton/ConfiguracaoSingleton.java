package br.com.dio.singleton;

public class ConfiguracaoSingleton {
    private static ConfiguracaoSingleton instancia;
    private final String versaoSistema;

    private ConfiguracaoSingleton() {
        this.versaoSistema = "1.0.0";
    }

    public static ConfiguracaoSingleton getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracaoSingleton();
        }
        return instancia;
    }

    public String getVersaoSistema() {
        return versaoSistema;
    }
}