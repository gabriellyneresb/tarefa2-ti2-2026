package app;

import dao.ClienteDAO;
import model.Cliente;
import java.util.List;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ClienteDAO dao = new ClienteDAO();

        int opcao;

        do {
            System.out.println("\n=== MENU CRUD (CLIENTE) ===");
            System.out.println("1 - Listar");
            System.out.println("2 - Inserir");
            System.out.println("3 - Excluir");
            System.out.println("4 - Atualizar");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            String entrada = sc.nextLine();
            opcao = Integer.parseInt(entrada);

            switch (opcao) {
                case 1:
                    listar(dao);
                    break;
                case 2:
                    inserir(sc, dao);
                    break;
                case 3:
                    excluir(sc, dao);
                    break;
                case 4:
                    atualizar(sc, dao);
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }

    private static void listar(ClienteDAO dao) {
        List<Cliente> clientes = dao.listar();
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        } else {
            for (Cliente c : clientes) {
                System.out.println(c);
            }
        }
    }

    private static void inserir(Scanner sc, ClienteDAO dao) {
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Idade (deixe vazio para null): ");
        String idadeStr = sc.nextLine();
        Integer idade = idadeStr.isBlank() ? null : Integer.parseInt(idadeStr);

        Cliente c = new Cliente(nome, email, idade);

        boolean ok = dao.inserir(c);
        System.out.println(ok ? "Inserido com sucesso!" : "Falha ao inserir.");
    }

    private static void excluir(Scanner sc, ClienteDAO dao) {
        System.out.print("Digite o ID para excluir: ");
        int id = Integer.parseInt(sc.nextLine());

        boolean ok = dao.excluir(id);
        System.out.println(ok ? "Excluído com sucesso!" : "Não foi possível excluir (ID não existe?).");
    }

    private static void atualizar(Scanner sc, ClienteDAO dao) {
        System.out.print("Digite o ID para atualizar: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Novo nome: ");
        String nome = sc.nextLine();

        System.out.print("Novo email: ");
        String email = sc.nextLine();

        System.out.print("Nova idade (deixe vazio para null): ");
        String idadeStr = sc.nextLine();
        Integer idade = idadeStr.isBlank() ? null : Integer.parseInt(idadeStr);

        Cliente c = new Cliente(id, nome, email, idade);

        boolean ok = dao.atualizar(c);
        System.out.println(ok ? "Atualizado com sucesso!" : "Não foi possível atualizar (ID não existe?).");
    }
}
