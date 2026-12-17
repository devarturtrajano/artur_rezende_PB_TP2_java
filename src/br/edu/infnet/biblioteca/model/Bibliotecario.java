package br.edu.infnet.biblioteca.model;

public class Bibliotecario extends Usuario {
    private String registroFuncional;

    public Bibliotecario(String id, String nome, String registroFuncional) {
        super(id, nome);
        if (registroFuncional == null || registroFuncional.isEmpty())
            throw new IllegalArgumentException("Registro funcional inválido");
        this.registroFuncional = registroFuncional;
    }

    @Override
    public String getPerfilAcesso() {
        return "BIBLIOTECARIO";
    }

    public String getRegistroFuncional() { return registroFuncional; }
}
