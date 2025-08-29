package ucs;

import java.io.Serializable;
import java.util.Objects;

public class Pessoa implements Serializable {
	private static final long serialVersionUID = 1L;
    private int id;
    private String nome;
    private String telefone;
    private String email;
    private Endereco endereco;
    private static int proximoId = 1;
    
    public Pessoa(String nome, String telefone, String email, Endereco endereco) {
        this.id = gerarProximoId();
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
    }
    
    public static int getProximoId() {
		return proximoId;
	}

	public static void setProximoId(int proximoId) {
		Pessoa.proximoId = proximoId;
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

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Endereco getEndereco() {
		return endereco;
	}

	public void setEndereco(Endereco endereco) {
		this.endereco = endereco;
	}
	
	public String toString() {
	    return "\n" +
	    	   "ID: " + id +
	           "\nNome: " + nome +
	           "\nTelefone: " + telefone +
	           "\nEmail: " + email +
	           "\nEndereço: " + endereco.toString(); 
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
		Pessoa other = (Pessoa) obj;
		return id == other.id;
	}
}