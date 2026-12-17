package br.edu.infnet.biblioteca.model;

import java.util.ArrayList;
import java.util.List;

public class Livro {
    private String isbn;
    private String titulo;
    private String autor;
    private List<Exemplar> exemplares;

    public Livro(String isbn, String titulo, String autor) {
        if (isbn == null || isbn.isEmpty()) throw new IllegalArgumentException("ISBN inválido");
        if (titulo == null || titulo.isEmpty()) throw new IllegalArgumentException("Título inválido");
        if (autor == null || autor.isEmpty()) throw new IllegalArgumentException("Autor inválido");
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.exemplares = new ArrayList<>();
    }

    public void adicionarExemplar(Exemplar exemplar) {
        this.exemplares.add(exemplar);
    }

    public boolean possuiExemplarEmprestado() {
        for (Exemplar e : exemplares) {
            if (e.getStatus() == StatusExemplar.EMPRESTADO) {
                return true;
            }
        }
        return false;
    }

    public boolean possuiExemplarDisponivel() {
        for (Exemplar e : exemplares) {
            if (e.estaDisponivelParaEmprestimo()) {
                return true;
            }
        }
        return false;
    }

    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public List<Exemplar> getExemplares() { return exemplares; }
}
