package br.edu.tecprog.model;

public interface IAutenticavel {
	 // Métodos abstratos que definem o comportamento obrigatório
    boolean login(String usuario, String senha);
    void logout();
}
