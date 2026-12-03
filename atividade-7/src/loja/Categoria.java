package loja;
public class Categoria {
    private String codigo;
    private String nome;

    public Categoria(String codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }

    public String getCodigo() { 
        return codigo; 
    }
    
    public String getNome() {
         return nome; 
    }
}
