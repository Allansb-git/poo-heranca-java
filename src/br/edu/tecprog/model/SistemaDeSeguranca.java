package br.edu.tecprog.model;

public class SistemaDeSeguranca implements IAutenticavel {
    // Valores de credenciais definidos conforme solicitado
    private final String USUARIO_CORRETO = "admin";
    private final String SENHA_CORRETA = "1234";
    private boolean autenticado = false; // Armazena o estado de autenticação

    @Override
    public boolean login(String usuario, String senha) {
        // Lógica de verificação usando estrutura de condição if/else
        if (USUARIO_CORRETO.equals(usuario) && SENHA_CORRETA.equals(senha)) {
            this.autenticado = true;
            return true;
        }
        this.autenticado = false;
        return false;
    }

    @Override
    public void logout() {
        this.autenticado = false;
        System.out.println("Sessão encerrada. Logout realizado.");
    }

    // Método auxiliar para verificar o estado atual
    public boolean isAutenticado() {
        return autenticado;
    }
}