package Atividade1;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro();
        Livro livro2 = new Livro();
        
        livro1.setTitulo("O Senhor dos Anéis");
        livro1.setAutor("J.R.R. Tolkien");
        livro1.setAno(1954);

        livro2.setTitulo("1984");
        livro2.setAutor("George Orwell");
        livro2.setAno(1949);
        
        System.out.println("=== Livro 1 ===");
        System.out.println("Título: " + livro1.getTitulo());
        System.out.println("Autor: " + livro1.getAutor());
        System.out.println("Ano: " + livro1.getAno());
        
        System.out.println("\n=== Livro 2 ===");
        System.out.println("Título: " + livro2.getTitulo());
        System.out.println("Autor: " + livro2.getAutor());
        System.out.println("Ano: " + livro2.getAno());
        
        System.out.println("\n=== Testando validação Livro ===");
        try {
            Livro livro3 = new Livro();
            livro3.setAno(-2000);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }


        //aluno
        // Testando classe Aluno
        

        // Testando classe Animal
        
    }
}
