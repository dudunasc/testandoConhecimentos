package org.example;

public class Main {
    public static void main(String[] args) {
        Celular iphone = new Celular();
        iphone.marca = "Apple";
        iphone.modelo = "12 Pro Max";
        iphone.bateria = 82;
        iphone.desligar();
        iphone.status();
        iphone.abrirZap();
    }

}