package br.edu.infnet.biblioteca.model;

public abstract class Membro extends Usuario {
    public static final int LIMITE_EMPRESTIMOS_ATIVOS = 3;
    private String matricula;
    private boolean cadastroAtivo;

    public Membro(String id, String nome, String matricula) {
        super(id, nome);
        if (matricula == null || matricula.isEmpty())
            throw new IllegalArgumentException("Matrícula inválida");
        this.matricula = matricula;
        this.cadastroAtivo = true;
    }

    public boolean podeEmprestar(int emprestimosAtivos) {
        return cadastroAtivo && emprestimosAtivos < LIMITE_EMPRESTIMOS_ATIVOS;
    }

    public abstract double calcularValorDiarioMulta();

    @Override
    public String getPerfilAcesso() {
        return "MEMBRO";
    }

    public String getMatricula() { return matricula; }
    public boolean isCadastroAtivo() { return cadastroAtivo; }
    public void setCadastroAtivo(boolean cadastroAtivo) { this.cadastroAtivo = cadastroAtivo; }
}
