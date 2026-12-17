package br.edu.infnet.biblioteca.model;

public class Exemplar {
    private String codigoPatrimonio;
    private Livro livro;
    private EstadoConservacao estado;
    private StatusExemplar status;

    public Exemplar(String codigoPatrimonio, Livro livro, EstadoConservacao estado) {
        if (codigoPatrimonio == null || codigoPatrimonio.isEmpty())
            throw new IllegalArgumentException("Código de patrimônio inválido");
        if (livro == null) throw new IllegalArgumentException("Livro não pode ser nulo");
        this.codigoPatrimonio = codigoPatrimonio;
        this.livro = livro;
        this.estado = estado;
        this.status = StatusExemplar.DISPONIVEL;
    }

    public boolean estaDisponivelParaEmprestimo() {
        return status == StatusExemplar.DISPONIVEL && estado != EstadoConservacao.DANIFICADO;
    }

    public void marcarComoEmprestado() {
        this.status = StatusExemplar.EMPRESTADO;
    }

    public void marcarComoDisponivel() {
        this.status = StatusExemplar.DISPONIVEL;
    }

    public void atualizarEstadoConservacao(EstadoConservacao estado) {
        this.estado = estado;
    }

    public String getCodigoPatrimonio() { return codigoPatrimonio; }
    public Livro getLivro() { return livro; }
    public EstadoConservacao getEstado() { return estado; }
    public StatusExemplar getStatus() { return status; }
}
