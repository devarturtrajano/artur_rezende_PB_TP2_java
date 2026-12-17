package br.edu.infnet.biblioteca.model;

public abstract class Usuario {
    private String id;
    private String nome;

    public Usuario(String id, String nome) {
        if (id == null || id.isEmpty()) throw new IllegalArgumentException("ID inválido");
        if (nome == null || nome.isEmpty()) throw new IllegalArgumentException("Nome inválido");
        this.id = id;
        this.nome = nome;
    }

    public abstract String getPerfilAcesso();

    public String getId() { return id; }
    public String getNome() { return nome; }
}
