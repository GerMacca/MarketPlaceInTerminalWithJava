package ucs;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Carrinho implements Serializable {	
	private static final long serialVersionUID = 1L;
	private List<ItemPedido> itens;
	private Cliente cliente;
	
	public Carrinho(Cliente cliente) {
		this.cliente = cliente;
		this.itens = new ArrayList<>();
	}
	
	public List<ItemPedido> getItens() {
		return Collections.unmodifiableList(this.itens);
	}
	
    public void addItens(ItemPedido c) {
    	this.itens.add(c);
    }
    
    public void removeItens(ItemPedido c) {
    	if (c != null)
    		this.itens.remove(c);
    }
    
    public void limparItens() {
    	this.itens.clear();
    }

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
    
}
