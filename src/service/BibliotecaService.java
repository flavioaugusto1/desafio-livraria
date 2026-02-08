package service;

import entity.Autor;
import entity.Biblioteca;
import entity.Livro;

import java.time.LocalDate;
import java.util.List;

public class BibliotecaService {
    public static void adicionarLivros(){
        Biblioteca.setLivros(List.of(
                new Livro(
                        1L,
                        "Clean Code",
                        new Autor(1L, "Robert C. Martin", LocalDate.of(1952, 12, 5)),
                        true,
                        LocalDate.of(2024, 1, 10),
                        LocalDate.of(2024, 1, 10)
                ),
                new Livro(
                        2L,
                        "Arquitetura Limpa",
                        new Autor(2L, "Robert C. Martin", LocalDate.of(1952, 12, 5)),
                        false,
                        LocalDate.of(2024, 2, 5),
                        LocalDate.of(2024, 3, 1)
                ),
                new Livro(
                        3L,
                        "O Programador Pragmático",
                        new Autor(3L, "Andrew Hunt", LocalDate.of(1964, 1, 1)),
                        true,
                        LocalDate.of(2024, 3, 12),
                        LocalDate.of(2024, 3, 12)
                ),
                new Livro(
                        4L,
                        "Refatoração",
                        new Autor(4L, "Martin Fowler", LocalDate.of(1963, 12, 18)),
                        true,
                        LocalDate.of(2024, 4, 8),
                        LocalDate.of(2024, 4, 20)
                ),
                new Livro(
                        5L,
                        "Domain-Driven Design",
                        new Autor(5L, "Eric Evans", LocalDate.of(1965, 9, 25)),
                        false,
                        LocalDate.of(2024, 5, 15),
                        LocalDate.of(2024, 6, 2)
                ),
                new Livro(
                        5L,
                        "Clean Arch",
                        new Autor(1L, "Robert C. Martin", LocalDate.of(1952, 12, 5)),
                        true,
                        LocalDate.of(2024, 1, 10),
                        LocalDate.of(2024, 1, 10)
                )));
    }

    public static void adicionarAutores(){
        Biblioteca.setAutores(List.of(
                new Autor(
                        1L,
                        "Robert C. Martin",
                        LocalDate.of(1952, 12, 5)
                ),
                new Autor(
                        2L,
                        "Andrew Hunt",
                        LocalDate.of(1964, 1, 1)
                ),
                new Autor(
                        3L,
                        "Martin Fowler",
                        LocalDate.of(1963, 12, 18)
                ),
                new Autor(
                        4L,
                        "Eric Evans",
                        LocalDate.of(1965, 9, 25)
                ),
                new Autor(
                        5L,
                        "Joshua Bloch",
                        LocalDate.of(1961, 8, 28)
                )
        ));
    }

    public static Livro buscaLivroPorId(long id){
        return Biblioteca.getLivros().stream().filter(livro -> livro.getId() == id).findFirst().orElse(null);
    }

    public static List<Livro> buscarLivroPorNome(String nome){
        return Biblioteca.getLivros()
                .stream()
                .filter(livro -> livro
                        .getTitulo()
                        .toLowerCase()
                        .contains(nome))
                .toList();
    }

    public static void listarLivrosAtivos(){
        Biblioteca.getLivros().stream().filter(Livro::isDisponivel).forEach(System.out::println);
    }
}
