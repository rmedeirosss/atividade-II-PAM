package controller;

import android.content.ContentValues;
import android.content.Context;

import datamodel.ClienteDataModel;
import datasource.AppDataBase;
import model.Cliente;

public class ClienteController extends AppDataBase implements ICRUD<Cliente>{
    @Override
    public boolean incluir(Cliente obj) {
        return false;
    }

    @Override
    public boolean alterar(Cliente obj) {
        return false;
    }

    @Override
    public boolean deletar(Cliente obj) {
        return false;
    }

    @Override
    public boolean listar(Cliente obj) {
        return false;
    }

    ContentValues dados;
    public ClienteController(Context context) {
        super(context);
    }
    public boolean inserir(Cliente obj){
        dados = new ContentValues();
        dados.put(ClienteDataModel.NOME,obj.getNome());
        dados.put(ClienteDataModel.EMAIL,obj.getEmail());


        String tabela = ClienteDataModel.TABELA;
        return insert(tabela, dados);
    }

}
