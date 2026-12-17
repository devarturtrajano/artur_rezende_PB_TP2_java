package br.edu.infnet.biblioteca.app;

import br.edu.infnet.biblioteca.exception.*;
import br.edu.infnet.biblioteca.model.*;
import br.edu.infnet.biblioteca.service.BibliotecaService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class BibliotecaApp {
    private static BibliotecaService service = new BibliotecaService();
    private static Scanner scanner = new Scanner(System.in);
    private static Bibliotecario admin;

    public static void main(String[] args) {
        inicializarDados();

        boolean rodando = true;
        while (rodando) {
            exibirMenu();
            try {
                int opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1:
                        consultarAcervo();
                        break;
                    case 0:
                        rodando = false;
                        System.out.println("Saindo...");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Por favor, digite um número.");
            } catch (Exception e) {
                System.out.println("Erro inesperado: " + e.getMessage());
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("1. Consultar Acervo");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void inicializarDados() {

        admin = new Bibliotecario("U-001", "Ana Silva", "REG-123");
        service.cadastrarMembro(admin, new Aluno("M-001", "Carlos Aluno", "ALU-101", "Engenharia"));
        service.cadastrarMembro(admin, new Professor("M-002", "Dra. Maria", "PRF-201", "Matemática"));
        service.cadastrarMembro(admin, new Funcionario("M-003", "João Técnico", "FNC-301", "TI"));

        Livro l1 = new Livro("978-1", "Java para Iniciantes", "Herbert Schildt");
        service.cadastrarLivro(admin, l1);
        service.cadastrarExemplar(admin, "978-1", new Exemplar("PAT-001", l1, EstadoConservacao.BOM));
        service.cadastrarExemplar(admin, "978-1", new Exemplar("PAT-002", l1, EstadoConservacao.REGULAR));

        Livro l2 = new Livro("978-2", "Clean Code", "Robert Martin");
        service.cadastrarLivro(admin, l2);
        service.cadastrarExemplar(admin, "978-2", new Exemplar("PAT-003", l2, EstadoConservacao.DANIFICADO));

        Livro l3 = new Livro("978-3", "Design Patterns", "GoF");
        service.cadastrarLivro(admin, l3);
        service.cadastrarExemplar(admin, "978-3", new Exemplar("PAT-004", l3, EstadoConservacao.BOM));
    }

    private static void consultarAcervo() {
        System.out.print("Digite o título, autor ou ISBN: ");
        String termo = scanner.nextLine();
        List<Livro> livros = service.consultarAcervo(termo);
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro encontrado.");
        } else {
            for (Livro l : livros) {
                System.out.printf("Livro: %s | Autor: %s | ISBN: %s%n", l.getTitulo(), l.getAutor(), l.getIsbn());
            }
        }
    }
}
