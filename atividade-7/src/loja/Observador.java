package loja;
public interface Observador {
    void notificar(Produto produto, TipoEvento evento);
}

