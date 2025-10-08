package org.example;

public class Bateria {
    String marca;
    int porcentagem;

    public Bateria(String marca, int porcentagem) {
        this.marca = marca;
        this.porcentagem = porcentagem;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getPorcentagem() {
        return porcentagem;
    }

    public void setPorcentagem(int porcentagem) {
        this.porcentagem = porcentagem;
    }
}
