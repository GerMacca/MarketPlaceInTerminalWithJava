package ucs;

import java.io.Serializable;

public class Estoque implements Serializable {
	private static final long serialVersionUID = 1L;
    private int quantidade;
    private double preco;

    public Estoque(int quantidade, double preco) {
        this.quantidade = quantidade;
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }


    public String toString() {
        return  "Quantidade: " + quantidade +
                "Preco: " + preco + "\n";
    }
} 
