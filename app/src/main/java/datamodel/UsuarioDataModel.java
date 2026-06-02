package datamodel;

public class UsuarioDataModel {

    public static final String TABELA = "usuario";
    public static final String ID = "id";
    public static final String LOGIN = "login";
    public static final String SENHA = "senha";

    public static String queryCriarTabela = "";

    public static String criarTabela(){

        queryCriarTabela += "CREATE TABLE IF NOT EXISTS " + TABELA + "(";
        queryCriarTabela += ID + " INTEGER PRIMARY KEY AUTOINCREMENT,";
        queryCriarTabela += LOGIN + " TEXT,";
        queryCriarTabela += SENHA + " TEXT";
        queryCriarTabela += ")";

        return queryCriarTabela;
    }
}