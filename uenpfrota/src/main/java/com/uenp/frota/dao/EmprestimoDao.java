package com.uenp.frota.dao;

import com.uenp.frota.model.Emprestimo;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Indexes;
import com.mongodb.client.model.Sorts;
import org.bson.conversions.Bson;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class EmprestimoDao extends Dao<Emprestimo> {
    public EmprestimoDao() {
        super(Emprestimo.class);
    }

    @Override
    protected void criarIndices() {
        collection.createIndex(Indexes.ascending("veiculoPlaca"));
        collection.createIndex(Indexes.ascending("motoristaCnh"));
        collection.createIndex(Indexes.descending("dataRetirada"));
        collection.createIndex(Indexes.ascending("finalizado"));
    }

    public List<Emprestimo> buscarPorVeiculo(String placa) {
        return filtrar(Filters.eq("veiculoPlaca", placa.toUpperCase()));
    }
    
    public List<Emprestimo> buscarPorMotorista(String cnh) {
        return filtrar(Filters.eq("motoristaCnh", cnh));
    }
    
    public List<Emprestimo> buscarPorData(LocalDate data) {
        LocalDateTime inicio = data.atStartOfDay();
        LocalDateTime fim = data.plusDays(1).atStartOfDay();
        
        Bson filtro = Filters.and(
            Filters.gte("dataRetirada", inicio),
            Filters.lt("dataRetirada", fim)
        );
        
        return filtrar(filtro);
    }
    
    public List<Emprestimo> listarEmprestimosAtivos() {
        return filtrar(Filters.eq("finalizado", false));
    }
    
    public List<Emprestimo> listarPorVeiculoOrdenado(String placa) {
        List<Emprestimo> lista = new ArrayList<>();
        collection.find(Filters.eq("veiculoPlaca", placa.toUpperCase()))
                  .sort(Sorts.ascending("dataRetirada"))
                  .forEach(lista::add);
        return lista;
    }
    
    public Emprestimo buscarEmprestimoAtivoPorVeiculo(String placa) {
        Bson filtro = Filters.and(
            Filters.eq("veiculoPlaca", placa.toUpperCase()),
            Filters.eq("finalizado", false)
        );
        
        return collection.find(filtro).first();
    }
    
    public List<Emprestimo> buscarTodosOrdenadosPorData() {
        List<Emprestimo> lista = new ArrayList<>();
        collection.find().sort(Sorts.descending("dataRetirada")).forEach(lista::add);
        return lista;
    }
}