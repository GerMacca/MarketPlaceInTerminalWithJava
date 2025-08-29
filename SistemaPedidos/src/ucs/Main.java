package ucs;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Main m = new Main();
		Loja loja = new Loja();
		Utils utils = new Utils();
		Scanner sc = new Scanner(System.in);
		
		m.carregarDadosLoja(loja); //-------------------------------------------> função para carregar listas da loja a partir dos arquivos

		boolean executando = true;
		while (executando) {
			System.out.println("===== SISTEMA DE PEDIDOS =====");
			System.out.println("1 - Fazer login");
			System.out.println("2 - Criar novo usuário");
			System.out.println("3 - Sair");
			System.out.print("Escolha uma opção: ");

			String opcao = sc.nextLine();
			switch (opcao) {
			case "1":
				Usuario logado = m.fazerLogin(sc, loja, utils);
				if (logado == null) {
					System.out.println("Login inválido.\n");
				} else if (logado.getTipo().equalsIgnoreCase("interno")) {
					m.exibirMenuAdministrador(sc, loja, utils);
				} else if (logado.getTipo().equalsIgnoreCase("cliente")) {
					Cliente cliente = logado.getCliente();

					if (cliente.getCarrinho() == null) {
						cliente.setCarrinho(new Carrinho(cliente));
					}
					List<Cliente> clientes = loja.getClientes();
					for (Cliente c : clientes) {
						if (cliente.equals(c)) {
							cliente.setCarrinho(c.getCarrinho());
						}
					}
					m.exibirMenuCliente(sc, loja, utils);
				}
				break;
			case "2":
				m.criarUsuario(sc, loja);
				break;
			case "3":
				executando = false;
				System.out.println("Saindo do sistema...");
				break;
			default:
				System.out.println("Opção inválida.\n");
			}
			System.out.println("\n");
		}
		m.salvarDadosLoja(loja);
		sc.close();
	}

	public void exibirMenuCliente(Scanner sc, Loja loja, Utils utils) {
		boolean logado = true;
		Cliente cliente = utils.getUsuarioLogado().getCliente();

		while (logado) {
			System.out.println("\n===== MENU CLIENTE =====");
			System.out.println("1 - Consultar produtos");
			System.out.println("2 - Consultar meu carrinho");
			System.out.println("3 - Consultar meus pedidos ");
			System.out.println("4 - Alterar situação de pedido");
			System.out.println("5 - Logout");
			System.out.print("Escolha uma opção: ");

			String opcao = sc.nextLine();
			String escolha;
			switch (opcao) {
			case "1":
				System.out.print("Deseja (1) Ver todos os produtos ou (2) Pesquisar por código ou nome? ");
				escolha = sc.nextLine();

				if (escolha.equals("1")) {
					consultarTodosProdutos(sc, loja, utils, cliente);
				} else if (escolha.equals("2")) {
					consultarProduto(sc, loja);
				} else {
					System.out.println("Opção inválida.");
				}
				break;
			case "2":
				menuCarrinho(sc, loja, utils);
				break;
			case "3":
				System.out.print("Deseja (1) Ver todos os seus pedidos ou (2) Pesquisar por código ou data? ");
				escolha = sc.nextLine();

				if (escolha.equals("1")) {
					consultarTodosPedidos(sc, loja, utils, cliente);
				} else if (escolha.equals("2")) {
					consultarPedido(sc, loja, cliente, utils);
				} else {
					System.out.println("Opção inválida.");
				}
				break;
			case "4":
				alterarSituacaoPedidoCli(sc, loja, utils);
				break;
			case "5":
				logado = false;
				System.out.println("Logout realizado.\n");
				break;
			default:
				System.out.println("Opção inválida.");
			}
		}
	}

	public void exibirMenuAdministrador(Scanner sc, Loja loja, Utils utils) {
		boolean logado = true;

		while (logado) {
			System.out.println("\n===== MENU ADMINISTRADOR =====");
			System.out.println("1 - Cadastro de fornecedores");
			System.out.println("2 - Cadastro de clientes");
			System.out.println("3 - Cadastro de produtos");
			System.out.println("4 - Manutenção de estoque");
			System.out.println("5 - Gerenciamento de pedidos");
			System.out.println("6 - Logout");
			System.out.print("Escolha uma opção: ");
			
			String opcao = sc.nextLine();
			switch (opcao) {
			case "1":
				menuFornecedores(sc, loja, utils);
				break;
			case "2":
				menuClientes(sc, loja, utils);
				break;
			case "3":
				menuProdutos(sc, loja, utils);
				break;
			case "4":
				menuEstoque(sc, loja, utils);
				break;
			case "5":
				menuPedidos(sc, loja, utils);
				break;
			case "6":
				logado = false;
				System.out.println("Logout realizado.\n");
				break;
			default:
				System.out.println("Opção inválida.\n");
			}
		}
	}

	public void menuCarrinho(Scanner sc, Loja loja, Utils utils) {
		boolean ativo = true;
		while (ativo) {
			System.out.println("\n=== MEU CARRINHO ===");
			exibirCarrinho(loja, utils.getUsuarioLogado().getCliente());
			System.out.println("\n\n");
			System.out.println("1 - Incluir itens");
			System.out.println("2 - Excluir itens");
			System.out.println("3 - Alterar quantidades");
			System.out.println("4 - Realizar pedido");
			System.out.println("5 - Voltar");
			System.out.print("Escolha uma opção: ");

			String opcao = sc.nextLine();
			switch (opcao) {
			case "1":
				cadastrarItens(sc, loja, utils);
				break;
			case "2":
				removerItemCarrinho(sc, loja, utils);
				break;
			case "3":
				alterarQuantidadeItem(sc, loja, utils);
				break;
			case "4":
				realizarPedido(sc, loja, utils);
				break;
			case "5":
				ativo = false;
			default:
				System.out.println("Opção inválida.");
			}
		}
	}

	public void menuFornecedores(Scanner sc, Loja loja, Utils utils) {
		boolean ativo = true;
		while (ativo) {
			System.out.println("\n=== MENU FORNECEDORES ===");
			System.out.println("1 - Cadastrar fornecedor");
			System.out.println("2 - Alterar fornecedor");
			System.out.println("3 - Excluir fornecedor");
			System.out.println("4 - Consultar fornecedores");
			System.out.println("5 - Pesquisar fornecedor (ID ou nome)");
			System.out.println("6 - Voltar");
			System.out.print("Escolha uma opção: ");
			
			String opcao = sc.nextLine();
			switch (opcao) {
			case "1":
				cadastrarFornecedor(sc, loja);
				break;
			case "2":
				alterarFornecedor(sc, loja, utils);
				break;
			case "3":
				removerFornecedor(sc, loja, utils);
				break;
			case "4":
				consultarTodosFornecedores(sc, loja, utils);
				break;
			case "5":
				consultarFornecedor(sc, loja);
				break;
			case "6":
				ativo = false;
				break;
			default:
				System.out.println("Opção inválida.");
			}
		}
	}

	public void menuProdutos(Scanner sc, Loja loja, Utils utils) {
		boolean ativo = true;
		while (ativo) {
			System.out.println("\n=== MENU PRODUTOS ===");
			System.out.println("1 - Cadastrar produto");
			System.out.println("2 - Alterar produto");
			System.out.println("3 - Excluir produto");
			System.out.println("4 - Consultar produtos");
			System.out.println("5 - Pesquisar produto (código ou nome)");
			System.out.println("6 - Voltar");
			System.out.print("Escolha uma opção: ");
			
			String opcao = sc.nextLine();
			switch (opcao) {
			case "1":
				cadastrarProduto(sc, loja, utils);
				break;
			case "2":
				alterarProduto(sc, loja, utils);
				break;
			case "3":
				removerProduto(sc, loja, utils);
				break;
			case "4":
				consultarTodosProdutos(sc, loja, utils, null);
				break;
			case "5":
				consultarProduto(sc, loja);
				break;
			case "6":
				ativo = false;
				break;
			default:
				System.out.println("Opção inválida.");
			}
		}
	}

	public void menuPedidos(Scanner sc, Loja loja, Utils utils) {
		boolean ativo = true;

		while (ativo) {
			System.out.println("\n=== MENU PEDIDOS ===");

			System.out.println("1 - Alterar situação do pedido"); // -------------> para "enviado" ou "cancelado"
			System.out.println("2 - Excluir pedido"); // -------------------------> apenas cancelados
			System.out.println("3 - Consultar pedido");
			System.out.println("4 - Consultar todos os pedidos");
			System.out.println("5 - Voltar");
			System.out.print("Escolha uma opção: ");

			String opcao = sc.nextLine();
			switch (opcao) {
			case "1":
				alterarSituacaoPedido(sc, loja, utils);
				break;
			case "2":
				removerPedido(sc, loja, utils);
				break;
			case "3":
				consultarPedido(sc, loja, null, utils);
				break;
			case "4":
				consultarTodosPedidos(sc, loja, utils, null);
				break;
			case "5":
				ativo = false;
				break;
			default:
				System.out.println("Opção inválida.");
			}
		}
	}

	public void menuClientes(Scanner sc, Loja loja, Utils utils) {
		boolean ativo = true;
		while (ativo) {
			System.out.println("\n=== MENU CLIENTES ===");
			System.out.println("1 - Cadastrar cliente");
			System.out.println("2 - Alterar cliente");
			System.out.println("3 - Excluir cliente");
			System.out.println("4 - Consultar clientes");
			System.out.println("5 - Pesquisar cliente (ID ou nome)");
			System.out.println("6 - Voltar");
			System.out.print("Escolha uma opção: ");

			String opcao = sc.nextLine();
			switch (opcao) {
			case "1":
				System.out.println("\n=== CADASTRAR CLIENTE ===");
				System.out.println("Digite o nome do cliente: ");
				String nome = sc.nextLine();
				System.out.println("Digite o login do cliente: ");
				String login = sc.nextLine();
				cadastrarCliente(sc, nome, login, loja);
				break;
			case "2":
				alterarCliente(sc, loja, utils);
				break;
			case "3":
				removerCliente(sc, loja, utils);
				break;
			case "4":
				consultarTodosClientes(sc, loja, utils);
				break;
			case "5":
				consultarCliente(sc, loja);
				break;
			case "6":
				ativo = false;
				break;
			default:
				System.out.println("Opção inválida.");
			}
		}
	}

	public void menuEstoque(Scanner sc, Loja loja, Utils utils) {
		boolean ativo = true;

		while (ativo) {
			System.out.println("\n=== MENU MANUTENÇÃO DE ESTOQUE ===");
			System.out.println("1 - Alterar preço de produto");
			System.out.println("2 - Alterar quantidade em estoque");
			System.out.println("3 - Voltar");
			System.out.print("Escolha uma opção: ");
			
			String opcao = sc.nextLine();
			switch (opcao) {
			case "1":
				alterarPrecoEstoque(sc, loja, utils);
				break;
			case "2":
				alterarQtdEstoque(sc, loja, utils);
				break;
			case "3":
				ativo = false;
				break;
			default:
				System.out.println("Opção inválida.");
			}
		}
	}

	// FUNÇÕES USUÁRIO
	// ------------------------------------------------------------------------------------------------

	public Usuario fazerLogin(Scanner sc, Loja loja, Utils utils) {
		System.out.println("\n=== LOGIN ===");
		String login;
		do {
			System.out.print("Login (email): ");
			login = sc.nextLine();
			if (!login.contains("@") || login.trim().isEmpty()) {
				System.out.println("E-mail invalido. Tente novamente.");
			}
		} while (!login.contains("@") || login.trim().isEmpty());

		System.out.print("Senha: ");
		String senha = sc.nextLine();

		List<Usuario> usuarios = loja.getUsuarios();

		for (Usuario u : usuarios) {
			if (u != null && u.getLogin().equals(login) && u.getSenha().equals(senha)) {
				utils.setUsuarioLogado(u);
				return u;
			}
		}
		return null;
	}

	public void criarUsuario(Scanner sc, Loja loja) {
		String login;
		System.out.println("\n=== CRIAR USUÁRIO ===");
		do {
			System.out.print("Login (email): ");
			login = sc.nextLine();
			if (!login.contains("@") || login.trim().isEmpty()) {
				System.out.println("Digite um email válido. Deve conter ao menos um @.");
			}
		} while (!login.contains("@") || login.trim().isEmpty());

		List<Usuario> usuarios = loja.getUsuarios();

		for (Usuario u : usuarios) { // ---------------------------------------------------> verifica se usuário com
										// este login já existe
			if (u != null && u.getLogin().equalsIgnoreCase(login)) {
				System.out.println("Esse e-mail já está em uso. Tente novamente.\n");
				return;
			}
		}

		System.out.println("Digite seu nome: ");
		String nome = sc.nextLine();

		System.out.print("Digite a senha: ");
		String senha = sc.nextLine();

		String tipo;
		do {
			System.out.print("Tipo de usuário (cliente ou interno): ");
			tipo = sc.nextLine().toLowerCase();

			if (!tipo.equals("cliente") && !tipo.equals("interno")) {
				System.out.println("Tipo inválido. Tente novamente.");
			}
		} while (!tipo.equals("cliente") && !tipo.equals("interno"));

		Cliente cliente;
		Usuario novoUsuario;

		if (tipo.equals("cliente")) { // ---------------------------------------------------> cria cadastro de cliente
										// para atrelar ao usuário
			cliente = cadastrarCliente(sc, nome, login, loja);
			novoUsuario = new Usuario(login, senha, tipo, nome, cliente);
		} else {
			novoUsuario = new Usuario(login, senha, tipo, nome);
		}
		loja.addUsuario(novoUsuario);
		System.out.println("Usuário criado com sucesso!");
	}

	// FUNÇÕES CLIENTE
	// ---------------------------------------------------------------------------------------

	public Cliente cadastrarCliente(Scanner sc, String nome, String login, Loja loja) {
		String telefone;
		do {
			System.out.print("Telefone: ");
			telefone = sc.nextLine();
			if (!telefone.matches("\\d+")) {
				System.out.println("Telefone inválido! Digite apenas números.");
			}
		} while (!telefone.matches("\\d+"));

		String email;
		do {
			System.out.print("Email: ");
			email = sc.nextLine();
			if (!email.contains("@")) {
				System.out.println("Email inválido! Tente novamente.");
			}
		} while (!email.contains("@"));

		String cpf;
		do {
			System.out.print("CPF: ");
			cpf = sc.nextLine();
			if (!cpf.matches("\\d{11}")) {
				System.out.println("CPF inválido! O campo deve conter 11 dígitos.");
			}
		} while (!cpf.matches("\\d{11}"));

		String cartao;
		do {
			System.out.print("Cartão de Crédito: ");
			cartao = sc.nextLine();
			if (!cartao.matches("\\d+")) {
				System.out.println("Cartão inválido! Digite apenas números.");
			}
		} while (!cartao.matches("\\d+"));

		System.out.println("Deseja adicionar endereço? (sim/não)");
		String insEnd = sc.nextLine();

		String rua = "", numero = "", complemento = "", bairro = "", cep = "", cidade = "", estado = "";

		if (insEnd.equalsIgnoreCase("sim") || insEnd.equalsIgnoreCase("s")) {
			System.out.print("Rua: ");
			rua = sc.nextLine();

			do {
				System.out.print("Número: ");
				numero = sc.nextLine();
				if (!numero.matches("\\d+")) {
					System.out.println("Número inválido! Digite apenas números(0-9).");
				}
			} while (!numero.matches("\\d+"));

			System.out.print("Complemento: ");
			complemento = sc.nextLine();
			System.out.print("Bairro: ");
			bairro = sc.nextLine();

			do {
				System.out.print("CEP: ");
				cep = sc.nextLine();
				if (!cep.matches("\\d{8}")) {
					System.out.println("CEP inválido! O campo deve conter 8 dígitos.");
				}
			} while (!cep.matches("\\d{8}"));

			System.out.print("Cidade: ");
			cidade = sc.nextLine();
			System.out.print("Estado: ");
			estado = sc.nextLine();
		}

		Endereco endereco = new Endereco(rua, numero, complemento, bairro, cep, cidade, estado);

		Cliente novoCliente = new Cliente(nome, telefone, email, endereco, cpf, cartao, login);

		loja.addCliente(novoCliente);
		System.out.println("Cadastro concluído com sucesso. ID de cliente: " + novoCliente.getId());

		return novoCliente;
	}

	public void alterarCliente(Scanner sc, Loja loja, Utils utils) {
		System.out.println("\n=== ALTERAR CLIENTE ===");

		List<Cliente> clientes = loja.getClientes();

		if (clientes.isEmpty()) {
			System.out.println("Nenhum cliente cadastrado.");
			return;
		}

		consultarTodosClientes(sc, loja, utils);

		System.out.println("Qual o número do cliente que deseja alterar?");
		int nro;
		try {
			nro = Integer.parseInt(sc.nextLine());
			int indiceCliente = nro - 1;

			if (indiceCliente < 0 || indiceCliente >= clientes.size()) {
				System.out.println("Número de cliente inválido. Por favor, insira um número da lista.");
				return;
			}

			Cliente c = clientes.get(indiceCliente);

			boolean continuar = true;
			while (continuar) {
				System.out.println("\nQual campo deseja alterar?");
				System.out.println("1 - Nome");
				System.out.println("2 - Telefone");
				System.out.println("3 - Email");
				System.out.println("4 - CPF");
				System.out.println("5 - Cartão de Crédito");
				System.out.println("6 - Login");
				System.out.println("7 - Endereço: Rua");
				System.out.println("8 - Endereço: Número");
				System.out.println("9 - Endereço: Complemento");
				System.out.println("10 - Endereço: Bairro");
				System.out.println("11 - Endereço: CEP");
				System.out.println("12 - Endereço: Cidade");
				System.out.println("13 - Endereço: Estado");
				System.out.print("Escolha (1 a 13): ");

				String opcao = sc.nextLine();

				switch (opcao) {
				case "1":
					System.out.print("Novo nome: ");
					c.setNome(sc.nextLine());
					break;
				case "2":
					System.out.print("Novo telefone: ");
					c.setTelefone(sc.nextLine());
					break;
				case "3":
					System.out.print("Novo email: ");
					c.setEmail(sc.nextLine());
					break;
				case "4":
					System.out.print("Novo CPF: ");
					c.setCpf(sc.nextLine());
					break;
				case "5":
					System.out.print("Novo cartão: ");
					c.setCartaoCredito(sc.nextLine());
					break;
				case "6":
					System.out.print("Novo login: ");
					c.setLoginCliente(sc.nextLine());
					break;
				case "7":
					System.out.print("Nova rua: ");
					c.getEndereco().setRua(sc.nextLine());
					break;
				case "8":
					System.out.print("Novo número: ");
					c.getEndereco().setNumero(sc.nextLine());
					break;
				case "9":
					System.out.print("Novo complemento: ");
					c.getEndereco().setComplemento(sc.nextLine());
					break;
				case "10":
					System.out.print("Novo bairro: ");
					c.getEndereco().setBairro(sc.nextLine());
					break;
				case "11":
					System.out.print("Novo CEP: ");
					c.getEndereco().setCep(sc.nextLine());
					break;
				case "12":
					System.out.print("Nova cidade: ");
					c.getEndereco().setCidade(sc.nextLine());
					break;
				case "13":
					System.out.print("Novo estado: ");
					c.getEndereco().setEstado(sc.nextLine());
					break;
				default:
					System.out.println("Opção inválida.");
				}

				System.out.print("Deseja alterar outro campo? (sim/não): ");
				String cont = sc.nextLine();
				if (!cont.equalsIgnoreCase("sim") && !cont.equalsIgnoreCase("s")) {
					continuar = false;
				}
			}
			System.out.println("Cliente alterado com sucesso!");

		} catch (NumberFormatException e) {
			System.out.println("Entrada inválida. Por favor, digite um número.");
		} catch (Exception e) {
			System.out.println("Ocorreu um erro ao alterar o cliente: " + e.getMessage());
		}
	}

	public void removerCliente(Scanner sc, Loja loja, Utils utils) {
		System.out.println("\n=== REMOVER CLIENTE ===");

		List<Usuario> usuarios = loja.getUsuarios();
		List<Cliente> clientes = loja.getClientes();
		List<Pedido> pedidos = loja.getPedidos();

		if (clientes.isEmpty()) {
			System.out.println("Nenhum cliente cadastrado.");
			return;
		}

		consultarTodosClientes(sc, loja, utils);

		System.out.println("Qual o número do cliente que deseja remover?");
		int nro;
		try {
			nro = Integer.parseInt(sc.nextLine());
			int indiceCliente = nro - 1;

			if (indiceCliente < 0 || indiceCliente >= clientes.size()) {
				System.out.println("Número de cliente inválido. Por favor, insira um número da lista.");
				return;
			}
			Cliente c = clientes.get(indiceCliente);

			for (Pedido p : pedidos) {
				if (p != null && p.getCliente().equals(c)) {
					System.out.println("O cliente está vinculado ao pedido de ID " + p.getId()
							+ ". Não é possível finalizar a exclusão.");
					return;
				}
			}

			for (Usuario u : usuarios) {
				if (u.getCliente() != null && c.equals(u.getCliente())) {
					System.out.println("O cliente está vinculado ao usuário " + u.getNome() + ". Não é possível finalizar a exclusão.");
					return;
				}
			}
			loja.removeCliente(c);
			System.out.println("Cliente '" + c.getNome() + "' excluído com sucesso!");

		} catch (NumberFormatException e) {
			System.out.println("Entrada inválida. Por favor, digite um número.");
		} catch (Exception e) {
			System.out.println("Ocorreu um erro ao excluir o cliente: " + e.getMessage());
		}
	}

	public void consultarTodosClientes(Scanner sc, Loja loja, Utils utils) {
		System.out.println("--- Clientes cadastrados ---");

		List<Cliente> clientes = loja.getClientes();
		if (clientes.isEmpty()) {
			System.out.println("Nenhum cliente cadastrado no sistema!");
			return;
		}

		while (true) {
			System.out.printf(" %s | %s | %s | %s\n", // System.out.printf(" %-3s | %-30s | %-15s | %-15s\n",
					utils.formatarCampo("Nº", 3), utils.formatarCampo("Nome", 30), utils.formatarCampo("Telefone", 15),
					utils.formatarCampo("CPF", 15));
			System.out.println(
					"------------------------------------------------------------------------------------------");

			int cont = 1;
			for (Cliente c : clientes) {
				System.out.printf(" %s | %s | %s | %s \n", utils.formatarCampo(cont, 3),
						utils.formatarCampo(c.getNome(), 30), utils.formatarCampo(c.getTelefone(), 15),
						utils.formatarCampo(c.getCpf(), 15));
				cont++;
			}

			System.out.println("\nDeseja visualizar um cliente específico?");
			System.out.print("Digite o número correspondente ou 'n' caso não deseje: ");
			String resp = sc.nextLine();

			if (resp.equalsIgnoreCase("n") || resp.equalsIgnoreCase("não") || resp.equalsIgnoreCase("nao")) {
				break;
			}

			if (utils.numero(resp)) {
				int nro = Integer.parseInt(resp);
				nro--;
				if (nro >= 0 && nro < clientes.size()) {
					System.out.println("\n--- Detalhes do Cliente ---");
					Cliente c = clientes.get(nro);
					System.out.println(c);
				} else {
					System.out.println("Número fora da lista!");
				}
			} else {
				System.out.println("Valor inválido!");
			}
		}
	}

	public void consultarCliente(Scanner sc, Loja loja) {
		System.out.println("\n=== CONSULTAR CLIENTE ===");

		List<Cliente> clientes = loja.getClientes();
		if (clientes.isEmpty()) {
			System.out.println("Nenhum cliente cadastrado no sistema!");
			return;
		}

		System.out.println("\nDeseja consultar o cliente por (1)ID ou (2)Nome?");
		boolean encontrou = false;
		try {
			int opcao = Integer.parseInt(sc.nextLine());
			switch (opcao) {
			case 1:
				System.out.print("Digite o ID do cliente: ");
				int id = Integer.parseInt(sc.nextLine());

				for (Cliente c : clientes) {
					if (c != null && c.getId() == id) {
						System.out.println(c);
						encontrou = true;
					}
				}

				if (!encontrou) {
					System.out.println("Nenhum cliente encontrado com esse ID.");
				}
				break;

			case 2:
				System.out.print("Digite o nome do cliente: ");
				String termo = sc.nextLine().toLowerCase();

				for (Cliente c : clientes) {
					if (c != null && c.getNome().toLowerCase().contains(termo)) {
						System.out.println("\n" + c);
						encontrou = true;
					}
				}

				if (!encontrou) {
					System.out.println("Nenhum cliente encontrado com esse nome.");
				}
				break;

			default:
				System.out.println("Opção inválida.");
			}
		} catch (NumberFormatException e) {
			System.out.println("Entrada inválida. Por favor, digite um número.");
		} catch (Exception e) {
			System.out.println("Ocorreu um erro ao consultar o cliente: " + e.getMessage());
		}
	}

	// FUNÇÕES FORNECEDOR
	// ---------------------------------------------------------------------------------------

	public void cadastrarFornecedor(Scanner sc, Loja loja) {
		System.out.println("\n=== CADASTRAR FORNECEDOR ===");

		System.out.println("Digite o nome do fornecedor: ");
		String nome = sc.nextLine();

		String telefone;
		do {
			System.out.print("Telefone: ");
			telefone = sc.nextLine();
			if (!telefone.matches("\\d+")) {
				System.out.println("Telefone inválido! Digite apenas números.");
			}
		} while (!telefone.matches("\\d+"));

		String email;
		do {
			System.out.print("Email: ");
			email = sc.nextLine();
			if (!email.contains("@")) {
				System.out.println("Email inválido! Tente novamente.");
			}
		} while (!email.contains("@"));

		String cnpj;
		do {
			System.out.print("CNPJ: ");
			cnpj = sc.nextLine();
			if (!cnpj.matches("\\d{14}")) {
				System.out.println("CNPJ inválido! O campo deve conter 14 dígitos.");
			}
		} while (!cnpj.matches("\\d{14}"));

		System.out.print("Descrição: ");
		String descricao = sc.nextLine();

		System.out.println("Gostaria de inserir o endereço do(a) " + nome + "? (sim/não)");
		String insEnd = sc.nextLine();

		String rua = "", numero = "", complemento = "", bairro = "", cep = "", cidade = "", estado = "";

		if (insEnd.equalsIgnoreCase("sim") || insEnd.equalsIgnoreCase("s")) {
			System.out.print("Rua: ");
			rua = sc.nextLine();

			do {
				System.out.print("Número: ");
				numero = sc.nextLine();
				if (!numero.matches("\\d+")) {
					System.out.println("Número inválido! Tente novamente.");
				}
			} while (!numero.matches("\\d+"));

			System.out.print("Complemento: ");
			complemento = sc.nextLine();
			System.out.print("Bairro: ");
			bairro = sc.nextLine();

			do {
				System.out.print("CEP: ");
				cep = sc.nextLine();
				if (!cep.matches("\\d{8}")) {
					System.out.println("CEP inválido! O campo deve conter 8 dígitos.");
				}
			} while (!cep.matches("\\d{8}"));

			System.out.print("Cidade: ");
			cidade = sc.nextLine();
			System.out.print("Estado: ");
			estado = sc.nextLine();
		}

		Endereco endereco = new Endereco(rua, numero, complemento, bairro, cep, cidade, estado);
		Fornecedor novoFornecedor = new Fornecedor(nome, telefone, email, endereco, cnpj, descricao);

		loja.addFornecedor(novoFornecedor);

		System.out.println("Cadastro concluído com sucesso. ID de fornecedor: " + novoFornecedor.getId());
	}

	public void alterarFornecedor(Scanner sc, Loja loja, Utils utils) {
		System.out.println("\n=== ALTERAR FORNECEDOR ===");

		List<Fornecedor> fornecedores = loja.getFornecedores();

		if (fornecedores.isEmpty()) {
			System.out.println("Nenhum fornecedor cadastrado.");
			return;
		}

		consultarTodosFornecedores(sc, loja, utils);

		System.out.println("Qual o número do fornecedor que deseja alterar?");
		int nro;
		try {
			nro = Integer.parseInt(sc.nextLine());
			int indiceFornecedor = nro - 1;

			if (indiceFornecedor < 0 || indiceFornecedor >= fornecedores.size()) {
				System.out.println("Número de Fornecedor inválido. Por favor, insira um número da lista.");
				return;
			}

			Fornecedor f = fornecedores.get(indiceFornecedor);
			boolean continuar = true;
			while (continuar) {
				System.out.println("\nQual campo deseja alterar?");
				System.out.println("1 - Nome");
				System.out.println("2 - Telefone");
				System.out.println("3 - Email");
				System.out.println("4 - Endereço: Rua");
				System.out.println("5 - Endereço: Número");
				System.out.println("6 - Endereço: Complemento");
				System.out.println("7 - Endereço: Bairro");
				System.out.println("8 - Endereço: CEP");
				System.out.println("9 - Endereço: Cidade");
				System.out.println("10 - Endereço: Estado");
				System.out.println("11 - CNPJ");
				System.out.println("12 - Descrição");
				System.out.print("Escolha (1 a 12): ");

				String opcao = sc.nextLine();

				switch (opcao) {
				case "1":
					System.out.print("Novo nome (" + f.getNome() + "): ");
					f.setNome(sc.nextLine());
					break;
				case "2":
					System.out.print("Novo telefone (" + f.getTelefone() + "): ");
					f.setTelefone(sc.nextLine());
					break;
				case "3":
					System.out.print("Novo email (" + f.getEmail() + "): ");
					f.setEmail(sc.nextLine());
					break;
				case "4":
					System.out.print("Nova rua (" + f.getEndereco().getRua() + "): ");
					f.getEndereco().setRua(sc.nextLine());
					break;
				case "5":
					System.out.print("Novo número (" + f.getEndereco().getNumero() + "): ");
					f.getEndereco().setNumero(sc.nextLine());
					break;
				case "6":
					System.out.print("Novo complemento (" + f.getEndereco().getComplemento() + "): ");
					f.getEndereco().setComplemento(sc.nextLine());
					break;
				case "7":
					System.out.print("Novo bairro (" + f.getEndereco().getBairro() + "): ");
					f.getEndereco().setBairro(sc.nextLine());
					break;
				case "8":
					System.out.print("Novo CEP (" + f.getEndereco().getCep() + "): ");
					f.getEndereco().setCep(sc.nextLine());
					break;
				case "9":
					System.out.print("Nova cidade (" + f.getEndereco().getCidade() + "): ");
					f.getEndereco().setCidade(sc.nextLine());
					break;
				case "10":
					System.out.print("Novo estado (" + f.getEndereco().getEstado() + "): ");
					f.getEndereco().setEstado(sc.nextLine());
					break;
				case "11":
					System.out.print("Novo CNPJ (" + f.getCnpj() + "): ");
					f.setCnpj(sc.nextLine());
					break;
				case "12":
					System.out.print("Nova descrição (" + f.getDescricao() + "): ");
					f.setDescricao(sc.nextLine());
					break;
				default:
					System.out.println("Opção inválida.");
				}

				System.out.print("\nDeseja alterar mais algum campo? (sim/não): ");
				String resposta = sc.nextLine();
				if (!resposta.equalsIgnoreCase("sim") && !resposta.equalsIgnoreCase("s")) {
					continuar = false;
				}
			}
			System.out.println("Fornecedor alterado com sucesso!");

		} catch (NumberFormatException e) {
			System.out.println("Entrada inválida. Por favor, digite um número.");
		} catch (Exception e) {
			System.out.println("Ocorreu um erro ao alterar o cliente: " + e.getMessage());
		}
	}

	public void removerFornecedor(Scanner sc, Loja loja, Utils utils) {
		System.out.println("\n=== REMOVER FORNECEDOR ===");

		List<Fornecedor> fornecedores = loja.getFornecedores();
		List<Produto> produtos = loja.getProdutos();

		if (fornecedores.isEmpty()) {
			System.out.println("Nenhum fornecedor cadastrado.");
			return;
		}
		consultarTodosFornecedores(sc, loja, utils);

		System.out.println("Qual o número do fornecedor que deseja remover?");
		int nro;
		try {
			nro = Integer.parseInt(sc.nextLine());
			int indiceFornecedor = nro - 1;

			if (indiceFornecedor < 0 || indiceFornecedor >= fornecedores.size()) {
				System.out.println("Número de fornecedor inválido. Por favor, insira um número da lista.");
				return;
			}
			Fornecedor f = fornecedores.get(indiceFornecedor);

			for (Produto p : produtos) {
				if (p != null && p.getFornecedor() != null && p.getFornecedor().equals(f)) {
					System.out.println("Existem produtos vinculados ao fornecedor " + f.getNome()
							+ ". Não é possível finalizar a exclusão.");
					return;
				}
			}

			loja.removeFornecedor(f);
			System.out.println("Fornecedor '" + f.getNome() + "' excluído com sucesso!");

		} catch (NumberFormatException e) {
			System.out.println("Entrada inválida. Por favor, digite um número.");
		} catch (Exception e) {
			System.out.println("Ocorreu um erro ao excluir o fornecedor: " + e.getMessage());
		}
	}

	public void consultarTodosFornecedores(Scanner sc, Loja loja, Utils utils) {
		System.out.println("--- Fornecedores cadastrados ---");

		List<Fornecedor> fornecedores = loja.getFornecedores();
		if (fornecedores.isEmpty()) {
			System.out.println("Nenhum fornecedor cadastrado no sistema!");
			return;
		}

		while (true) {
			System.out.printf(" %-3s | %-30s | %-15s | %-18s\n", utils.formatarCampo("Nº", 3),
					utils.formatarCampo("Nome", 30), utils.formatarCampo("Telefone", 15),
					utils.formatarCampo("CNPJ", 18));
			System.out.println(
					"------------------------------------------------------------------------------------------");

			int cont = 1;
			for (Fornecedor f : fornecedores) {
				System.out.printf(" %s | %s | %s | %s \n", utils.formatarCampo(cont, 3),
						utils.formatarCampo(f.getNome(), 30), utils.formatarCampo(f.getTelefone(), 15),
						utils.formatarCampo(f.getCnpj(), 18));
				cont++;
			}

			// ---------------------------------------------------------------------------->
			// Pergunta
			System.out.println("\nDeseja visualizar um fornecedor específico?");
			System.out.print("Digite o número correspondente ou 'n' caso não deseje: ");
			String resp = sc.nextLine();

			if (resp.equalsIgnoreCase("n") || resp.equalsIgnoreCase("não") || resp.equalsIgnoreCase("nao")) {
				break;
			}

			if (utils.numero(resp)) {
				int nro = Integer.parseInt(resp);
				nro--;
				if (nro >= 0 && nro < fornecedores.size()) {
					System.out.println("\n--- Detalhes do Fornecedor ---");
					Fornecedor f = fornecedores.get(nro);
					System.out.println(f);
				} else {
					System.out.println("Número fora da lista!");
				}
			} else {
				System.out.println("Valor inválido!");
			}
		}
	}

	public void consultarFornecedor(Scanner sc, Loja loja) {
		System.out.println("\n=== CONSULTAR FORNECEDOR ===");

		List<Fornecedor> fornecedores = loja.getFornecedores();
		if (fornecedores.isEmpty()) {
			System.out.println("Nenhum fornecedor cadastrado no sistema!");
			return;
		}

		System.out.println("\nDeseja consultar o fornecedor por (1)ID ou (2)Nome?");
		boolean encontrou = false;
		try {
			int opcao = Integer.parseInt(sc.nextLine());
			switch (opcao) {
			case 1:
				System.out.print("Digite o ID do fornecedor: ");
				int id = Integer.parseInt(sc.nextLine());

				for (Fornecedor f : fornecedores) {
					if (f != null && f.getId() == id) {
						System.out.println(f);
						encontrou = true;
					}
				}

				if (!encontrou) {
					System.out.println("Nenhum fornecedor encontrado com esse ID.");
				}
				break;

			case 2:
				System.out.print("Digite o nome do fornecedor: ");
				String termo = sc.nextLine().toLowerCase();

				for (Fornecedor f : fornecedores) {
					if (f != null && f.getNome().toLowerCase().contains(termo)) {
						System.out.println("\n" + f);
						encontrou = true;
					}
				}

				if (!encontrou) {
					System.out.println("Nenhum fornecedor encontrado com esse nome.");
				}
				break;

			default:
				System.out.println("Opção inválida.");
			}
		} catch (NumberFormatException e) {
			System.out.println("Entrada inválida. Por favor, digite um número.");
		} catch (Exception e) {
			System.out.println("Ocorreu um erro ao consultar o fornecedor: " + e.getMessage());
		}
	}

	// FUNÇÕES PRODUTO
	// ---------------------------------------------------------------------------------------

	public void cadastrarProduto(Scanner sc, Loja loja, Utils utils) {
		System.out.println("\n=== CADASTRAR PRODUTO ===");

		List<Fornecedor> fornecedores = loja.getFornecedores();

		if (fornecedores.isEmpty()) {
			System.out.println("Nenhum fornecedor cadastrado. Não é possível cadastrar um novo produto.");
			return;
		}

		System.out.print("Nome: ");
		String nome = sc.nextLine();

		System.out.print("Descrição: ");
		String descricao = sc.nextLine();
		
		double preco;
		try {
			System.out.print("Preço: R$");
			preco = Double.parseDouble(sc.nextLine());
		}catch(NumberFormatException e){
			System.out.println("O valor do produto deve ser escrito com '.' caso tenha decimais. Refaça esse cadastro (O produto não foi incluido).");
			return;
		}
		int quantidade;
		do {
			System.out.print("Quantidade em estoque: ");
			quantidade = Integer.parseInt(sc.nextLine());
			if (quantidade < 0) {
				System.out.println("Quantidade deve ser maior ou igual a 0.");
			}
		} while (quantidade < 0);

		System.out.print("Fornecedor: \n");
		consultarTodosFornecedores(sc, loja, utils);

		System.out.println("Digite o número do fornecedor do produto: ");
		Fornecedor fornecedor;
		int nro, indiceFornecedor;
		try {
			nro = Integer.parseInt(sc.nextLine());
			indiceFornecedor = nro - 1;

			while (indiceFornecedor < 0 || indiceFornecedor >= fornecedores.size()) {
				System.out.println("Número de fornecedor inválido. Por favor, insira um número da lista:");
				nro = Integer.parseInt(sc.nextLine());
				indiceFornecedor = nro - 1;
			}

			fornecedor = fornecedores.get(indiceFornecedor);

			Estoque estoque = new Estoque(quantidade, preco);

			Produto novoProduto = new Produto(nome, descricao, fornecedor, estoque);
			loja.addProduto(novoProduto);

			System.out.println("Produto de ID " + novoProduto.getId() + " incluído com sucesso!");
		} catch (NumberFormatException e) {
			System.out.println("Entrada inválida. Por favor, digite um número.");
		} catch (Exception e) {
			System.out.println("Ocorreu um erro ao cadastrar o produto: " + e.getMessage());
		}
	}

	public void removerProduto(Scanner sc, Loja loja, Utils utils) {
		System.out.println("\n === EXCLUIR PRODUTO ===");

		List<Produto> produtos = loja.getProdutos();
		List<Pedido> pedidos = loja.getPedidos();

		if (produtos.isEmpty()) {
			System.out.println("Nenhum produto cadastrado.");
			return;
		}
		consultarTodosProdutos(sc, loja, utils, null);

		System.out.print("Qual o número do produto que deseja remover? ");
		int nro;
		try {
			nro = Integer.parseInt(sc.nextLine());
			int indiceProduto = nro - 1;

			if (indiceProduto < 0 || indiceProduto >= produtos.size()) {
				System.out.println("Número de fornecedor inválido. Por favor, insira um número da lista.");
				return;
			}
			Produto p = produtos.get(indiceProduto);

			for (Pedido ped : pedidos) {
				List<ItemPedido> itens = ped.getItens();
				for (ItemPedido i : itens) {
					if (i != null && i.getProduto().equals(p)) {
						System.out.println("O produto está vinculado ao pedido de ID " + ped.getId()
								+ ". Não é possível finalizar a exclusão.");
						return;
					}
				}
			}
			loja.removeProduto(p);
			System.out.println("Produto '" + p.getNome() + "' excluído com sucesso!");

		} catch (NumberFormatException e) {
			System.out.println("Entrada inválida. Por favor, digite um número.");
		} catch (Exception e) {
			System.out.println("Ocorreu um erro ao excluir o produto: " + e.getMessage());
		}
	}

	public void alterarProduto(Scanner sc, Loja loja, Utils utils) {
		System.out.println("\n === ALTERAR PRODUTO ===");
		List<Produto> produtos = loja.getProdutos();
		List<Fornecedor> fornecedores = loja.getFornecedores();

		if (produtos.isEmpty()) {
			System.out.println("Nenhum produto cadastrado.");
			return;
		}

		consultarTodosProdutos(sc, loja, utils, null);

		System.out.println("Qual o número do produto que deseja alterar?");
		int nro;
		try {
			nro = Integer.parseInt(sc.nextLine());
			int indiceProduto = nro - 1;

			if (indiceProduto < 0 || indiceProduto >= produtos.size()) {
				System.out.println("Número de produto inválido. Por favor, insira um número da lista.");
				return;
			}

			Produto p = produtos.get(indiceProduto);
			boolean continuar = true;
			while (continuar) {
				System.out.println("\nQual campo deseja alterar?");
				System.out.println("1 - Nome");
				System.out.println("2 - Descrição");
				System.out.println("3 - Fornecedor");
				System.out.print("Escolha (1 a 3): ");

				int opcao = Integer.parseInt(sc.nextLine());
				switch (opcao) {
				case 1:
					System.out.print("Novo nome (" + p.getNome() + "): ");
					p.setNome(sc.nextLine());
					break;
				case 2:
					System.out.print("Nova descrição (" + p.getDescricao() + "): ");
					p.setDescricao(sc.nextLine());
					break;
				case 3:
					if (fornecedores.isEmpty()) {
						System.out
								.println("Nenhum fornecedor cadastrado. Não é possível alterar esse campo do produto.");
						return;
					}
					consultarTodosFornecedores(sc, loja, utils);
					System.out.println("Digite o número do novo fornecedor do produto: ");

					Fornecedor fornecedor;
					nro = Integer.parseInt(sc.nextLine());
					int indiceFornecedor = nro - 1;

					while (indiceFornecedor < 0 || indiceFornecedor >= fornecedores.size()) {
						System.out.println("Número de fornecedor inválido. Por favor, insira um número da lista:");
						nro = Integer.parseInt(sc.nextLine());
						indiceFornecedor = nro - 1;
					}

					fornecedor = fornecedores.get(indiceFornecedor);
					p.setFornecedor(fornecedor);
					break;
				default:
					System.out.println("Opção inválida.");
				}

				System.out.print("\nDeseja alterar mais algum campo? (sim/não): ");
				String resposta = sc.nextLine();
				if (!resposta.equalsIgnoreCase("sim") && !resposta.equalsIgnoreCase("s")) {
					continuar = false;
				}
			}
			System.out.println("Produto alterado com sucesso!");
		} catch (NumberFormatException e) {
			System.out.println("Entrada inválida. Por favor, digite um número.");
		} catch (Exception e) {
			System.out.println("Ocorreu um erro ao alterar o produto: " + e.getMessage());
		}
	}

	public void consultarTodosProdutos(Scanner sc, Loja loja, Utils utils, Cliente cliente) {
		System.out.println("\n--- Produtos cadastrados ---");

		List<Produto> produtos = loja.getProdutos();
		if (produtos.isEmpty()) {
			System.out.println("Não há produtos para serem consultados");
			return;
		}

		System.out.printf(" %s | %s | %s | %s | %s\n", utils.formatarCampo("Nº", 3), utils.formatarCampo("Nome", 30),
				utils.formatarCampo("Quantidade", 15), utils.formatarCampo("Preço", 10),
				utils.formatarCampo("Fornecedor", 30));
		System.out
				.println("------------------------------------------------------------------------------------------");

		int cont = 1;
		for (Produto p : produtos) {
			System.out.printf(" %s | %s | %s | %s | %s\n", utils.formatarCampo(cont, 3),
					utils.formatarCampo(p.getNome(), 30),
					p.getEstoque().getQuantidade() > 0 ? utils.formatarCampo(p.getEstoque().getQuantidade(), 10)
							: utils.formatarCampo("INDISPONÍVEL", 15),
					utils.formatarCampo(p.getEstoque().getPreco(), 10),
					utils.formatarCampo(p.getFornecedor().getNome(), 30));
			cont++;
		}

		while (true) {
			System.out.println("\nDeseja visualizar um produto específico?");
			System.out.print("Digite o número correspondente ou 'n' caso não deseje: ");
			String resp = sc.nextLine();

			if (resp.equalsIgnoreCase("n") || resp.equalsIgnoreCase("não") || resp.equalsIgnoreCase("nao")) {
				break;
			}

			if (utils.numero(resp)) {
				int nro = Integer.parseInt(resp);
				nro--;
				if (nro >= 0 && nro < produtos.size()) {
					System.out.println("\n--- Detalhes do Produto ---");
					Produto p = produtos.get(nro);
					System.out.println(p);

					if (cliente != null && p.getEstoque().getQuantidade() > 0) {
						System.out.println("Caso deseje adicionar este produto ao seu carrinho, digite \"S\".");
						String adicionar = sc.nextLine();

						if (adicionar.equalsIgnoreCase("S")) {
							System.out.println("Digite a quantidade que deseja adicionar: ");
							try {
								int qtd = Integer.parseInt(sc.nextLine());
								if (p.getEstoque().getQuantidade() < qtd) {
									System.out.println("Quantidade indisponível. Este produto possui apenas "
											+ p.getEstoque().getQuantidade() + " unidades em estoque. \n"
											+ "Deseja adicionar ao carrinho?(s).");
									adicionar = sc.nextLine();
									if (adicionar.equalsIgnoreCase("s")) {
										ItemPedido novoItem = new ItemPedido(p, qtd);
										novoItem.calculaPreco();
										cliente.getCarrinho().addItens(novoItem);
										System.out.println("Item adicionado ao carrinho: " + novoItem);
									}
								}
							} catch (NumberFormatException e) {
								System.out.println("Entrada inválida. Por favor, digite um número.");
							} catch (Exception e) {
								System.out.println("Ocorreu um erro ao adicionar o produto: " + e.getMessage());
							}
						}
					}

				} else {
					System.out.println("Número fora da lista!");
				}
			} else {
				System.out.println("Valor inválido!");
			}
		}
	}

	public void consultarProduto(Scanner sc, Loja loja) {
		System.out.println("\n=== CONSULTAR PRODUTO ===");
		List<Produto> produtos = loja.getProdutos();
		if (produtos.isEmpty()) {
			System.out.println("Nenhum produto cadastrado no sistema!");
			return;
		}

		System.out.println("\nDeseja consultar o produto por (1)Código ou (2)Nome?");
		boolean encontrou = false;
		try {
			int opcao = Integer.parseInt(sc.nextLine());
			switch (opcao) {
			case 1:
				System.out.print("Digite o código do produto: ");
				int id = Integer.parseInt(sc.nextLine());

				for (Produto p : produtos) {
					if (p != null && p.getId() == id) {
						System.out.println(p);
						encontrou = true;
					}
				}

				if (!encontrou) {
					System.out.println("Nenhum produto encontrado com esse código.");
				}
				break;

			case 2:
				System.out.print("Digite o nome do produto: ");
				String termo = sc.nextLine().toLowerCase();

				for (Produto p : produtos) {
					if (p != null && p.getNome().toLowerCase().contains(termo)) {
						System.out.println("\n" + p);
						encontrou = true;
					}
				}

				if (!encontrou) {
					System.out.println("Nenhum produto encontrado com esse nome.");
				}
				break;

			default:
				System.out.println("Opção inválida.");
			}
		} catch (NumberFormatException e) {
			System.out.println("Entrada inválida. Por favor, digite um número.");
		} catch (Exception e) {
			System.out.println("Ocorreu um erro ao consultar o produto: " + e.getMessage());
		}
	}

	public Produto consultarProdutoPed(Scanner sc, Loja loja, Utils utils, Cliente logado) {
		List<Produto> produtos = loja.getProdutos();
		boolean voltar = false;
		while (true) {
			System.out.println("\n=== SELECIONAR PRODUTO ===");
			System.out.println("Deseja consultar o produto por:");
			System.out.println("(1) Código");
			System.out.println("(2) Nome");
			System.out.println("(3) Todos");
			System.out.println("Digite (0) para voltar.");
			System.out.println("Opção: ");
			try {
				int opcao = Integer.parseInt(sc.nextLine());

				switch (opcao) {
				case 0:
					voltar = true;
					break;
				case 1:
					while (true) {
						System.out.print("Digite o código do produto (ou 0 para voltar): ");
						int id = Integer.parseInt(sc.nextLine());
						if (id == 0)
							break;					

						boolean encontrou = false;
						for (Produto p : produtos) {
							if (p != null && p.getId() == id && p.getEstoque().getQuantidade() > 0) {
								
								for (ItemPedido i : logado.getCarrinho().getItens()) {
									if (i != null && i.getProduto().getId() == p.getId()) {
										System.out.println("Este produto já está no carrinho. Para alterar a quantidade desejada, utilize a opção \"3 - Alterar quantidades\"");
										return null;
									}
								}
								
								encontrou = true;
								System.out.println(p);

								System.out.print("Deseja incluir esse produto no carrinho? (s/n): ");
								String resp = sc.nextLine();

								if (resp.equalsIgnoreCase("s")) {
									return p;
								} else {
									break;
								}
							}
						}

						if (!encontrou) {
							System.out.println("Produto não encontrado. Tente novamente.");
						}
					}
					break;

				case 2:
					while (true) {
						System.out.print("Digite o nome ou parte do nome do produto: ");
						String nome = sc.nextLine().toLowerCase();

						List<Produto> encontrados = new ArrayList<>();
						for (Produto p : produtos) {
							if (p != null && p.getNome().toLowerCase().contains(nome)
									&& p.getEstoque().getQuantidade() > 0) {
								encontrados.add(p);
							}
						}

						if (encontrados.isEmpty()) {
							System.out.println("Nenhum produto encontrado com esse nome ou todos estão indisponíveis.");
							continue;
						}

						while (true) {
							System.out.println("\nProdutos encontrados:");
							for (Produto p : encontrados) {
								System.out.println(p);
							}

							System.out.print("\nDigite o código do produto desejado (ou 0 para voltar): ");
							int idEscolhido = Integer.parseInt(sc.nextLine());

							if (idEscolhido == 0)
								break;

							for (Produto p : encontrados) {
								if (p.getId() == idEscolhido) {
									for (ItemPedido i : logado.getCarrinho().getItens()) {
										if (i != null && i.getProduto().getId() == p.getId()) {
											System.out.println(
													"Este produto já está no carrinho. Para alterar a quantidade desejada, utilize a opção \"3 - Alterar quantidades\"");
											return null;
										}
									}
									return p;
								}
							}
							System.out.println("ID inválido. Tente novamente.");
						}
						break;
					}
					break;
				case 3:
					Produto p;
					consultarTodosProdutos(sc, loja, utils, null);
					while (true) {
						System.out.println("Digite o código do produto desejado (ou 0 para voltar): ");
						int escolha = Integer.parseInt(sc.nextLine());

						if (escolha == 0) {
							break;
						}
						escolha = escolha - 1;

						if (escolha < 0 || escolha >= produtos.size()) {
							System.out.println("Índice inválido. Tente novamente.");
							continue;
						}

						p = produtos.get(escolha);
						
						for (ItemPedido i : logado.getCarrinho().getItens()) {
							if (i != null && i.getProduto().getId() == p.getId()) {
								System.out.println("Este produto já está no carrinho. Para alterar a quantidade desejada, utilize a opção \"3 - Alterar quantidades\"");
								return null;
							}
						}

						if (p.getEstoque().getQuantidade() <= 0) {
							System.out.println(
									"Este produto está indisponível no momento. Por favor, selecione novamente.");
							continue;
						} else {
							return p;
						}
					}
					break;
				default:
					System.out.println("Opção inválida.");
				}

			} catch (NumberFormatException e) {
				System.out.println("Entrada inválida. Digite apenas números.");
			} catch (Exception e) {
				System.out.println("Erro: " + e.getMessage());
			}
			if (voltar == true) {
				return null;
			}
			// System.out.println("\nVocê deve escolher um produto para continuar.\n");
		}
	}

	// FUNÇÕES PEDIDO/CARRINHO
	// ---------------------------------------------------------------------------------------

	public void cadastrarItens(Scanner sc, Loja loja, Utils utils) {
		System.out.println("\n=== ADICIONAR ITENS AO CARRINHO ===");

		List<Produto> produtos = loja.getProdutos();
		if (produtos.isEmpty()) {
			System.out.println("Nenhum produto cadastrado no sistema!");
			return;
		}

		Cliente logado = utils.getUsuarioLogado().getCliente();
		Produto p;
		p = consultarProdutoPed(sc, loja, utils, logado);
		if (p == null) {
			System.out.println("Nenhum produto selecionado. Voltando ao carrinho...");
			return;
		}
		try {
			System.out.print("Qual a quantidade desejada? ");
			int qtd = Integer.parseInt(sc.nextLine());
			if (p.getEstoque().getQuantidade() < qtd) {
				System.out.println("Quantidade indisponível. Este produto possui apenas "
						+ p.getEstoque().getQuantidade() + " unidades em estoque. \n" + " Deseja adicionar "
						+ p.getEstoque().getQuantidade() + " " + p.getNome() + "(s)"
						+ " ao carrinho?(s). Para escolher outro produto, digite (n).");
				String resp = sc.nextLine();
				if (resp.equalsIgnoreCase("s")) {
					qtd = p.getEstoque().getQuantidade();
				} else {
					p = null;
					return;
				}
			}
			System.out.println("Produto: " + p.getNome() + " | Quantidade:" + qtd
					+ " | Preço unitário: R$" + p.getEstoque().getPreco() + " | Preço total da linha: R$"
					+ (qtd * p.getEstoque().getPreco()));

			String resp;
			System.out.println("Deseja confirmar o item? (s/n)");
			resp = sc.nextLine();
			if (resp.equalsIgnoreCase("s")) {
				ItemPedido item = new ItemPedido(p, qtd);
				logado.getCarrinho().addItens(item);
			} else {
				p = null;
				return;
			}
		} catch (NumberFormatException e) {
			System.out.println("Entrada inválida. Por favor, digite um número.");
		} catch (Exception e) {
			System.out.println("Ocorreu um erro ao adicionar o produto: " + e.getMessage());
		}
	}

	public void removerItemCarrinho(Scanner sc, Loja loja, Utils utils) {
		System.out.println("\n=== REMOVER ITEM DO CARRINHO ===");
		Cliente cliente = utils.getUsuarioLogado().getCliente();
		List<ItemPedido> itens = cliente.getCarrinho().getItens();

		if (itens.isEmpty()) {
			System.out.println("O carrinho está vazio.");
			return;
		}

		System.out.println("Deseja:");
		System.out.println("(1) Remover item específico");
		System.out.println("(2) Limpar todo o carrinho");
		System.out.println("Digite (0) para voltar.");
		System.out.print("Escolha uma opção: ");

		boolean voltar = false;
		try {
			int opcao = Integer.parseInt(sc.nextLine());

			switch (opcao) {
			case 0:
				voltar = true;
				break;
			case 1:
				ItemPedido item;
				for (int i = 0; i < itens.size(); i++) {
					item = itens.get(i);
					System.out.println(
							(i + 1) + ") " + item.getProduto().getNome() + " - Quantidade: " + item.getQuantidade());
				}

				System.out.print("Digite o número do item que deseja remover: ");
				int escolha = Integer.parseInt(sc.nextLine()) - 1;

				if (escolha < 0 || escolha >= itens.size()) {
					System.out.println("Índice inválido.");
					return;
				}
				item = itens.get(escolha);
				cliente.getCarrinho().removeItens(item);
				System.out.println("Item \"" + item.getProduto().getNome() + "\" removido do carrinho.");
				break;

			case 2:
				cliente.getCarrinho().limparItens();
				System.out.println("Carrinho limpo com sucesso.");
				break;

			default:
				System.out.println("Opção inválida.");
			}
		} catch (NumberFormatException e) {
			System.out.println("Entrada inválida. Digite um número.");
		}
		if (voltar == true) {
			System.out.println("Exclusão de item cancelada. Voltando ao carrinho...");
			return;
		}
	}

	public void exibirCarrinho(Loja loja, Cliente cliente) {
		// System.out.println("\n=== ITENS NO CARRINHO ===");

		List<ItemPedido> itens = cliente.getCarrinho().getItens();

		if (itens.isEmpty()) {
			System.out.println("O carrinho está vazio.");
			return;
		}
		int cont = 0;
		double total = 0;
		for (ItemPedido item : itens) {
			String nome = item.getProduto().getNome();
			int qtd = item.getQuantidade();
			double preco = item.getProduto().getEstoque().getPreco();
			double subtotal = qtd * preco;
			total += subtotal;
			cont++;

			System.out.printf("%d) %s | Quantidade: %d | Preço unitário: R$ %.2f | Subtotal: R$ %.2f\n", cont, nome,
					qtd, preco, subtotal);
		}

		System.out.printf("Total do carrinho: R$ %.2f\n", total);
	}

	public void realizarPedido(Scanner sc, Loja loja, Utils utils) {
//		passar item a item do carrinho e verificar se todos ainda estão em estoque/ se ainda há em estoque a quantidade adicionada no carrinho
//			se a quantidade no estoque for 0, remover item do carrinho 
//			se a quantidade no estoque for menor do que a do carrinho, avisar quantos tem e perguntar se quer fechar o pedido mesmo assim

//		datas e status já estão sendo definidos no constructor do Pedido, basta passar o carrinho por parametro no constructor
//		limpar carrinho (dar clear lista de itens)

		System.out.println("\n=== REALIZAR PEDIDO ===");
		Cliente c = utils.getUsuarioLogado().getCliente();
		List<ItemPedido> itens = c.getCarrinho().getItens();

		String opcao;
		for (ItemPedido i : itens) {
			if (i != null) {
				if (i.getProduto().getEstoque().getQuantidade() == 0) {
					System.out.println("O produto " + i.getProduto().getNome()
							+ " não possui estoque disponível no momento e será removido do carrinho.");
					c.getCarrinho().removeItens(i);
				} else if (i.getProduto().getEstoque().getQuantidade() < i.getQuantidade()) {
					System.out.println("Existem apenas " + i.getProduto().getEstoque().getQuantidade()
							+ " unidades do produto " + i.getProduto().getNome()
							+ " disponíveis no momento.\nDeseja (1) Manter a quantidade disponível no pedido ou (2) Remover o item do carrinho?");
					opcao = sc.nextLine();

					while (!opcao.equals("1") && !opcao.equals("2")) {
						System.out.println("Opção inválida. Tente novamente.");
						System.out.println(
								"Deseja (1) Manter a quantidade disponível no pedido ou (2) Remover o item do carrinho?");
						opcao = sc.nextLine();
					}

					if (opcao.equals("1")) {
						i.setQuantidade(i.getProduto().getEstoque().getQuantidade());
					} else if (opcao.equals("2")) {
						c.getCarrinho().removeItens(i);
					}
				}
			}
		}
		double totalPed = 0;
		System.out.println("\n --- Revisar Pedido ---");
		for (ItemPedido i : itens) {
			i.calculaPreco();
			System.out.println(i);
			totalPed = totalPed + i.getPreco();
		}

		System.out.println("\nSubtotal: R$" + String.valueOf(totalPed));
		totalPed = 1.17 * totalPed; // 17% de ICMS
		System.out.println("Total do pedido (17% de ICMS): R$" + String.format("%.2f", totalPed));

		System.out.println("Confirmar fechamento do pedido? (s/n)");
		opcao = sc.nextLine();
		while (!opcao.equalsIgnoreCase("s") && !opcao.equalsIgnoreCase("sim") && !opcao.equalsIgnoreCase("n")
				&& !opcao.equalsIgnoreCase("nao")) {
			System.out.println("Opção inválida. Tente novamente.");
			System.out.println("Confirmar fechamento do pedido? (s/n)");
			opcao = sc.nextLine();
		}

		if (opcao.equalsIgnoreCase("s") || opcao.equalsIgnoreCase("sim")) {
			Pedido novoPedido = new Pedido(c.getCarrinho());
			loja.addPedido(novoPedido);

			for (ItemPedido i : itens) { // ----------------------------------> ajustar quantidade em estoque								 
				int qtdEst = i.getProduto().getEstoque().getQuantidade();
				int qtdPed = i.getQuantidade();
				i.getProduto().getEstoque().setQuantidade(qtdEst - qtdPed);
			}

			c.getCarrinho().limparItens();

			System.out.println("O pedido #" + novoPedido.getId() + " foi criado com sucesso!");
			return;
		} else {
			System.out.println("O pedido não foi finalizado. Voltando ao carrinho...");
			return;
		}
	}

	public void consultarPedido(Scanner sc, Loja loja, Cliente c, Utils utils) {
	    List<Pedido> pedidos = loja.getPedidos();
	    List<Pedido> listaFinal = pedidos;

	    // Se for cliente, filtra os pedidos dele
	    if (c != null) {
	        listaFinal = new ArrayList<>();
	        for (Pedido p : pedidos) {
	            if (p.getCliente().equals(c)) {
	                listaFinal.add(p);
	            }
	        }
	    }

	    if (listaFinal.isEmpty()) {
	        System.out.println("Nenhum pedido encontrado.");
	        return;
	    }

	    System.out.println("Deseja filtrar os pedidos por:");
	    System.out.println("(1) ID");
	    System.out.println("(2) Intervalo de datas");
	    if (c == null) {
	        System.out.println("(3) Clientes");
	    }
	    System.out.print("Opção: ");

	    try {
	        int opcao = Integer.parseInt(sc.nextLine());
	        if ((c != null && opcao == 3) || (opcao < 1 || opcao > 3)) {
	            System.out.println("Entrada inválida.");
	            return;
	        }

	        if (opcao == 1) {
	            System.out.print("Digite o ID do pedido: ");
	            int id = Integer.parseInt(sc.nextLine());
	            boolean encontrou = false;

	            for (Pedido p : listaFinal) {
	                if (p.getId() == id) {
	                    System.out.println("\n=== Detalhes do Pedido ===");
	                    System.out.println(p);
	                    encontrou = true;
	                    break;
	                }
	            }

	            if (!encontrou) {
	                System.out.println("Nenhum pedido encontrado com esse ID.");
	            }

	            return;
	        }

	        if (opcao == 2) {
	            LocalDate data1, data2;
	            try {
	                System.out.print("Insira a primeira data (dd/mm/yyyy): ");
	                data1 = LocalDate.parse(sc.nextLine(), Pedido.getFormatador());

	                System.out.print("Insira a segunda data (dd/mm/yyyy): ");
	                data2 = LocalDate.parse(sc.nextLine(), Pedido.getFormatador());

	                if (data1.isAfter(data2)) {
	                    LocalDate aux = data1;
	                    data1 = data2;
	                    data2 = aux;
	                }

	                List<Pedido> filtrados = new ArrayList<>();
	                for (Pedido p : listaFinal) {
	                    LocalDate data = p.getDataPedido();
	                    if (!data.isBefore(data1) && !data.isAfter(data2)) {
	                        filtrados.add(p);
	                    }
	                }

	                listaFinal = filtrados;

	                if (listaFinal.isEmpty()) {
	                    System.out.println("Nenhum pedido encontrado nesse intervalo.");
	                    return;
	                }

	            } catch (DateTimeParseException e) {
	                System.out.println("Data inválida! Use o formato dd/mm/yyyy.");
	                return;
	            }

	        } else if (opcao == 3) {
	            consultarTodosClientes(sc, loja, null);
	            System.out.print("Digite o número do cliente da lista: ");
	            int nro = Integer.parseInt(sc.nextLine());
	            int indiceCliente = nro - 1;

	            List<Cliente> clientes = loja.getClientes();
	            if (indiceCliente < 0 || indiceCliente >= clientes.size()) {
	                System.out.println("Número de cliente inválido.");
	                return;
	            }

	            Cliente clienteSelecionado = clientes.get(indiceCliente);
	            List<Pedido> filtrados = new ArrayList<>();
	            for (Pedido p : pedidos) {
	                if (p.getCliente().equals(clienteSelecionado)) {
	                    filtrados.add(p);
	                }
	            }

	            listaFinal = filtrados;

	            if (listaFinal.isEmpty()) {
	                System.out.println("Esse cliente não possui pedidos.");
	                return;
	            }
	        }

	        System.out.println("\nPedidos encontrados:");
	        for (int i = 0; i < listaFinal.size(); i++) {
	            Pedido p = listaFinal.get(i);
	            System.out.printf("(%d) ID: %d | Cliente: %s | Data: %s | Total: R$ %.2f\n",
	                    i + 1,
	                    p.getId(),
	                    p.getCliente().getNome(),
	                    p.getDataPedidoFormatada(),
	                    p.getPrecoTotal());
	        }

	        // Escolher um pedido pelo índice da lista
	        System.out.print("\nDigite o número do pedido que deseja consultar: ");
	        int escolha = Integer.parseInt(sc.nextLine()) - 1;

	        if (escolha < 0 || escolha >= listaFinal.size()) {
	            System.out.println("Número inválido.");
	            return;
	        }

	        Pedido selecionado = listaFinal.get(escolha);
	        System.out.println("\n=== Detalhes do Pedido ===");
	        System.out.println(selecionado);

	    } catch (NumberFormatException e) {
	        System.out.println("Entrada inválida. Digite um número.");
	    } catch (Exception e) {
	        System.out.println("Erro: " + e.getMessage());
	    }
	}

	public void consultarTodosPedidos(Scanner sc, Loja loja, Utils utils, Cliente c) { // Passar cliente como null se
																						// for no menu do ADM
		System.out.println("--- Pedidos cadastrados ---");

		List<Pedido> todosPedidos = loja.getPedidos();
		List<Pedido> pedidosFiltrados = new ArrayList<>();

		// Se for cliente, filtra só os pedidos dele
		if (c != null) {
			for (Pedido p : todosPedidos) {
				if (p.getCliente().equals(c)) {
					pedidosFiltrados.add(p);
				}
			}
		} else {
			pedidosFiltrados = todosPedidos;
		}

		if (pedidosFiltrados.isEmpty()) {
			System.out.println("Não há pedidos para serem consultados.");
			return;
		}

		System.out.printf(" %s | %s | %-15s | %s\n", "Nº", "Cliente", "Data", "Situação");
		System.out.println("-----------------------------------------------------------");

		int cont = 1;
		for (Pedido p : pedidosFiltrados) {
			System.out.printf(" %s | %s | %s | %s\n", utils.formatarCampo(cont, 3), utils.formatarCampo(p.getCliente().getNome(), 30), p.getDataPedido(),
					utils.formatarCampo(p.getSituacao(), 15));
			cont++;
		}
		while (true) {
			System.out.println("\nDeseja visualizar um pedido específico?");
			System.out.print("Digite o número correspondente ou 'n' caso não deseje: ");
			String resp = sc.nextLine();

			if (resp.equalsIgnoreCase("n") || resp.equalsIgnoreCase("não") || resp.equalsIgnoreCase("nao")) {
				break;
			}

			if (utils.numero(resp)) {
				int nro = Integer.parseInt(resp) - 1;
				if (nro >= 0 && nro < pedidosFiltrados.size()) {
					Pedido p = pedidosFiltrados.get(nro);
					System.out.println("\n--- Detalhes do Pedido ---");
					System.out.println(p);
				} else {
					System.out.println("Número fora da lista!");
				}
			} else {
				System.out.println("Valor inválido!");
			}
		}
	}

	public void alterarQuantidadeItem(Scanner sc, Loja loja, Utils utils) {

		System.out.println("=== ALTERAR QUANTIDADES ===");
		List<ItemPedido> itens = utils.getUsuarioLogado().getCliente().getCarrinho().getItens();

		if (itens.isEmpty()) {
			System.out.println("O carrinho está vazio.");
			return;
		}

		int cont =0;
		for(ItemPedido i : itens) {
			cont++;
			System.out.println(String.valueOf(cont) + " - " + i);
		}
		
		System.out.println("\nInforme qual item deseja alterar a quantidade:");
		System.out.print("Opção: ");

		try {
			int nro = Integer.parseInt(sc.nextLine()) - 1;

			if (nro >= 0 && nro < itens.size()) {
				ItemPedido item = itens.get(nro);

				if (item.getProduto().getEstoque().getQuantidade() == 0) {
					System.out.println("Esse produto está indisponível no estoque.");
					System.out.println("Quantidade do produto no carrinho foi zerada!");
					item.setQuantidade(0);
					return;
				}

				int qtd;

				while (true) {
					System.out.print("Qual a quantidade que deseja? ");
					qtd = Integer.parseInt(sc.nextLine());

					if (qtd <= 0) {
						System.out.println("A quantidade deve ser maior que 0.");
						continue;
					}

					int estoque = item.getProduto().getEstoque().getQuantidade();

					if (qtd > estoque) {
						System.out.println("Quantidade indisponível. Apenas " + estoque + " unidades em estoque.");
						System.out.print("Deseja adicionar as " + estoque + " unidades disponíveis? (s/n): ");
						String resp = sc.nextLine();

						if (resp.equalsIgnoreCase("s")) {
							qtd = estoque;
							break;
						} else if (resp.equalsIgnoreCase("n")) {
							return;
						} else {
							System.out.println("Entrada inválida, refaça o processo");
							return;
						}
					} else {
						break; // deu tudo certo!!!
					}
				}

				item.setQuantidade(qtd);
				System.out.println("Quantidade atualizada com sucesso.");
			} else {
				System.out.println("Número fora da lista!");
			}
		} catch (NumberFormatException e) {
			System.out.println("Entrada inválida. Por favor, digite um número.");
		} catch (Exception e) {
			System.out.println("Ocorreu um erro ao f o item: " + e.getMessage());
		}
	}

	public void alterarSituacaoPedidoCli(Scanner sc, Loja loja, Utils utils) {

		System.out.println("\n=== ALTERAR SITUAÇÃO DO PEDIDO ===");
		List<Pedido> pedidos = loja.getPedidos();

		if (pedidos.isEmpty()) {
			System.out.println("Não há pedidos cadastrados!");
			return;
		}

		String entrada;
		String novaSituacao = "";
		List<Integer> idsDisponiveis = new ArrayList<>();

		while (true) {
			System.out.print("Escolha a nova situação:\n1 - Confirmar entrega\n2 - Cancelar\nOpção: ");
			entrada = sc.nextLine().trim();

			switch (entrada) {
			case "1":
				for (Pedido p : pedidos) {
					if (p.getSituacao().equalsIgnoreCase("Enviado")) {
						idsDisponiveis.add(p.getId());
						System.out.printf("ID: %d | Cliente: %s | Situação: %s | Data: %s\n", p.getId(),
								p.getCliente().getNome(), p.getSituacao(), p.getDataPedido());
					}
				}
				novaSituacao = "Entregue";
				break;
			case "2":
				for (Pedido p : pedidos) {
					if (!p.getSituacao().equalsIgnoreCase("Cancelado")
							&& !p.getSituacao().equalsIgnoreCase("Entregue")) {

						idsDisponiveis.add(p.getId());
						System.out.printf("ID: %d | Cliente: %s | Situação: %s | Data: %s\n", p.getId(),
								p.getCliente().getNome(), p.getSituacao(), p.getDataPedido());
					}
				}
				novaSituacao = "Cancelado";
				break;
			default:
				System.out.println("Opção inválida.");
				continue;
			}
			break;
		}

		if (idsDisponiveis.isEmpty()) {
			System.out.println("Nenhum pedido disponível para essa ação.");
			return;
		}

		System.out.print("Digite o ID do pedido que deseja alterar: ");
		String resp = sc.nextLine();

		if (!utils.numero(resp)) {
			System.out.println("Entrada inválida.");
			return;
		}
		try {
			int idEscolhido = Integer.parseInt(resp);

			if (!idsDisponiveis.contains(idEscolhido)) {
				System.out.println("ID inválido ou não disponível para alteração.");
				return;
			}

			Pedido pedido = null;
			for (Pedido p : pedidos) {
				if (p.getId() == idEscolhido) {
					pedido = p;
					break;
				}
			}

			if (pedido == null) {
				System.out.println("Pedido não encontrado.");
				return;
			}

			if (pedido.getSituacao().equalsIgnoreCase(novaSituacao)) {
				System.out.println("Esse pedido já está com essa situação.");
				return;
			}

			pedido.setSituacao(novaSituacao);

			if (novaSituacao.equalsIgnoreCase("CANCELADO")) {
				List<ItemPedido> itens = pedido.getItens(); // --------------------------> retorna a quantidade de
															// produtos ao estoque
				for (ItemPedido i : itens) {
					int qtdEst = i.getProduto().getEstoque().getQuantidade();
					int qtdPed = i.getQuantidade();
					i.getProduto().getEstoque().setQuantidade(qtdEst + qtdPed);
				}
			}

			System.out.println("Situação atualizada com sucesso.");
		} catch (NumberFormatException e) {
			System.out.println("Entrada inválida. Por favor, digite um número.");
		} catch (Exception e) {
			System.out.println("Ocorreu um erro ao alterar o estoque do produto: " + e.getMessage());
		}
	}

	public void alterarSituacaoPedido(Scanner sc, Loja loja, Utils utils) {
		System.out.println("\n=== ALTERAR SITUAÇÃO DO PEDIDO ===");
		List<Pedido> pedidos = loja.getPedidos();

		if (pedidos.isEmpty()) {
			System.out.println("Não há pedidos cadastrados!");
			return;
		}

		for (int i = 0; i < pedidos.size(); i++) {
			Pedido p = pedidos.get(i);
			System.out.printf("ID: %d | Cliente: %s | Situação: %s | Data: %s\n", p.getId(), p.getCliente().getNome(),
					p.getSituacao(), p.getDataPedido());
		}

		System.out.print("Digite o número do pedido que deseja alterar: ");
		String resp = sc.nextLine();

		if (!utils.numero(resp)) {
			System.out.println("Entrada inválida.");
			return;
		}
		try {
			int escolha = Integer.parseInt(resp) - 1;

			while (escolha < 0 || escolha >= pedidos.size()) {
				System.out.println("Número fora da lista. Escolha novamente:");
				escolha = Integer.parseInt(sc.nextLine()) - 1;
			}

			Pedido pedido = pedidos.get(escolha);

			if(pedido.getSituacao().equalsIgnoreCase("Entregue") || pedido.getSituacao().equalsIgnoreCase("Cancelado")) {
				System.out.println("\nO status desse pedido não pode ser alterado.");
				return;
			}
			
			String novaSituacao = "";
			while (true) {
				System.out.print("Escolha a nova situação:\n1 - Enviado\n2 - Cancelado\nOpção: ");
				String entrada = sc.nextLine().trim();

				switch (entrada) {
				case "1":
					novaSituacao = "Enviado";
					break;
				case "2":
					novaSituacao = "Cancelado";

					List<ItemPedido> itens = pedido.getItens(); // --------------------------> retorna a quantidade de
																// produtos ao estoque
					for (ItemPedido i : itens) {
						int qtdEst = i.getProduto().getEstoque().getQuantidade();
						int qtdPed = i.getQuantidade();
						i.getProduto().getEstoque().setQuantidade(qtdEst + qtdPed);
					}
					break;
				default:
					System.out.println("Opção inválida.");
					continue;
				}
				break;
			}

			pedido.setSituacao(novaSituacao);
			System.out.println("Situação atualizada com sucesso.");
		} catch (NumberFormatException e) {
			System.out.println("Entrada inválida. Por favor, digite um número.");
		} catch (Exception e) {
			System.out.println("Ocorreu um erro ao alterar o estoque do produto: " + e.getMessage());
		}
	}

	public void removerPedido(Scanner sc, Loja loja, Utils utils) {

		// apenas pedidos com status de cancelado

		// se todos os itens do pedido forem excluidos, o pedido é tbm
		// exclur o pedido retorna a quantidade de produto de cada item ao estoque, algo
		// assim:

//		for(ItemPedido i : itens) { //----------------------------------------------------> ajustar quantidade em estoque
//			int qtdEst = i.getProduto().getEstoque().getQuantidade();
//			int qtdPed = i.getQuantidade();
//			i.getProduto().getEstoque().setQuantidade(qtdEst + qtdPed);
//		}

		System.out.println("\n=== EXCLUIR PEDIDO ===");
		List<Pedido> pedidos = loja.getPedidos();
		consultarTodosPedidos(sc, loja, utils, null);
		
		if(pedidos.isEmpty()) {
			return;
		}
		
		String opcao;
		while (true) {
			System.out
					.println("Qual o número do pedido que deseja excluir? Digite (0) para voltar ao menu de pedidos.");
			int nro;
			try {
				nro = Integer.parseInt(sc.nextLine());
				if (nro == 0) {
					break;
				}

				int indicePedido = nro - 1;
				if (indicePedido < 0 || indicePedido >= pedidos.size()) {
					System.out.println("Número de pedido inválido. Por favor, insira um número da lista.");
					continue;
				}

				Pedido p = pedidos.get(indicePedido);
				if (!p.getSituacao().equalsIgnoreCase("CANCELADO")) {
					System.out.println("É possível excluir somente pedidos cancelados.\n");
					continue;
				}

				System.out.println("Confirmar exclusão do pedido #" + p.getId() + "? (s/n)");

				opcao = sc.nextLine();
				while (!opcao.equalsIgnoreCase("s") && !opcao.equalsIgnoreCase("sim") && !opcao.equalsIgnoreCase("n")
						&& !opcao.equalsIgnoreCase("nao")) {
					System.out.println("Opção inválida. Tente novamente.");
					System.out.println("Confirmar exclusão do pedido #" + p.getId() + "? (s/n)");
					opcao = sc.nextLine();
				}

				if (opcao.equalsIgnoreCase("s") || opcao.equalsIgnoreCase("sim")) {
					loja.removePedido(p);
				} else {
					continue;
				}

				System.out.println("Deseja excluir mais algum pedido? (s/n)");
				opcao = sc.nextLine();
				while (!opcao.equalsIgnoreCase("s") && !opcao.equalsIgnoreCase("sim") && !opcao.equalsIgnoreCase("n")
						&& !opcao.equalsIgnoreCase("nao")) {
					System.out.println("Opção inválida. Tente novamente.");
					System.out.println("Deseja excluir mais algum pedido? (s/n)");
					opcao = sc.nextLine();
				}

				if (opcao.equalsIgnoreCase("s") || opcao.equalsIgnoreCase("sim")) {
					continue;
				} else {
					break;
				}

			} catch (NumberFormatException e) {
				System.out.println("Entrada inválida. Por favor, digite um número.");
			} catch (Exception e) {
				System.out.println("Ocorreu um erro ao alterar o estoque do produto: " + e.getMessage());
			}
		}
	}

	public void alterarQtdEstoque(Scanner sc, Loja loja, Utils utils) {
		System.out.println("\n=== ALTERAR QUANTIDADES ===");

		List<Produto> produtos = loja.getProdutos();
		String opcao;
		consultarTodosProdutos(sc, loja, utils, null);
		if(produtos.isEmpty()) {
			return;
		}
		
		while (true) {
			System.out.println("Qual o número do produto que deseja alterar?");
			int nro;
			try {
				nro = Integer.parseInt(sc.nextLine());
				int indiceProduto = nro - 1;

				if (indiceProduto < 0 || indiceProduto >= produtos.size()) {
					System.out.println("Número de produto inválido. Por favor, insira um número da lista.");
					continue;
				}
				Produto p = produtos.get(indiceProduto);
				System.out.println("Digite a nova quantidade em estoque do produto " + p.getNome() + ":");

				int qtd = Integer.parseInt(sc.nextLine());
				while (qtd < 0) {
					System.out.println("A quantidade em estoque não pode ser negativa. Tente novamente.");
					System.out.println("Digite a nova quantidade em estoque do produto " + p.getNome() + ":");
					qtd = Integer.parseInt(sc.nextLine());
				}

				p.getEstoque().setQuantidade(qtd);
				System.out.println("Produto alterado com sucesso!\n");

				System.out.println("Deseja alterar a quantidade de mais algum produto? (s/n)");
				opcao = sc.nextLine();
				while (!opcao.equalsIgnoreCase("s") && !opcao.equalsIgnoreCase("sim") && !opcao.equalsIgnoreCase("n")
						&& !opcao.equalsIgnoreCase("nao")) {
					System.out.println("Opção inválida. Tente novamente.");
					System.out.println("Deseja alterar a quantidade de mais algum produto? (s/n)");
					opcao = sc.nextLine();
				}

				if (opcao.equalsIgnoreCase("s") || opcao.equalsIgnoreCase("sim")) {
					continue;
				} else {
					break;
				}
			} catch (NumberFormatException e) {
				System.out.println("Entrada inválida. Por favor, digite um número.");
			} catch (Exception e) {
				System.out.println("Ocorreu um erro ao alterar o estoque do produto: " + e.getMessage());
			}
		}
	}

	public void alterarPrecoEstoque(Scanner sc, Loja loja, Utils utils) {
		System.out.println("\n=== ALTERAR PREÇOS ===");

		List<Produto> produtos = loja.getProdutos();
		String opcao;
		consultarTodosProdutos(sc, loja, utils, null);
		if(produtos.isEmpty()) {
			return;
		}
		
		while (true) {
			System.out.println("Qual o número do produto que deseja alterar?"); 
			int nro;
			try {
				nro = Integer.parseInt(sc.nextLine());
				int indiceProduto = nro - 1;

				if (indiceProduto < 0 || indiceProduto >= produtos.size()) {
					System.out.println("Número de produto inválido. Por favor, insira um número da lista.");
					continue;
				}
				Produto p = produtos.get(indiceProduto);
				System.out.println("Digite o novo preço unitário do produto " + p.getNome() + ":");
				double preco;
				try{
					preco = Double.parseDouble(sc.nextLine());
					while (preco < 0) {
						System.out.println("O preço unitário do produto não pode ser negativo. Tente novamente.");
						System.out.println("Digite o novo preço unitário do produto " + p.getNome() + ":");
						preco = Double.parseDouble(sc.nextLine());
					}
				}catch(NumberFormatException e){
					System.out.println("O valor do produto deve ser escrito com '.' caso tenha decimais. Refaça esse cadastro (O produto não foi alterado).");
					return;
				}

				p.getEstoque().setPreco(preco);
				;
				System.out.println("Produto alterado com sucesso!\n");

				System.out.println("Deseja alterar o preço de mais algum produto? (s/n)");
				opcao = sc.nextLine();
				while (!opcao.equalsIgnoreCase("s") && !opcao.equalsIgnoreCase("sim") && !opcao.equalsIgnoreCase("n")
						&& !opcao.equalsIgnoreCase("nao")) {
					System.out.println("Opção inválida. Tente novamente.");
					System.out.println("Deseja alterar o preço de mais algum produto? (s/n)");
					opcao = sc.nextLine();
				}

				if (opcao.equalsIgnoreCase("s") || opcao.equalsIgnoreCase("sim")) {
					continue;
				} else {
					break;
				}
			} catch (NumberFormatException e) {
				System.out.println("Entrada inválida. Por favor, digite um número.");
			} catch (Exception e) {
				System.out.println("Ocorreu um erro ao alterar o preço do produto: " + e.getMessage());
			}
		}
	}

	// FUNÇÕES ARQUIVOS
	// ---------------------------------------------------------------------------------------

	public void salvarDadosLoja(Loja loja) {
		salvarLista(loja.getClientes(), "clientes.dat");
		salvarLista(loja.getFornecedores(), "fornecedores.dat");
		salvarLista(loja.getProdutos(), "produtos.dat");
		salvarLista(loja.getPedidos(), "pedidos.dat");
		salvarLista(loja.getUsuarios(), "usuarios.dat");	
	}
	
	public void carregarDadosLoja(Loja loja) {
		List<Cliente> tempClientes = carregarLista("clientes.dat");
        List<Fornecedor> tempFornecedores = carregarLista("fornecedores.dat");
        List<Produto> tempProdutos = carregarLista("produtos.dat");
        List<Pedido> tempPedidos = carregarLista("pedidos.dat");
        List<Usuario> tempUsuarios = carregarLista("usuarios.dat");

        // reinicializar as listas da Loja com ArrayLists contendo os dados carregados para que as listas sejam modificáveis
        loja.setClientes(new ArrayList<>(tempClientes));
        loja.setFornecedores(new ArrayList<>(tempFornecedores));
        loja.setProdutos(new ArrayList<>(tempProdutos));
        loja.setPedidos(new ArrayList<>(tempPedidos));
        loja.setUsuarios(new ArrayList<>(tempUsuarios));
		
		int maxPessoaId = 0;
        for (Cliente cliente : loja.getClientes()) {
            if (cliente.getId() > maxPessoaId) {
                maxPessoaId = cliente.getId();
            }
        }
        for (Fornecedor fornecedor : loja.getFornecedores()) {
            if (fornecedor.getId() > maxPessoaId) {
                maxPessoaId = fornecedor.getId();
            }
        }
        Pessoa.setProximoId(maxPessoaId + 1);

        int maxProdutoId = 0;
        for (Produto produto : loja.getProdutos()) {
            if (produto.getId() > maxProdutoId) {
                maxProdutoId = produto.getId();
            }
        }
        Produto.setProximoId(maxProdutoId + 1);

        int maxPedidoId = 0;
        for (Pedido pedido : loja.getPedidos()) {
            if (pedido.getId() > maxPedidoId) {
                maxPedidoId = pedido.getId();
            }
        }
        Pedido.setProximoId(maxPedidoId + 1);
	}

	private <T> void salvarLista(List<T> lista, String nomeArquivo) {
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeArquivo))) {
			oos.writeObject(lista);
		} catch (IOException e) {
			System.err.println("Erro ao salvar o arquivo  " + nomeArquivo + ": " + e.getMessage());
		}
	}

	private <T> List<T> carregarLista(String nomeArquivo) {
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomeArquivo))) {
			return (List<T>) ois.readObject();
		} catch (FileNotFoundException e) {
			return new ArrayList<>();
		} catch (IOException | ClassNotFoundException e) {
			System.err.println("Erro ao carregar o arquivo " + nomeArquivo + ": " + e.getMessage());
			return new ArrayList<>();
		}
	}
}
