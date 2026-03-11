package Atividade3;

public class Main {
    public static void main(String[] args) {
    System.out.println("\n=== Testando Animal ===");
        Animal animal1 = new Animal("Rex", "Cachorro");
        
        System.out.println("Dados do animal:");
        animal1.consultarDados();
        
        System.out.println("\nOu usando obterDados(): " + animal1.obterDados());
        
        // Mudando o nome
        System.out.println("\nMudando o nome para 'Max'");
        animal1.mudarNome("Max");
        animal1.consultarDados();
        
        // Testando validação - nome vazio
        System.out.println("\n=== Testando validação de nome ===");
        try {
            animal1.mudarNome("");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
        
        // Testando validação - nome null
        try {
            animal1.mudarNome(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
        
        // Criando outro animal
        Animal animal2 = new Animal("Miau", "Gato");
        System.out.println("\n" + animal2.obterDados());
    }
}