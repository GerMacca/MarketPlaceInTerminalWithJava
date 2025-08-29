package ucs;

public class Utils {
	
	private Usuario usuarioLogado;
	
    public void setUsuarioLogado(Usuario usuario) {
        this.usuarioLogado = usuario;
    }

    public Usuario getUsuarioLogado() {
        return usuarioLogado;
    }
	
    public String formatarCampo(String texto, int tamanho) {
        if (texto.length() > tamanho) {
            return texto.substring(0, tamanho);
        } else {
            return String.format("%-" + tamanho + "s", texto);
        }
    }
    
    public String formatarCampo(int valor, int tamanho) {
    	String texto = String.valueOf(valor);
        if (texto.length() > tamanho) {
            return texto.substring(0, tamanho);
        } else {
            return String.format("%-" + tamanho + "s", texto);
        }
    }
    
    public String formatarCampo(double valor, int tamanho) {
    	String texto = String.valueOf(valor);
        if (texto.length() > tamanho) {
            return texto.substring(0, tamanho);
        } else {
            return String.format("%-" + tamanho + "s", texto);
        }
    }
    
    public boolean numero(String texto) {
    	try {
    		Integer.parseInt(texto);
    		return true;
    	}catch(NumberFormatException e) {
    		return false;
    	}	
    }
} 