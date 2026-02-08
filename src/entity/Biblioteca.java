package entity;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private static List<Livro> livros =  new ArrayList<>();
    private static List<Autor> autores = new ArrayList<>();
    private static List<Emprestimo> emprestimos =  new ArrayList<>();


    public static List<Livro> getLivros() {
        return livros;
    }

    public static void setLivros(List<Livro> livros) {
        Biblioteca.livros = livros;
    }

    public static List<Autor> getAutores() {
        return autores;
    }

    public static void setAutores(List<Autor> autores) {
        Biblioteca.autores = autores;
    }

    public static List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public static void setEmprestimos(List<Emprestimo> emprestimos) {
        Biblioteca.emprestimos = emprestimos;
    }
}
