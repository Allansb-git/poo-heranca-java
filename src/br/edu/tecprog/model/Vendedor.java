package br.edu.tecprog.model;

public class Vendedor implements IFuncionario {
	@Override
    public void baterPonto() {
        System.out.println("Vendedor batendo o ponto no sistema.");
    }

    // Método específico do Vendedor
    public void realizarVenda() {
        System.out.println("Vendedor registrando uma nova venda no sistema.");
    }
}