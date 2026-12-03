package loja;
import java.util.ArrayList;
import java.util.List;

public class Usuario implements Observador {
    private String id;
    private String nome;
    private String endereco;
    private List<String> notificacoes = new ArrayList<>();

    public Usuario(String id, String nome, String endereco) {
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
    }

    // Método exigido pelo enunciado: usuário cria alerta para um produto
    public void criarAlerta(Produto produto) {
        produto.adicionarObservador(this, TipoEvento.DISPONIBILIDADE);
        produto.adicionarObservador(this, TipoEvento.PROMOCAO);
    }

    @Override
    public void notificar(Produto produto, TipoEvento evento) {
        if (evento == TipoEvento.DISPONIBILIDADE) {
            String msg = "Olá " + nome + ", o produto " + produto.getNome() + 
                         " está disponível! Acesse: " + produto.getLinkLoja();
            notificacoes.add(msg);
            System.out.println(msg);
        } else if (evento == TipoEvento.PROMOCAO) {
            String msg = "Olá " + nome + ", " + produto.getNome() + 
                         " entrou em promoção! Link: " + produto.getLinkLoja() + 
                         " | Cupom: " + produto.getCodigoPromocional();
            notificacoes.add(msg);
            System.out.println(msg);
        }
    }

    public List<String> getNotificacoes() { return notificacoes; }
}