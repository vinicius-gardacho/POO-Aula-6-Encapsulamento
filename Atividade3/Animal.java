package Atividade3;
public class Animal {
    private String nome;
    private String especie;

    public Animal(String nome, String especie) {
        this.nome = nome;
        this.especie = especie;
    }

    public void consultarDados() {
        System.out.println("Nome: " + nome + " | Espécie: " + especie);
    }

    public String obterDados() {
        return "Nome: " + nome + " | Espécie: " + especie;
    }

    public void mudarNome(String novoNome) {
        if (novoNome == null || novoNome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio!");
        }
        this.nome = novoNome;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecie() {
        return especie;
    }
}
