package br.edu.infnet.biblioteca.model;

public class Aluno extends Membro {
    private String curso;

    public Aluno(String id, String nome, String matricula, String curso) {
        super(id, nome, matricula);
        this.curso = curso;
    }

    @Override
    public double calcularValorDiarioMulta() { return 2.50; }

    public String getCurso() { return curso; }
}
