package catalogo;

public class ProdutoSimples implements ItemCatalogo {
    private String nome;
    private String descricao;
    private double preco;

    public ProdutoSimples(String nome, String descricao, double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    @Override
    public String getNome() {
        return this.nome;
    }

    @Override
    public String getDescricao() {
        return this.descricao;
    }

    @Override
    public double getPreco() {
        return this.preco;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - R$ %.2f", nome, descricao, preco);
    }
}