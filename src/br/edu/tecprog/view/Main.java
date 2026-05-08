package br.edu.tecprog.view;

import br.edu.tecprog.model.*;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Gerente gerente = new Gerente();
		Vendedor vendedor = new Vendedor();
		Faxineiro faxineiro = new Faxineiro();

		gerente.baterPonto();
		vendedor.baterPonto();
		faxineiro.baterPonto();
		System.out.println();
		gerente.fecharCaixa();
		vendedor.realizarVenda();
		faxineiro.solicitarMaterial();
			}
}