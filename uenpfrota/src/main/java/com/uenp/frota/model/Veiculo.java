package com.uenp.frota.model;

import org.bson.codecs.pojo.annotations.BsonProperty;

public class Veiculo {
    @BsonProperty("placa")
    private String placa;
    
    @BsonProperty("marca")
    private String marca;
    
    @BsonProperty("modelo")
    private String modelo;
    
    @BsonProperty("ativo")
    private boolean ativo;

    public Veiculo() {
        this.ativo = true;
    }

    public Veiculo(String placa, String marca, String modelo) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.ativo = true;
    }

    // Getters e Setters
    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa.toUpperCase();
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    @Override
    public String toString() {
        return marca + " " + modelo + " - " + placa;
    }
}