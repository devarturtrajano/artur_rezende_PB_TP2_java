package br.edu.infnet.biblioteca.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private String id;
    private Membro membro;
    private Exemplar exemplar;
    private LocalDate dataRetirada;
    private LocalDate prazoDevolucao;
    private LocalDate dataEfetivaDevolucao;

    public Emprestimo(String id, Membro membro, Exemplar exemplar, LocalDate dataRetirada) {
        if (id == null || id.isEmpty()) throw new IllegalArgumentException("ID inválido");
        if (membro == null) throw new IllegalArgumentException("Membro não pode ser nulo");
        if (exemplar == null) throw new IllegalArgumentException("Exemplar não pode ser nulo");
        this.id = id;
        this.membro = membro;
        this.exemplar = exemplar;
        this.dataRetirada = dataRetirada;
        this.prazoDevolucao = dataRetirada.plusDays(14);
        this.dataEfetivaDevolucao = null;
    }

    public boolean estaAtivo() {
        return dataEfetivaDevolucao == null;
    }

    public long registrarDevolucao(LocalDate dataDevolucao) {
        this.dataEfetivaDevolucao = dataDevolucao;
        if (dataDevolucao.isAfter(prazoDevolucao)) {
            return ChronoUnit.DAYS.between(prazoDevolucao, dataDevolucao);
        }
        return 0;
    }

    public String getId() { return id; }
    public Membro getMembro() { return membro; }
    public Exemplar getExemplar() { return exemplar; }
    public LocalDate getDataRetirada() { return dataRetirada; }
    public LocalDate getPrazoDevolucao() { return prazoDevolucao; }
    public LocalDate getDataEfetivaDevolucao() { return dataEfetivaDevolucao; }
}
