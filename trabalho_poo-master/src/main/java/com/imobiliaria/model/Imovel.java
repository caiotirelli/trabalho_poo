package com.imobiliaria.model;

public class Imovel {
    private int id;
    private String endereco;
    private String tipo;
    private int quartos;
    private int banheiros;
    private double area;
    private double valorAluguelSugerido;
    private boolean disponivel;

    public Imovel(int id, String endereco, String tipo, int quartos, int banheiros, double area, double valorAluguelSugerido, boolean disponivel) {
        this.id = id;
        this.endereco = endereco;
        this.tipo = tipo;
        this.quartos = quartos;
        this.banheiros = banheiros;
        this.area = area;
        this.valorAluguelSugerido = valorAluguelSugerido;
        this.disponivel = disponivel;
    }

    public Imovel(String endereco, String tipo, int quartos, int banheiros, double area, double valorAluguelSugerido, boolean disponivel) {
        this.endereco = endereco;
        this.tipo = tipo;
        this.quartos = quartos;
        this.banheiros = banheiros;
        this.area = area;
        this.valorAluguelSugerido = valorAluguelSugerido;
        this.disponivel = disponivel;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getQuartos() {
        return quartos;
    }

    public void setQuartos(int quartos) {
        this.quartos = quartos;
    }

    public int getBanheiros() {
        return banheiros;
    }

    public void setBanheiros(int banheiros) {
        this.banheiros = banheiros;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public double getValorAluguelSugerido() {
        return valorAluguelSugerido;
    }

    public void setValorAluguelSugerido(double valorAluguelSugerido) {
        this.valorAluguelSugerido = valorAluguelSugerido;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        return "Imovel{" +
               "id=" + id +
               ", endereco='" + endereco + '\'' +
               ", tipo='" + tipo + '\'' +
               ", quartos=" + quartos +
               ", banheiros=" + banheiros +
               ", area=" + area +
               ", valorAluguelSugerido=" + valorAluguelSugerido +
               ", disponivel=" + disponivel +
               '}';
    }
}


