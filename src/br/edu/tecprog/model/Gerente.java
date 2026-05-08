package br.edu.tecprog.model;

public class Gerente implements IFuncionario {
	@Override
    public void baterPonto() {
        System.out.println("Gerente batendo o ponto via biometria.");
    }

    // Método específico do Gerente
    public void fecharCaixa() {
        System.out.println("Gerente conferindo valores e fechando o caixa.");
    }
}