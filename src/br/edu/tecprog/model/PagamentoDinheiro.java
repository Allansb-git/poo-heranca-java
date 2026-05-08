package br.edu.tecprog.model;

public class PagamentoDinheiro implements IPagamento {
    private double valorOriginal;

    public PagamentoDinheiro(double valorOriginal) {
        this.valorOriginal = valorOriginal;
    }

    @Override
    public double calcularPagamento() {
        return this.valorOriginal * 0.90; // Aplica desconto de 10%
    }

    @Override
    public String emitirRecibo() {
        return "--- RECIBO DE DINHEIRO ---\n" +
               "Valor Original: R$ " + this.valorOriginal + "\n" +
               "Desconto (10%): R$ " + (this.valorOriginal * 0.10) + "\n" +
               "Total Pago: R$ " + calcularPagamento() + "\n";
    }
}