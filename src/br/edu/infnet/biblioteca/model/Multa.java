package br.edu.infnet.biblioteca.model;

public class Multa {
    private String id;
    private Membro membro;
    private Emprestimo emprestimo;
    private double valor;
    private boolean paga;

    public Multa(String id, Membro membro, Emprestimo emprestimo) {
        if (id == null || id.isEmpty()) throw new IllegalArgumentException("ID inválido");
        if (membro == null) throw new IllegalArgumentException("Membro não pode ser nulo");
        if (emprestimo == null) throw new IllegalArgumentException("Emprestimo não pode ser nulo");
        this.id = id;
        this.membro = membro;
        this.emprestimo = emprestimo;
        this.valor = 0.0;
        this.paga = false;
    }

    public void calcularValor(long diasAtraso, double taxaDiaria) {
        this.valor = diasAtraso * taxaDiaria;
    }

    public void registrarPagamento() {
        this.paga = true;
    }

    public String getId() { return id; }
    public Membro getMembro() { return membro; }
    public Emprestimo getEmprestimo() { return emprestimo; }
    public double getValor() { return valor; }
    public boolean isPaga() { return paga; }
}
