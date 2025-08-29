package ucs;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido implements Serializable {
	private static final long serialVersionUID = 1L;
	private int id;
	private LocalDate dataPedido;
	private LocalDate dataEntrega;
	private LocalDate dataEnvio;
	private LocalDate dataCancelamento;
	private String situacao; // NOVO, ENVIADO, ENTREGUE ou CANCELADO
	private Cliente cliente;
	private List<ItemPedido> itens;
	private double precoTotal;
	
	private static int proximoId = 1;

	private static final DateTimeFormatter FORMATADOR = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	public Pedido(Carrinho carrinho) {
		this.id = gerarProximoId();
		this.dataPedido = LocalDate.now();
		this.dataEntrega = null;
		this.dataEnvio = null;
		this.dataCancelamento = null;
		this.situacao = "Novo";
		this.cliente = carrinho.getCliente();
		this.itens = new ArrayList<>(carrinho.getItens());
		this.precoTotal = calculaPrecoTotal(carrinho);
	}
	
	public static int getProximoId() {
		return proximoId;
	}

	public static void setProximoId(int proximoId) {
		Pedido.proximoId = proximoId;
	}

	private double calculaPrecoTotal(Carrinho c) {
		double total = 0;
		for(ItemPedido i: c.getItens()) {
			i.calculaPreco();
			total = total + i.getPreco(); 
		}
		return 1.17 * total;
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

	public LocalDate getDataPedido() {
		return dataPedido;
	}

	public void setDataPedido(LocalDate dataPedido) {
		this.dataPedido = dataPedido;
	}

	public LocalDate getDataEntrega() {
		return dataEntrega;
	}

	public void setDataEntrega(LocalDate dataEntrega) {
		this.dataEntrega = dataEntrega;
	}
	
	public LocalDate getDataEnvio() {
		return dataEnvio;
	}

	public void setDataEnvio(LocalDate dataEnvio) {
		this.dataEnvio = dataEnvio;
	}

	public LocalDate getDataCancelamento() {
		return dataCancelamento;
	}

	public void setDataCancelamento(LocalDate dataCancelamento) {
		this.dataCancelamento = dataCancelamento;
	}

	public String getSituacao() {
		return situacao;
	}

	public void setSituacao(String situacao) {
		this.situacao = situacao;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public List<ItemPedido> getItens() {
		return Collections.unmodifiableList(this.itens);
	}
	
	public double getPrecoTotal() {
		return precoTotal;
	}

	public void setPrecoTotal(double precoTotal) {
		this.precoTotal = precoTotal;
	}

	public static DateTimeFormatter getFormatador() {
		return FORMATADOR;
	}

	public String getDataPedidoFormatada() {
		return dataPedido.format(FORMATADOR);
	}

	public String getDataEntregaFormatada() {
		return dataEntrega.format(FORMATADOR);
	}
	
	public String getDataEnvioFormatada() {
		return dataEnvio.format(FORMATADOR);
	}

	public String getDataCancelamentoFormatada() {
		return dataCancelamento.format(FORMATADOR);
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Pedido #").append(id).append("\nData do Pedido: ").append(getDataPedidoFormatada())
				.append("\nData de Entrega: ").append(dataEntrega != null ? getDataEntregaFormatada() : "Não definida")
				.append("\nSituação: ").append(situacao).append("\nCliente: ").append(cliente).append("\nVALOR TOTAL: ").append(precoTotal);

		if (itens.isEmpty()) {
			sb.append("\nItens: Nenhum item adicionado.");
		} else {
			sb.append("\nItens:\n");
			for (ItemPedido item : itens) {
				sb.append("- ").append(item);
			}
		}

		return sb.toString();
	}
}
