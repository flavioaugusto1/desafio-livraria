package service;

import entity.Biblioteca;
import entity.Emprestimo;

import java.util.List;

public class EmprestimoService {
    public static void adicionarEmprestimo(Emprestimo novoEmprestimo){
        Biblioteca.getEmprestimos().add(novoEmprestimo);
    }

    public static List<Emprestimo> listEmprestimos(){
        return Biblioteca.getEmprestimos();
    }
}
