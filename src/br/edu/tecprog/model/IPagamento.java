package br.edu.tecprog.model;

public interface IPagamento {
    double calcularPagamento();
    String emitirRecibo();
}