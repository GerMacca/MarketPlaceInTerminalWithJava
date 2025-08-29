package ucs;

import java.io.Serializable;

public class ItemPedido implements Serializable {
	private static final long serialVersionUID = 1L;
    private Produto produto;
    private int quantidade;
    private double preco;

    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.preco = quantidade * produto.getEstoque().getPreco();
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public void setProduto(Produto produto) {
		this.produto = produto;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public void calculaPreco() {
		if(produto != null)
			this.preco = quantidade * produto.getEstoque().getPreco();
	}
	
	public String toString() {
		String qtd = String.valueOf(quantidade);
		if(quantidade == 0) {
			qtd = "Indisponível";
		}
		
        return produto.getNome() + " | Quantidade: " + qtd + " | Preço unit.: R$" + String.valueOf(produto.getEstoque().getPreco()) + " | Total Item: R$" + String.valueOf(preco) + "\n"; 
    }
}

