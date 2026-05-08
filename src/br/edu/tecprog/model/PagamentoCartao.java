package br.edu.tecprog.model;

public class PagamentoCartao implements IPagamento {
    private double valorOriginal;

    // Construtor para inicializar o valor do pagamento
    public PagamentoCartao(double valorOriginal) {
        this.valorOriginal = valorOriginal;
    }

    @Override
    public double calcularPagamento() {
        return this.valorOriginal * 1.05; // Adiciona taxa de 5%
    }

    @Override
    public String emitirRecibo() {
        return "--- RECIBO DE CARTÃO ---\n" +
               "Valor Original: R$ " + this.valorOriginal + "\n" +
               "Taxa (5%): R$ " + (this.valorOriginal * 0.05) + "\n" +
               "Total Pago: R$ " + calcularPagamento() + "\n";
    }
}