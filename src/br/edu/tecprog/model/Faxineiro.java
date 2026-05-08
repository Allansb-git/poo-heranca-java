package br.edu.tecprog.model;

public class Faxineiro implements IFuncionario {
    @Override
    public void baterPonto() {
        System.out.println("Faxineiro batendo o ponto no cartão magnético.");
    }

    // Método específico do Faxineiro
    public void solicitarMaterial() {
        System.out.println("Faxineiro solicitando produtos de limpeza ao almoxarifado.");
    }
}