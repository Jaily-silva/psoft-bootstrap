package loja;
public class AgenteLogistica implements Observador {
    @Override
    public void notificar(Produto produto, TipoEvento evento) {
        if (evento == TipoEvento.DISPONIBILIDADE) {
            calcularMelhorEntrega(produto);
        }
    }

    public double calcularMelhorEntrega(Produto produto) {
        System.out.println("[Logística] Calculando melhores opções de entrega por região para: " + produto.getNome());
        return produto.getFrete();
    }
}