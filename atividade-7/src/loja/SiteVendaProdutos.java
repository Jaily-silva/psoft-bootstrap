package loja;
import java.util.*;
import java.util.stream.Collectors;

public class SiteVendaProdutos {
    private List<Produto> produtos = new ArrayList<>();
    private AgenteLogistica agenteLogistica;
    private AgenteRecomendacao agenteRecomendacao;

    public SiteVendaProdutos(AgenteLogistica agenteLogistica, AgenteRecomendacao agenteRecomendacao) {
        this.agenteLogistica = agenteLogistica;
        this.agenteRecomendacao = agenteRecomendacao;
    }

    public void cadastrarProduto(Produto produto) {
        // Inscreve os agentes do sistema nos eventos correspondentes
        produto.adicionarObservador(agenteLogistica, TipoEvento.DISPONIBILIDADE);
        produto.adicionarObservador(agenteRecomendacao, TipoEvento.PROMOCAO);
        produtos.add(produto);
    }

    public List<Produto> pesquisarPorNomeOrdenadoPorPreco(String termo) {
        return produtos.stream()
                .filter(p -> p.getNome().toLowerCase().contains(termo.toLowerCase()))
                .sorted(Comparator.comparingDouble(Produto::getPreco))
                .collect(Collectors.toList());
    }

    public List<Produto> pesquisarDisponiveisPorCategoria(Categoria categoria) {
        return produtos.stream()
                .filter(p -> p.getCategoria().equals(categoria) && p.isDisponivel())
                .sorted(Comparator.comparingDouble(p -> p.getPreco() + p.getFrete()))
                .collect(Collectors.toList());
    }
}