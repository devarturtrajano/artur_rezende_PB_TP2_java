package br.edu.infnet.biblioteca.service;

import br.edu.infnet.biblioteca.exception.*;
import br.edu.infnet.biblioteca.model.*;

import java.time.LocalDate;
import java.util.*;

public class BibliotecaService {
    private Map<String, Livro> livros = new HashMap<>();
    private Map<String, Membro> membros = new HashMap<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();
    private List<Multa> multas = new ArrayList<>();
    private Queue<Reserva> reservas = new LinkedList<>();

    private int proximoIdEmprestimo = 1;
    private int proximoIdMulta = 1;
    private int proximoIdReserva = 1;


    public void cadastrarLivro(Usuario operador, Livro livro) {
        validarBibliotecario(operador);
        livros.put(livro.getIsbn(), livro);
    }

    public void cadastrarExemplar(Usuario operador, String isbn, Exemplar exemplar) {
        validarBibliotecario(operador);
        Livro livro = livros.get(isbn);
        if (livro == null) throw new RecursoNaoEncontradoException("Livro não encontrado: " + isbn);
        livro.adicionarExemplar(exemplar);
    }

    public void cadastrarMembro(Usuario operador, Membro membro) {
        validarBibliotecario(operador);
        membros.put(membro.getMatricula(), membro);
    }

    public void regularizarExemplarDanificado(Usuario operador, String codigoPatrimonio, EstadoConservacao novoEstado) {
        validarBibliotecario(operador);
        Exemplar exemplar = buscarExemplarPorCodigo(codigoPatrimonio);
        if (exemplar == null) throw new RecursoNaoEncontradoException("Exemplar não encontrado");
        exemplar.atualizarEstadoConservacao(novoEstado);
    }


    public List<Livro> consultarAcervo(String termo) {
        List<Livro> resultados = new ArrayList<>();
        String busca = termo.toLowerCase();
        for (Livro livro : livros.values()) {
            if (livro.getTitulo().toLowerCase().contains(busca) ||
                livro.getAutor().toLowerCase().contains(busca) ||
                livro.getIsbn().contains(termo)) {
                resultados.add(livro);
            }
        }
        return resultados;
    }


    public Emprestimo registrarEmprestimo(Usuario operador, String matricula, String codigoPatrimonio) {
        validarBibliotecario(operador);

        Membro membro = membros.get(matricula);
        if (membro == null) throw new RecursoNaoEncontradoException("Membro não encontrado");

        int ativos = contarEmprestimosAtivos(membro);
        if (!membro.podeEmprestar(ativos)) {
            throw new LimiteEmprestimosExcedidoException("Membro não pode realizar novo empréstimo (limite atingido ou cadastro inativo)");
        }

        Exemplar exemplar = buscarExemplarPorCodigo(codigoPatrimonio);
        if (exemplar == null) throw new RecursoNaoEncontradoException("Exemplar não encontrado");

        if (!exemplar.estaDisponivelParaEmprestimo()) {
            throw new ExemplarIndisponivelException("Exemplar indisponível ou danificado");
        }

        Emprestimo novo = new Emprestimo("EMP-" + proximoIdEmprestimo++, membro, exemplar, LocalDate.now());
        exemplar.marcarComoEmprestado();
        emprestimos.add(novo);
        return novo;
    }

    public void registrarDevolucao(Usuario operador, String emprestimoId, LocalDate dataDevolucao) {
        validarBibliotecario(operador);

        Emprestimo emp = null;
        for (Emprestimo e : emprestimos) {
            if (e.getId().equals(emprestimoId) && e.estaAtivo()) {
                emp = e;
                break;
            }
        }

        if (emp == null) throw new RecursoNaoEncontradoException("Empréstimo ativo não encontrado");

        long diasAtraso = emp.registrarDevolucao(dataDevolucao);
        emp.getExemplar().marcarComoDisponivel();

        if (diasAtraso > 0) {
            Multa multa = new Multa("MLT-" + proximoIdMulta++, emp.getMembro(), emp);
            multa.calcularValor(diasAtraso, emp.getMembro().calcularValorDiarioMulta());
            multas.add(multa);
            System.out.println("Multa gerada: " + multa.getId() + " - Valor: R$ " + multa.getValor());
        }
    }

    public void solicitarReserva(Membro membro, String isbn) {
        if (!membro.isCadastroAtivo()) throw new ReservaInvalidaException("Cadastro do membro inativo");

        Livro livro = livros.get(isbn);
        if (livro == null) throw new RecursoNaoEncontradoException("Livro não encontrado");


        if (!livro.possuiExemplarEmprestado()) {
            throw new ReservaInvalidaException("Reserva não permitida: há exemplares disponíveis no acervo");
        }

        Reserva reserva = new Reserva("RES-" + proximoIdReserva++, livro, membro, LocalDate.now());
        reservas.add(reserva);
    }

    public void registrarPagamentoMulta(Usuario operador, String multaId) {
        validarBibliotecario(operador);
        for (Multa m : multas) {
            if (m.getId().equals(multaId)) {
                m.registrarPagamento();
                return;
            }
        }
        throw new RecursoNaoEncontradoException("Multa não encontrada");
    }


    private void validarBibliotecario(Usuario u) {
        if (!"BIBLIOTECARIO".equals(u.getPerfilAcesso())) {
            throw new PermissaoNegadaException("Operação restrita a Bibliotecários");
        }
    }

    private Exemplar buscarExemplarPorCodigo(String codigo) {
        for (Livro l : livros.values()) {
            for (Exemplar e : l.getExemplares()) {
                if (e.getCodigoPatrimonio().equals(codigo)) {
                    return e;
                }
            }
        }
        return null;
    }

    private int contarEmprestimosAtivos(Membro m) {
        int cont = 0;
        for (Emprestimo e : emprestimos) {
            if (e.getMembro().equals(m) && e.estaAtivo()) {
                cont++;
            }
        }
        return cont;
    }


    public Map<String, Membro> getMembros() { return membros; }
    public Map<String, Livro> getLivros() { return livros; }
    public List<Multa> getMultas() { return multas; }
    public List<Emprestimo> getEmprestimos() { return emprestimos; }
}
