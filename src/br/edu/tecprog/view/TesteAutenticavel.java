package br.edu.tecprog.view;

import java.util.Scanner;

import br.edu.tecprog.model.SistemaDeSeguranca;

public class TesteAutenticavel {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in); // Comando de entrada
		SistemaDeSeguranca sistema = new SistemaDeSeguranca();

		// Laço de repetição: executa enquanto não estiver autenticado
		while (!sistema.isAutenticado()) {
			System.out.println("--- ACESSO AO SISTEMA ---");
			System.out.print("Digite o usuário: ");
			String user = ler.nextLine();

			System.out.print("Digite a senha: ");
			String pass = ler.nextLine();

			if (sistema.login(user, pass)) {
				System.out.println("Bem-vindo, admin! Acesso concedido.");
			} else {
				System.out.println("Usuário ou senha incorretos. Tente novamente.");
			}
		}

		// Simulação de logout
		while (true) {
		    System.out.print("\nDeseja fazer logout? (s/n): ");
		    String opcao = ler.nextLine();
		    if (opcao.equalsIgnoreCase("s")) {
		        sistema.logout();
		        break; 
		    } 
		    if (opcao.equalsIgnoreCase("n")) {
		        System.out.println("Retornando ao menu...");
		    } else {
		        System.out.println("Por favor, responda apenas 's' ou 'n'.");
		    }
		}

		ler.close();
	}
}