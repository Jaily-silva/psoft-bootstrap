package loja;
import java.util.*;

public class AgenteRecomendacao implements Observador {
    private Map<Categoria, List<Produto>> recomendadosPorCategoria = new HashMap<>();

    @Override
    public void notificar(Produto produto, TipoEvento evento) {
        if (evento == TipoEvento.PROMOCAO) {
            atualizarRecomendados(produto);
        }
    }

    public void atualizarRecomendados(Produto produto) {
        recomendadosPorCategoria
            .computeIfAbsent(produto.getCategoria(), k -> new ArrayList<>())
            .add(produto);
        System.out.println("[Recomendação] Lista atualizada na categoria " + 
                           produto.getCategoria().getNome() + " com o produto " + produto.getNome());
    }

    public List<Produto> getRecomendados(Categoria categoria) {
        return recomendadosPorCategoria.getOrDefault(categoria, Collections.emptyList());
    }
}
