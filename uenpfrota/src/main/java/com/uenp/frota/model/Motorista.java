package com.uenp.frota.model;

import org.bson.codecs.pojo.annotations.BsonProperty;

public class Motorista {
    @BsonProperty("cnh")
    private String cnh;
    
    @BsonProperty("nome")
    private String nome;
    
    @BsonProperty("endereco")
    private String endereco;
    
    @BsonProperty("setor")
    private String setor;
    
    @BsonProperty("ativo")
    private boolean ativo;

    public Motorista() {
        this.ativo = true;
    }

    public Motorista(String cnh, String nome, String endereco, String setor) {
        this.cnh = cnh;
        this.nome = nome;
        this.endereco = endereco;
        this.setor = setor;
        this.ativo = true;
    }

    // Getters e Setters
    public String getCnh() {
        return cnh;
    }

    public void setCnh(String cnh) {
        this.cnh = cnh;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    @Override
    public String toString() {
        return nome + " (" + cnh + ") - " + setor;
    }
}