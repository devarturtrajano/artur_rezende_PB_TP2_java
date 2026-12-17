package br.edu.infnet.biblioteca.model;

import java.time.LocalDate;

public class Reserva {
    private String id;
    private Livro livro;
    private Membro membro;
    private LocalDate dataReserva;
    private boolean ativa;

    public Reserva(String id, Livro livro, Membro membro, LocalDate dataReserva) {
        if (id == null || id.isEmpty()) throw new IllegalArgumentException("ID inválido");
        if (livro == null) throw new IllegalArgumentException("Livro não pode ser nulo");
        if (membro == null) throw new IllegalArgumentException("Membro não pode ser nulo");
        this.id = id;
        this.livro = livro;
        this.membro = membro;
        this.dataReserva = dataReserva;
        this.ativa = true;
    }

    public void cancelar() {
        this.ativa = false;
    }

    public String getId() { return id; }
    public Livro getLivro() { return livro; }
    public Membro getMembro() { return membro; }
    public LocalDate getDataReserva() { return dataReserva; }
    public boolean isAtiva() { return ativa; }
}
