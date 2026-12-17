package br.edu.infnet.biblioteca.model;

public class Funcionario extends Membro {
    private String setor;

    public Funcionario(String id, String nome, String matricula, String setor) {
        super(id, nome, matricula);
        this.setor = setor;
    }

    @Override
    public double calcularValorDiarioMulta() { return 2.00; }

    public String getSetor() { return setor; }
}
