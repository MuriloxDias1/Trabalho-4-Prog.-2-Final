package com.uenp.frota.dao;

import com.uenp.frota.model.Operador;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Indexes;

public class OperadorDao extends Dao<Operador> {
    public OperadorDao() {
        super(Operador.class);
    }

    @Override
    protected void criarIndices() {
        collection.createIndex(Indexes.ascending("login"));
        collection.createIndex(Indexes.ascending("ativo"));
    }

    public Operador buscarPorLogin(String login) {
        return buscarPorId("login", login);
    }
    
    public Operador autenticar(String login, String senha) {
        Operador operador = buscarPorLogin(login);
        if (operador != null && operador.autenticar(senha) && operador.isAtivo()) {
            return operador;
        }
        return null;
    }
}