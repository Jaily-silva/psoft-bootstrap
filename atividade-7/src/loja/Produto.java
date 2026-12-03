package loja;
import java.util.*;

public class Produto implements Subject {
    private String nome;
    private double preco;
    private double frete;
    private boolean disponivel;
    private boolean emPromocao;
    private String linkLoja;
    private String codigoPromocional;
    private Categoria categoria;

    // Mapeia cada tipo de evento para a lista de interessados nele
    private Map<TipoEvento, List<Observador>> observadores = new HashMap<>();

    public Produto(String nome, double preco, double frete, String linkLoja, Categoria categoria) {
        this.nome = nome;
        this.preco = preco;
        this.frete = frete;
        this.linkLoja = linkLoja;
        this.categoria = categoria;
        this.disponivel = false;
        this.emPromocao = false;

        for (TipoEvento tipo : TipoEvento.values()) {
            observadores.put(tipo, new ArrayList<>());
        }
    }

    @Override
    public void adicionarObservador(Observador observador, TipoEvento evento) {
        observadores.get(evento).add(observador);
    }

    @Override
    public void removerObservador(Observador observador, TipoEvento evento) {
        observadores.get(evento).remove(observador);
    }

    @Override
    public void notificarObservadores(TipoEvento evento) {
        for (Observador obs : observadores.get(evento)) {
            obs.notificar(this, evento);
        }
    }

    // Gatilho 1: Produto fica disponível
    public void setDisponivel(boolean disponivel) {
        boolean ficouDisponivel = !this.disponivel && disponivel;
        this.disponivel = disponivel;
        if (ficouDisponivel) {
            notificarObservadores(TipoEvento.DISPONIBILIDADE);
        }
    }

    // Gatilho 2: Produto entra em promoção
    public void ativarPromocao(double novoPreco, String codigoPromocional) {
        this.preco = novoPreco;
        this.codigoPromocional = codigoPromocional;
        this.emPromocao = true;
        notificarObservadores(TipoEvento.PROMOCAO);
    }

    // Getters
    public String getNome() {
         return nome; 
    }

    public double getPreco() {
         return preco; 
    }
    
    public double getFrete() { 
        return frete; 
    }
    
    public boolean isDisponivel() {
         return disponivel; 
    }
    
    public String getLinkLoja() {
         return linkLoja; 
    }
    
    public String getCodigoPromocional() {
         return codigoPromocional; 
    }
    
    public Categoria getCategoria() {
         return categoria; 
    }
}