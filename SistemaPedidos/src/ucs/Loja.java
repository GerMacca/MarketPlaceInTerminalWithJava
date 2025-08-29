package ucs;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Loja implements Serializable {
	private static final long serialVersionUID = 1L;
    private List<Cliente> Clientes;
    private List<Fornecedor> Fornecedores;
    private List<Produto> Produtos;        
    private List<Pedido> Pedidos;
    private List<Usuario> Usuarios;
    //private List<Carrinho> Carrinhos;

	public Loja() {
        this.Clientes = new ArrayList<>();
        this.Fornecedores = new ArrayList<>();
        this.Produtos = new ArrayList<>();
        this.Pedidos = new ArrayList<>();
        this.Usuarios = new ArrayList<>();
        //this.Carrinhos = new ArrayList<>();
    }
    
    // CLIENTES
    
    public List<Cliente> getClientes() {
        return Collections.unmodifiableList(this.Clientes);
    }
    
    public void addCliente(Cliente c) {
    	this.Clientes.add(c);
    }
    
    public void removeCliente(Cliente c) {
    	if (c != null)
    		this.Clientes.remove(c);
    }
    
    public void setClientes(List<Cliente> clientes) {
        this.Clientes = clientes;
    }
    
    // FORNECEDORES
    
    public List<Fornecedor> getFornecedores() {
        return Collections.unmodifiableList(this.Fornecedores);
    }
    
    public void addFornecedor(Fornecedor c) {
    	this.Fornecedores.add(c);
    }
    
    public void removeFornecedor(Fornecedor c) {
    	if (c != null)
    		this.Fornecedores.remove(c);
    }
    
    public void setFornecedores(List<Fornecedor> fornecedores) {
        this.Fornecedores = fornecedores;
    }
    
    // PRODUTOS
    
    public List<Produto> getProdutos() {
    	return Collections.unmodifiableList(this.Produtos);
    }
    
    public void addProduto(Produto c) {
    	this.Produtos.add(c);
    }
    
    public void removeProduto(Produto c) {
    	if (c != null)
    		this.Produtos.remove(c);
    }
    
    public void setProdutos(List<Produto> produtos) {
        this.Produtos = produtos;
    }
    
    // PEDIDOS
    
    public List<Pedido> getPedidos() {
        return Collections.unmodifiableList(this.Pedidos);
    }
    
    public void addPedido(Pedido c) {
    	this.Pedidos.add(c);
    }
    
    public void removePedido(Pedido c) {
    	if (c != null)
    		this.Pedidos.remove(c);
    }
    
    public void setPedidos(List<Pedido> pedidos) {
        this.Pedidos = pedidos;
    }

    
    // USUÁRIOS
    
    public List<Usuario> getUsuarios() {
        return Collections.unmodifiableList(this.Usuarios);
    }
    
    public void addUsuario(Usuario c) {
    	this.Usuarios.add(c);
    }
    
    public void removeUsuario(Usuario c) {
    	if (c != null)	
    		this.Usuarios.remove(c);
    }
    
    public void setUsuarios(List<Usuario> usuarios) {
        this.Usuarios = usuarios;
    }
    // CARRINHOS
    
//    public List<Carrinho> getCarrinhos() {
//        return Collections.unmodifiableList(this.Carrinhos);
//    }
//    
//    public void addCarrinho(Carrinho c) {
//    	this.Carrinhos.add(c);
//    }
//    
//    public void removeCarrinho(Carrinho c) {
//    	if (c != null)
//    		this.Carrinhos.remove(c);
//    }
//   
}
