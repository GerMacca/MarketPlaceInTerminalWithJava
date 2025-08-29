package ucs;

import java.io.Serializable;

public class Cliente extends Pessoa implements Serializable {
	private static final long serialVersionUID = 1L;
    private String cpf;
    private String cartaoCredito;
    private String loginCliente;
    private Carrinho carrinho;

    public Cliente(String nome, String telefone, String email, Endereco endereco, String cpf, String cartaoCredito, String loginCliente) {
        super(nome, telefone, email, endereco);
        this.cpf = cpf;
        this.cartaoCredito = cartaoCredito;
        this.loginCliente = loginCliente;
        this.carrinho = null;
    }

    public String getCpf() { 
    	return cpf; 
    }
    
    public void setCpf(String cpf) { 
    	this.cpf = cpf; 
    }

    public String getCartaoCredito() { 
    	return cartaoCredito; 
    }
    
    public void setCartaoCredito(String cartaoCredito) { 
    	this.cartaoCredito = cartaoCredito; 
    }

    public String getLoginCliente() { 
    	return loginCliente; 
    }
    public void setLoginCliente(String loginCliente) { 
    	this.loginCliente = loginCliente; 
    }
    
    public Carrinho getCarrinho() {
		return carrinho;
	}

	public void setCarrinho(Carrinho carrinho) {
		this.carrinho = carrinho;
	}

	public String toString() {
        return super.toString() +
               "\nCPF: " + cpf +
               "\nCartão de Crédito: " + cartaoCredito +
               "\nLogin: " + loginCliente
               + "\n";
    }

//    public void consultarCliente(Scanner sc) {
//        System.out.println("\nDeseja consultar por (1) ID ou (2) Nome?");
//        String opcao = sc.nextLine();
//
//        switch (opcao) {
//            case "1":
//                System.out.print("Digite o ID do cliente: ");
//                int id = Integer.parseInt(sc.nextLine());
//                if (id >= 0 && id < clientes.length && clientes[id] != null) {
//                    System.out.println("\n" + clientes[id]);
//                } else {
//                    System.out.println("Cliente com esse ID não encontrado.");
//                }
//                break;
//
//            case "2":
//                System.out.print("Digite parte do nome: ");
//                String termo = sc.nextLine().toLowerCase();
//                boolean encontrou = false;
//
//                for (Cliente c : clientes) {
//                    if (c != null && c.getNome().toLowerCase().contains(termo)) {
//                        System.out.println("\n" + c);
//                        encontrou = true;
//                    }
//                }
//
//                if (!encontrou) {
//                    System.out.println("Nenhum cliente encontrado com esse nome.");
//                }
//                break;
//
//            default:
//                System.out.println("Opção inválida.");
//        }
//    }
}
