package ucs;

import java.io.Serializable;

public class Fornecedor extends Pessoa implements Serializable {
	private static final long serialVersionUID = 1L;
    private String cnpj;
    private String descricao;

    public Fornecedor(String nome, String telefone, String email, Endereco endereco, String cnpj, String descricao) {
        super(nome, telefone, email, endereco);
        this.cnpj = cnpj;
        this.descricao = descricao;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String toString() {
        return super.toString() +
               "\nCNPJ: " + cnpj +
               "\nDescrição: " + descricao
               + "\n";
    }
  
	/*
	 * public void incluirFornecedor(Scanner sc) {
	 * System.out.println("\n--- Incluir Fornecedor ---");
	 * 
	 * int id = ++forId;
	 * 
	 * System.out.print("Nome: "); String nome = sc.nextLine();
	 * 
	 * String telefone; do { System.out.print("Telefone: "); telefone =
	 * sc.nextLine(); if (!telefone.matches("\\d+")) {
	 * System.out.println("Telefone inválido! Digite apenas números."); } } while
	 * (!telefone.matches("\\d+"));
	 * 
	 * String email; do { System.out.print("Email: "); email = sc.nextLine(); if
	 * (!email.contains("@")) {
	 * System.out.println("Email inválido! Deve conter '@'."); } } while
	 * (!email.contains("@"));
	 * 
	 * String cnpj; do { System.out.print("CNPJ: "); cnpj = sc.nextLine(); if
	 * (!cnpj.matches("\\d{14}")) {
	 * System.out.println("CNPJ inválido! Digite 14 numeros."); } } while
	 * (!cnpj.matches("\\d+"));
	 * 
	 * System.out.print("Descrição: "); String descricao = sc.nextLine();
	 * 
	 * System.out.println("Gostaria de inserir o endereço do(a) " + nome +
	 * "? (sim/não)"); String insEnd = sc.nextLine();
	 * 
	 * String rua = "", numero = "", complemento = "", bairro = "", cep = "", cidade
	 * = "", estado = "";
	 * 
	 * if (insEnd.equalsIgnoreCase("sim") || insEnd.equalsIgnoreCase("s")) {
	 * System.out.print("Rua: "); rua = sc.nextLine();
	 * 
	 * do { System.out.print("Número: "); numero = sc.nextLine(); if
	 * (!numero.matches("\\d+")) {
	 * System.out.println("Número inválido! Digite apenas números."); } } while
	 * (!numero.matches("\\d+"));
	 * 
	 * System.out.print("Complemento: "); complemento = sc.nextLine();
	 * System.out.print("Bairro: "); bairro = sc.nextLine();
	 * 
	 * do { System.out.print("CEP: "); cep = sc.nextLine(); if
	 * (!cep.matches("\\d{8}")) {
	 * System.out.println("CEP inválido! Digite exatamente 8 números."); } } while
	 * (!cep.matches("\\d{8}"));
	 * 
	 * System.out.print("Cidade: "); cidade = sc.nextLine();
	 * System.out.print("Estado: "); estado = sc.nextLine(); }
	 * 
	 * Endereco endereco = new Endereco(rua, numero, complemento, bairro, cep,
	 * cidade, estado); fornecedores[id] = new Fornecedor(id, nome, telefone, email,
	 * endereco, cnpj, descricao); System.out.println("Fornecedor de ID: " + forId +
	 * " foi incluído com sucesso!"); }
	 */

    //    public void removerFornecedor(Scanner sc) {
//        System.out.println("\n--- Remover Fornecedor ---");
//        System.out.print("ID do fornecedor: ");
//        int id = Integer.parseInt(sc.nextLine());
//
//        if (id < 0 || id >= fornecedores.length) {
//            System.out.println("ID inválido!");
//        } else if (fornecedores[id] != null) {
//            fornecedores[id] = null;
//            System.out.println("Fornecedor excluído com sucesso!");
//        } else {
//            System.out.println("Fornecedor com esse ID não existe.");
//        }
//    }
//
//    public void alterarFornecedor(Scanner sc) {
//        System.out.println("\n=== Alterar Fornecedor ===");
// 
//        
//
//        if (id < 0 || id >= fornecedores.length || fornecedores[id] == null) {
//            System.out.println("Fornecedor não encontrado.");
//            return;
//        }
//
//        
//
//        boolean continuar = true;
//        while (continuar) {
//            System.out.println("\nQual campo deseja alterar?");
//            System.out.println("1 - Nome");
//            System.out.println("2 - Telefone");
//            System.out.println("3 - Email");
//            System.out.println("4 - Endereço: Rua");
//            System.out.println("5 - Endereço: Número");
//            System.out.println("6 - Endereço: Complemento");
//            System.out.println("7 - Endereço: Bairro");
//            System.out.println("8 - Endereço: CEP");
//            System.out.println("9 - Endereço: Cidade");
//            System.out.println("10 - Endereço: Estado");
//            System.out.println("11 - CNPJ");
//            System.out.println("12 - Descrição");
//            System.out.print("Escolha (1 a 12): ");
//
//            String opcao = sc.nextLine();
//
//            switch (opcao) {
//                case "1":
//                    System.out.print("Novo nome (" + f.getNome() + "): ");
//                    f.setNome(sc.nextLine());
//                    break;
//                case "2":
//                    System.out.print("Novo telefone (" + f.getTelefone() + "): ");
//                    f.setTelefone(sc.nextLine());
//                    break;
//                case "3":
//                    System.out.print("Novo email (" + f.getEmail() + "): ");
//                    f.setEmail(sc.nextLine());
//                    break;
//                case "4":
//                    System.out.print("Nova rua (" + f.getEndereco().getRua() + "): ");
//                    f.getEndereco().setRua(sc.nextLine());
//                    break;
//                case "5":
//                    System.out.print("Novo número (" + f.getEndereco().getNumero() + "): ");
//                    f.getEndereco().setNumero(sc.nextLine());
//                    break;
//                case "6":
//                    System.out.print("Novo complemento (" + f.getEndereco().getComplemento() + "): ");
//                    f.getEndereco().setComplemento(sc.nextLine());
//                    break;
//                case "7":
//                    System.out.print("Novo bairro (" + f.getEndereco().getBairro() + "): ");
//                    f.getEndereco().setBairro(sc.nextLine());
//                    break;
//                case "8":
//                    System.out.print("Novo CEP (" + f.getEndereco().getCep() + "): ");
//                    f.getEndereco().setCep(sc.nextLine());
//                    break;
//                case "9":
//                    System.out.print("Nova cidade (" + f.getEndereco().getCidade() + "): ");
//                    f.getEndereco().setCidade(sc.nextLine());
//                    break;
//                case "10":
//                    System.out.print("Novo estado (" + f.getEndereco().getEstado() + "): ");
//                    f.getEndereco().setEstado(sc.nextLine());
//                    break;
//                case "11":
//                    System.out.print("Novo CNPJ (" + f.getCnpj() + "): ");
//                    f.setCnpj(sc.nextLine());
//                    break;
//                case "12":
//                    System.out.print("Nova descrição (" + f.getDescricao() + "): ");
//                    f.setDescricao(sc.nextLine());
//                    break;
//                default:
//                    System.out.println("Opção inválida.");
//            }
//
//            System.out.print("\nDeseja alterar mais algum campo? (sim/não): ");
//            String resposta = sc.nextLine();
//            if (!resposta.equalsIgnoreCase("sim") && !resposta.equalsIgnoreCase("s")) {
//                continuar = false;
//            }
//        }
//        System.out.println("Fornecedor alterado com sucesso!");
//    }

//    public void consultarFornecedor(Scanner sc) {
//    	System.out.print("Deseja consultar por (1) ID ou (2) Nome? ");
//        String opcao = sc.nextLine();
//
//        switch (opcao) {
//            case "1":
//                System.out.print("Digite o ID do fornecedor: ");
//                try {
//                    int id = Integer.parseInt(sc.nextLine());			//parseInt = garante que sejam digitados apenas números inteiros
//                    if (id >= 0 && id < fornecedores.length && fornecedores[id] != null) {
//                        System.out.println("\n" + fornecedores[id]);
//                    } else {
//                        System.out.println("Fornecedor com esse ID não encontrado.");
//                    }
//                } catch (NumberFormatException e) {
//                    System.out.println("ID inválido.");
//                }
//                break;
//
//            case "2":
//                System.out.print("Digite parte do nome do fornecedor: ");
//                String nomeBusca = sc.nextLine().toLowerCase();
//                boolean encontrou = false;
//
//                for (Fornecedor f : fornecedores) {
//                    if (f != null && f.getNome().toLowerCase().contains(nomeBusca)) {
//                        System.out.println("\n" + f);
//                        encontrou = true;
//                    }
//                }
//
//                if (!encontrou) {
//                    System.out.println("Nenhum fornecedor encontrado com esse nome.");
//                }
//                break;
//
//            default:
//                System.out.println("Opção inválida. Digite 1 ou 2.");
//        }
//    }
    
    
} 
