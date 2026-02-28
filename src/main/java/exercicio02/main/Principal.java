package exercicio02.main;

import java.util.List;
import java.util.Scanner;

import exercicio02.dao.PessoaDAO;
import exercicio02.model.Pessoa;

public class Principal {

    public static void main(String[] args) {

        PessoaDAO dao = new PessoaDAO();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n1 - Listar");
            System.out.println("2 - Inserir");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Excluir");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    List<Pessoa> lista = dao.listar();
                    for (Pessoa p : lista) {
                        System.out.println(p.getId() + " - " + p.getNome() + " - " + p.getIdade());
                    }
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    dao.inserir(new Pessoa(nome, idade));
                    break;

                case 3:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Novo nome: ");
                    nome = sc.nextLine();
                    System.out.print("Nova idade: ");
                    idade = sc.nextInt();
                    dao.atualizar(new Pessoa(id, nome, idade));
                    break;

                case 4:
                    System.out.print("ID: ");
                    id = sc.nextInt();
                    dao.excluir(id);
                    break;
            }

        } while (opcao != 0);

        sc.close();
    }
}