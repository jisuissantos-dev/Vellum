package br.edu.poo.m0013.util;

import io.github.cdimascio.dotenv.Dotenv;
import java.util.Map;

public class Configuracao {

    private static Configuracao instancia;
    private static final Map<String, String> PADROES = Map.of(
            "DB_URL", "jdbc:mysql://localhost:3306/vellum?createDatabaseIfNotExist=true",
            "DB_USER", "root",
            "DB_PASSWORD", "",
            "API_VIACEP_URL", "https://viacep.com.br/ws/"
    );

    private final Dotenv dotenv;

    private Configuracao() {
        this.dotenv = Dotenv.configure().ignoreIfMissing().load();
    }

    public static synchronized Configuracao getInstancia() {
        if (instancia == null) {
            instancia = new Configuracao();
        }
        return instancia;
    }

    public String get(String chave) {
        return dotenv.get(chave, PADROES.get(chave));
    }

    public String get(String chave, String padrao) {
        return dotenv.get(chave, padrao);
    }
}