package ucs;

import java.io.Serializable;
import java.util.Objects;

public class Produto implements Serializable {
	private static final long serialVersionUID = 1L;
    private int id;
    private String nome;
    private String descricao;
    private Fornecedor fornecedor;
    private Estoque estoque;
    private static int proximoId = 1;

    public Produto(String nome, String descricao, Fornecedor fornecedor, Estoque estoque) {
        this.id = gerarProximoId();
        this.nome = nome;
        this.descricao = descricao;
        this.fornecedor = fornecedor;
        this.estoque = estoque;
    }

    private static int gerarProximoId() {
        return proximoId++; 
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public static int getProximoId() {
		return proximoId;
	}

	public static void setProximoId(int proximoId) {
		Produto.proximoId = proximoId;
	}

	public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Fornecedor getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(Fornecedor fornecedor) {
        this.fornecedor = fornecedor;
    }

    public Estoque getEstoque() {
        return estoque;
    }

    public void setEstoque(Estoque estoque) {
        this.estoque = estoque;
    }
    
    public String toString() {
        String estoqueInfo = (estoque != null)
            ? "\nQuantidade: " + estoque.getQuantidade()
            : "INDISPONÍVEL";

        return "\n" + 
        	   "Código: " + id + "\n" +
               "Nome: " + nome + "\n" +
               "Descrição: " + descricao + "\n" +
               "Fornecedor: " + fornecedor.getNome() +
               "\nPreço: " + estoque.getPreco() +
               estoqueInfo + "\n"; 
    }

    @Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Produto other = (Produto) obj;
		return id == other.id;
	}
    
//    public static void incluirProduto(Scanner sc, Fornecedor[] fornecedores) {
//        System.out.println("\n--- Incluir Produto ---");
//        
//        int codigo = prodId++;
//
//        System.out.print("Nome: ");
//        String nome = sc.nextLine();
//        System.out.print("Descrição: ");
//        String descricao = sc.nextLine();
//        System.out.print("Preço: ");
//        double preco = Double.parseDouble(sc.nextLine());
//        System.out.print("Quantidade em estoque: ");
//        int quantidade = Integer.parseInt(sc.nextLine());
//
//        System.out.print("ID do fornecedor: ");
//        int idFornecedor = Integer.parseInt(sc.nextLine());
//
//        if (idFornecedor < 0 || idFornecedor >= fornecedores.length || fornecedores[idFornecedor] == null) {
//            System.out.println("Fornecedor não encontrado.");
//            return;
//        }
//
//        Estoque estoque = new Estoque(quantidade, preco);
//        produtos[codigo] = new Produto(codigo, nome, descricao, fornecedores[idFornecedor], estoque);
//        System.out.println("Produto de ID " + prodId + " incluído com sucesso!");
//    }

//    public static void removerProduto(Scanner sc) {
//        System.out.println("\n--- Remover Produto ---");
//        System.out.print("Código do produto: ");
//        int codigo = Integer.parseInt(sc.nextLine());
//
//        if (codigo < 0 || codigo >= produtos.length) {
//            System.out.println("Código inválido!");
//        } else if (produtos[codigo] != null) {
//            produtos[codigo] = null;
//            System.out.println("Produto removido com sucesso!");
//        } else {
//            System.out.println("Produto com esse código não existe.");
//        }
//    }

    

//	public static void consultarProduto(Scanner sc) {
//        System.out.println("\n--- Consultar Produto ---");
//        System.out.print("Deseja consultar por (1) Código ou (2) Nome? ");
//        String opcao = sc.nextLine();
//
//        switch (opcao) {
//            case "1":
//                System.out.print("Digite o código do produto: ");
//                try {
//                    int codigo = Integer.parseInt(sc.nextLine());
//                    if (codigo >= 0 && codigo < produtos.length && produtos[codigo] != null) {
//                        System.out.println("\n" + produtos[codigo]);
//                    } else {
//                        System.out.println("Produto com esse código não encontrado.");
//                    }
//                } catch (NumberFormatException e) {
//                    System.out.println("Código inválido.");
//                }
//                break;
//
//            case "2":
//                System.out.print("Digite parte do nome do produto: ");
//                String nomeBusca = sc.nextLine().toLowerCase();
//                boolean encontrou = false;
//
//                for (Produto p : produtos) {
//                    if (p != null && p.getNome().toLowerCase().contains(nomeBusca)) {
//                        System.out.println("\n" + p);
//                        encontrou = true;
//                    }
//                }
//
//                if (!encontrou) {
//                    System.out.println("Nenhum produto encontrado com esse nome.");
//                }
//                break;
//
//            default:
//                System.out.println("Opção inválida. Digite 1 ou 2.");
//        }
//    }

//    public static void listarTodosProdutos() {
//        System.out.println("\n--- LISTA DE TODOS OS PRODUTOS ---");
//        boolean encontrou = false;
//
//        for (Produto p : produtos) {
//            if (p != null) {
//                System.out.println("\n" + p);
//                encontrou = true;
//            }
//        }
//
//        if (!encontrou) {
//            System.out.println("Nenhum produto cadastrado no momento.");
//        }
//    }
    
//    public static void alterarProduto(Scanner sc) {
//        System.out.println("\n--- Alterar Produto ---");
//        System.out.print("Código do produto: ");
//        int id = Integer.parseInt(sc.nextLine());
//
//        if (id < 0 || id >= Produto.produtos.length || Produto.produtos[id] == null) {
//            System.out.println("Produto não encontrado.");
//            return; 
//        }
//
//        Produto p = Produto.produtos[id];
//
//        boolean continuar = true;
//        while (continuar) {
//            System.out.println("\nQual campo deseja alterar?");
//            System.out.println("1 - Nome");
//            System.out.println("2 - Descrição");
//            System.out.println("3 - Fornecedor: ID");
//            System.out.print("Escolha (1 a 3): ");
//
//            String opcao = sc.nextLine();
//
//            switch (opcao) {
//                case "1":
//                    System.out.print("Novo nome (" + p.getNome() + "): ");
//                    p.setNome(sc.nextLine());
//                    break;
//                case "2":
//                    System.out.print("Nova descrição (" + p.getDescricao() + "): ");
//                    p.setDescricao(sc.nextLine());
//                    break;
//                case "3":
//                    System.out.print("Novo ID do fornecedor (" + p.getFornecedor().getId() + "): ");
//                    int idNovo = Integer.parseInt(sc.nextLine());
//                    p.getFornecedor().setId(idNovo);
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
//        System.out.println("Produto alterado com sucesso!");
//    }

}
