package ucs;

import java.util.Scanner;

public class Menu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean executando = true;

        while (executando) {
            System.out.println("===== SISTEMA DE PEDIDOS =====");
            System.out.println("1 - Login");
            System.out.println("2 - Administrador");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = sc.nextInt();

            switch (opcao) {
            	case 1:
            		exibirMenuPadrao(sc);
            		break;
                case 2:
                    exibirMenuAdministrador(sc);
                    break;
                case 3:
                    executando = false;
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.\n");
            }
        }

        sc.close();
    }
    
    public static void exibirMenuPadrao(Scanner sc) {
    	System.out.println("Aplicativo ainda sem suporte ao Usuário");
    }
    
    public static void exibirMenuAdministrador(Scanner sc) {
        boolean logado = true;

        while (logado) {
            System.out.println("\n===== MENU ADMINISTRADOR =====");
            System.out.println("1 - Cadastro de Fornecedores");
            System.out.println("2 - Cadastro de Produtos");
            System.out.println("3 - Manutenção de Estoque");
            System.out.println("4 - Logout");
            System.out.print("Escolha uma opção: ");
            int opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    menuFornecedores(sc);
                    break;
                case 2:
                    menuProdutos(sc);
                    break;
                case 3:
                    menuEstoque(sc);
                    break;
                case 4:
                    logado = false;
                    System.out.println("Logout realizado.\n");
                    break;
                default:
                    System.out.println("Opção inválida.\n");
            }
        }
    }

    public static void menuFornecedores(Scanner sc) {
        System.out.println("\n=== MENU FORNECEDORES ===");
        System.out.println("1 - Incluir");
        System.out.println("2 - Alterar");
        System.out.println("3 - Excluir");
        System.out.println("4 - Consultar por Código");
        System.out.println("5 - Consultar por Nome");
        System.out.println("6 - Voltar");
        // fazer switch pra chamar funções depois
    }

    public static void menuProdutos(Scanner sc) {
        System.out.println("\n=== MENU PRODUTOS ===");
        System.out.println("1 - Incluir");
        System.out.println("2 - Alterar");
        System.out.println("3 - Excluir");
        System.out.println("4 - Consultar por Código");
        System.out.println("5 - Consultar por Nome");
        System.out.println("6 - Voltar");
        //fazer switch pra chamar funções depois
    }

    public static void menuEstoque(Scanner sc) {
        System.out.println("\n=== MENU ESTOQUE ===");
        System.out.println("1 - Adicionar quantidade");
        System.out.println("2 - Remover quantidade");
        System.out.println("3 - Consultar produto no estoque");
        System.out.println("4 - Voltar");
        //fazer switch pra chamar funções depois
    }
}
