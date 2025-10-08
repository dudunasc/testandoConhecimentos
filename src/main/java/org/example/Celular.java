package org.example;

public class Celular {
    String marca;
    String modelo;
    int bateria;
    boolean ligado;

    void status(){
    System.out.println("A marca do celular é: " + this.marca);
        System.out.println("De modelo: " + this.modelo);
        System.out.println("A bateria está em " + this.bateria + "%");
        System.out.println("Celular funcionando: " + this.ligado);
    }

    void abrirZap(){
        if(this.ligado == true){
            System.out.println("Você pode usar");
        }else{
            System.out.println("Celular com peças falsas");
        }
    }

    void ligar(){
        this.ligado = true;
    }

    void desligar(){
        this.ligado = false;
    }


}



