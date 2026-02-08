import entity.Emprestimo;
import entity.Livro;
import service.BibliotecaService;
import service.EmprestimoService;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class LivrariaApp {
    public static void main(String[] args) {
        BibliotecaService.adicionarLivros();
        BibliotecaService.adicionarAutores();

        boolean isRunning =  true;
        Scanner input = new Scanner(System.in);

        while (isRunning) {
            System.out.println("=====================================");
            System.out.println("Bem-vindo a nossa livraria");
            System.out.println("Vocês deseja ver os livros? \n 1 - Listar livros \n 2 - Pesquisar livros \n 3 - Alugar livro \n 4 - Listar seus emprestimos \n 0 - Sair");
            System.out.println("=====================================");
            try {
                int opcao  = input.nextInt();
                input.nextLine();

                switch (opcao) {
                    case 1:
                        BibliotecaService.listarLivrosAtivos();
                        break;
                    case 2:
                        System.out.println("Informe o nome do livro: ");
                        String nomeLivro = input.next();

                        List<Livro> livroEncontrado = BibliotecaService.buscarLivroPorNome(nomeLivro);

                        if(!livroEncontrado.isEmpty()){
                            livroEncontrado.forEach(System.out::println);
                        } else {
                            System.out.println("Não foi possível encontrar o livro.");
                        }

                        break;
                    case 3:
                        BibliotecaService.listarLivrosAtivos();

                        System.out.println("Qual livro você deseja?. Informe o ID do livro.");
                        int idLivroSelecionado = input.nextInt();

                        Livro livro  = BibliotecaService.buscaLivroPorId(idLivroSelecionado);

                        if(livro != null) {
                            livro.setDisponivel(false);
                        } else {
                            System.out.println("O ID informado não foi encontrado.");
                            break;
                        }

                        System.out.println("Informe o seu nome");
                        String nomeUsuario = input.next();

                        EmprestimoService.adicionarEmprestimo(new Emprestimo(livro, nomeUsuario, LocalDate.now(), LocalDate.of(2026, 02, 17)));
                        System.out.println("entity.Livro alugado com sucesso!");
                        break;
                    case 4:
                        List<Emprestimo> listaDeEmprestimos = EmprestimoService.listEmprestimos();
                        listaDeEmprestimos.forEach(System.out::println);
                        break;
                    case 0:
                        System.out.println("Programa finalizado com sucesso!");
                        isRunning = false;
                        break;
                    default:
                        System.out.println("Não entendi a opção informada");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("A opção informado foi inválida.");
                break;
            }
        }

    }
}
