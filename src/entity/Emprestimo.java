package entity;

import Utils.FormataData;
import java.time.LocalDate;

public class Emprestimo {
    private final Long id = (long)(Math.random() * 100) + 1;
    private Livro livro;
    private String nomeCliente;
    private LocalDate dataDeEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(Livro livro, String nomeCliente, LocalDate dataDeEmprestimo, LocalDate dataDevolucao) {
        this.livro = livro;
        this.nomeCliente = nomeCliente;
        this.dataDeEmprestimo = dataDeEmprestimo;
        this.dataDevolucao = dataDevolucao;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public LocalDate getDataDeEmprestimo() {
        return dataDeEmprestimo;
    }

    public void setDataDeEmprestimo(LocalDate dataDeEmprestimo) {
        this.dataDeEmprestimo = dataDeEmprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    @Override
    public String toString() {
        return  "Livro: " + livro.getTitulo() + "\n" +
                "Nome: " + nomeCliente + "\n" +
                "Data do empréstimo: " + FormataData.formataData(dataDeEmprestimo) + "\n" +
                "Data de devolução: " + FormataData.formataData(dataDevolucao) + "\n";
    }
}
