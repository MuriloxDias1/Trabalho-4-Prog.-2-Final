package com.uenp.frota.dao;

import com.uenp.frota.model.Veiculo;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Indexes;

public class VeiculoDao extends Dao<Veiculo> {
    public VeiculoDao() {
        super(Veiculo.class);
    }

    @Override
    protected void criarIndices() {
        collection.createIndex(Indexes.ascending("placa"));
        collection.createIndex(Indexes.ascending("ativo"));
    }

    public Veiculo buscarPorPlaca(String placa) {
        return buscarPorId("placa", placa.toUpperCase());
    }
    
    public boolean placaExiste(String placa) {
        return buscarPorPlaca(placa) != null;
    }
    
    public List<Veiculo> buscarDisponiveis() {
        return filtrar(Filters.eq("ativo", true));
    }
}