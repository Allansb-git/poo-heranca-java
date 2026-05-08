package br.edu.tecprog.view;

import br.edu.tecprog.model.*;

public class TestePagamento {
    public static void main(String[] args) {
        double valorVenda = 100.00;

        // Simulação de pagamento com cartão
        PagamentoCartao pgtoCartao = new PagamentoCartao(valorVenda);
        System.out.println(pgtoCartao.emitirRecibo());

        // Simulação de pagamento com dinheiro
        PagamentoDinheiro pgtoDinheiro = new PagamentoDinheiro(valorVenda);
        System.out.println(pgtoDinheiro.emitirRecibo());
    }
}
