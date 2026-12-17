package br.edu.infnet.biblioteca.model;

public class Professor extends Membro {
    private String departamento;

    public Professor(String id, String nome, String matricula, String departamento) {
        super(id, nome, matricula);
        this.departamento = departamento;
    }

    @Override
    public double calcularValorDiarioMulta() { return 1.50; }

    public String getDepartamento() { return departamento; }
}
