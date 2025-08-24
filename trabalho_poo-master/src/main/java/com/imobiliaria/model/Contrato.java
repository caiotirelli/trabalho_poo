package com.imobiliaria.model;

public class Contrato {
    private int id;
    private int idImovel;
    private int idCliente;
    private String dataInicio;
    private String dataFim;
    private double valorAluguel;
    private boolean ativo;

    public Contrato(int id, int idImovel, int idCliente, String dataInicio, String dataFim, double valorAluguel, boolean ativo) {
        this.id = id;
        this.idImovel = idImovel;
        this.idCliente = idCliente;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.valorAluguel = valorAluguel;
        this.ativo = ativo;
    }

    public Contrato(int idImovel, int idCliente, String dataInicio, String dataFim, double valorAluguel, boolean ativo) {
        this.idImovel = idImovel;
        this.idCliente = idCliente;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.valorAluguel = valorAluguel;
        this.ativo = ativo;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdImovel() {
        return idImovel;
    }

    public void setIdImovel(int idImovel) {
        this.idImovel = idImovel;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(String dataInicio) {
        this.dataInicio = dataInicio;
    }

    public String getDataFim() {
        return dataFim;
    }

    public void setDataFim(String dataFim) {
        this.dataFim = dataFim;
    }

    public double getValorAluguel() {
        return valorAluguel;
    }

    public void setValorAluguel(double valorAluguel) {
        this.valorAluguel = valorAluguel;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    @Override
    public String toString() {
        return "Contrato{" +
               "id=" + id +
               ", idImovel=" + idImovel +
               ", idCliente=" + idCliente +
               ", dataInicio=\'" + dataInicio + "\\'" +
               ", dataFim=\'" + dataFim + "\\'" +
               ", valorAluguel=" + valorAluguel +
               ", ativo=" + ativo +
               "}";
    }
}


