package Atividade2;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n=== Testando Aluno ===");
        Aluno aluno1 = new Aluno("João Silva");
        
        // Adicionando notas válidas
        System.out.println("\nAdicionando notas para " + aluno1.getNome());
        aluno1.adicionarNota(7.5);
        System.out.println("Nota após adicionar 7.5: " + aluno1.consultarNota());
        
        aluno1.adicionarNota(2.0);
        System.out.println("Nota após adicionar 2.0: " + aluno1.consultarNota());
        
        // Retirando nota
        System.out.println("\nRetirando 3.0 de nota");
        aluno1.retirarNota(3.0);
        System.out.println("Nota após retirar 3.0: " + aluno1.consultarNota());
        
        // Testando validação - nota negativa
        System.out.println("\n=== Testando validações ===");
        try {
            aluno1.adicionarNota(-5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
        
        // Testando validação - nota maior que 10
        try {
            aluno1.adicionarNota(15.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
        
        // Testando validação - retirar mais do que tem
        try {
            aluno1.retirarNota(100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
    }
}
