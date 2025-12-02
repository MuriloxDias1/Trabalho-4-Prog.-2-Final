package com.uenp.frota.model;

import org.bson.codecs.pojo.annotations.BsonProperty;

public class Operador {
    @BsonProperty("codigo")
    private String codigo;
    
    @BsonProperty("nome")
    private String nome;
    
    @BsonProperty("login")
    private String login;
    
    @BsonProperty("senha")
    private String senha;
    
    @BsonProperty("ativo")
    private boolean ativo;

    public Operador() {
        this.ativo = true;
    }

    public Operador(String codigo, String nome, String login, String senha) {
        this.codigo = codigo;
        this.nome = nome;
        this.login = login;
        this.senha = senha;
        this.ativo = true;
    }

    // Getters e Setters
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public boolean autenticar(String senha) {
        return this.senha.equals(senha);
    }
    
    @Override
    public String toString() {
        return nome + " (" + login + ")";
    }
}