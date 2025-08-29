package ucs;

import java.io.Serializable;

public class Usuario implements Serializable {
	private static final long serialVersionUID = 1L;
    private String login;
    private String senha;
    private String tipo;
    private String nome;
    private Cliente cliente;

    public Usuario(String login, String senha, String tipo, String nome) {
        this.login = login;
        this.senha = senha;
        this.tipo = tipo;
        this.nome = nome; 
    }
    
    public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Usuario(String login, String senha, String tipo, String nome, Cliente cliente) {
        this.login = login;
        this.senha = senha;
        this.tipo = tipo;
        this.nome = nome;
        this.cliente = cliente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLogin() {
        return login;
    }

    public String getSenha() {
        return senha;
    }

    public String getTipo() {
        return tipo;
    }
}
