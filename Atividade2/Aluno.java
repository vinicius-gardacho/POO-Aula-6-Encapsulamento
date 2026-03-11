package Atividade2;
public class Aluno {
    private String nome;
    private double nota;

    public Aluno(String nome) {
        this.nome = nome;
        this.nota = 0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double consultarNota() {
        return nota;
    }

    public void adicionarNota(double novaNota) {
        if (novaNota < 0) {
            throw new IllegalArgumentException("A nota não pode ser negativa!");
        }
        if (novaNota > 10) {
            throw new IllegalArgumentException("A nota não pode ser maior que 10!");
        }
        this.nota += novaNota;
        if (this.nota > 10) {
            this.nota = 10;
            System.out.println("Nota ultrapassou 10. Nota ajustada para 10.");
        }
    }

    public void retirarNota(double notaRetirada) {
        if (notaRetirada < 0) {
            throw new IllegalArgumentException("A nota a retirar não pode ser negativa!");
        }
        if (notaRetirada > this.nota) {
            throw new IllegalArgumentException("Não há nota suficiente para retirar!");
        }
        this.nota -= notaRetirada;
    }
}
