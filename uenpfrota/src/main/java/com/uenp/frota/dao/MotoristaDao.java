package com.uenp.frota.dao;

import com.uenp.frota.model.Motorista;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Indexes;

public class MotoristaDao extends Dao<Motorista> {
    public MotoristaDao() {
        super(Motorista.class);
    }

    @Override
    protected void criarIndices() {
        collection.createIndex(Indexes.ascending("cnh"));
        collection.createIndex(Indexes.ascending("ativo"));
    }

    public Motorista buscarPorCnh(String cnh) {
        return buscarPorId("cnh", cnh);
    }
    
    public boolean cnhExiste(String cnh) {
        return buscarPorCnh(cnh) != null;
    }
}