package com.uenp.frota.model;

import org.bson.codecs.pojo.annotations.BsonProperty;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Emprestimo {
    @BsonProperty("_id")
    private String id;
    
    @BsonProperty("veiculoPlaca")
    private String veiculoPlaca;
    
    @BsonProperty("motoristaCnh")
    private String motoristaCnh;
    
    @BsonProperty("operadorCodigo")
    private String operadorCodigo;
    
    @BsonProperty("dataRetirada")
    private LocalDateTime dataRetirada;
    
    @BsonProperty("dataDevolucao")
    private LocalDateTime dataDevolucao;
    
    @BsonProperty("finalizado")
    private boolean finalizado;

    public Emprestimo() {
        this.dataRetirada = LocalDateTime.now();
        this.finalizado = false;
    }

    public Emprestimo(String veiculoPlaca, String motoristaCnh, String operadorCodigo) {
        this.veiculoPlaca = veiculoPlaca;
        this.motoristaCnh = motoristaCnh;
        this.operadorCodigo = operadorCodigo;
        this.dataRetirada = LocalDateTime.now();
        this.finalizado = false;
    }

    // Getters e Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getVeiculoPlaca() {
        return veiculoPlaca;
    }

    public void setVeiculoPlaca(String veiculoPlaca) {
        this.veiculoPlaca = veiculoPlaca;
    }

    public String getMotoristaCnh() {
        return motoristaCnh;
    }

    public void setMotoristaCnh(String motoristaCnh) {
        this.motoristaCnh = motoristaCnh;
    }

    public String getOperadorCodigo() {
        return operadorCodigo;
    }

    public void setOperadorCodigo(String operadorCodigo) {
        this.operadorCodigo = operadorCodigo;
    }

    public LocalDateTime getDataRetirada() {
        return dataRetirada;
    }

    public void setDataRetirada(LocalDateTime dataRetirada) {
        this.dataRetirada = dataRetirada;
    }

    public LocalDateTime getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDateTime dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public boolean isFinalizado() {
        return finalizado;
    }

    public void setFinalizado(boolean finalizado) {
        this.finalizado = finalizado;
    }
    
    public void finalizar() {
        this.dataDevolucao = LocalDateTime.now();
        this.finalizado = true;
    }
    
    public String getDataRetiradaFormatada() {
        if (dataRetirada != null) {
            return dataRetirada.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        }
        return "";
    }
    
    public String getDataDevolucaoFormatada() {
        if (dataDevolucao != null) {
            return dataDevolucao.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        }
        return "";
    }
    
    @Override
    public String toString() {
        return "Veículo: " + veiculoPlaca + 
               " | Motorista: " + motoristaCnh + 
               " | Retirada: " + getDataRetiradaFormatada();
    }
}