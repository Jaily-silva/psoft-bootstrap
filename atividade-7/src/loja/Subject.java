package loja;

public interface Subject {
    void adicionarObservador(Observador observador, TipoEvento evento);
    void removerObservador(Observador observador, TipoEvento evento);
    void notificarObservadores(TipoEvento evento);
}