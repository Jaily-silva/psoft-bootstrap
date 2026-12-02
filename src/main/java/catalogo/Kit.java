package catalogo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Kit implements ItemCatalogo {
    private String nome;
    private String descricao;
    private List<ItemCatalogo> itens;

    public Kit(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        this.itens = new ArrayList<>();
    }

    public void adicionar(ItemCatalogo item) {
        if (item == null) {
            throw new IllegalArgumentException("Item não pode ser nulo.");
        }
        if (item == this) {
            throw new IllegalArgumentException("Um kit não pode conter a si mesmo.");
        }
        this.itens.add(item);
    }

    public void remover(ItemCatalogo item) {
        this.itens.remove(item);
    }

    public List<ItemCatalogo> getComposicao() {
        return Collections.unmodifiableList(this.itens);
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
        double total = 0.0;
        for (ItemCatalogo item : itens) {
            total += item.getPreco();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Kit: %s (%s) - Total: R$ %.2f\n", nome, descricao, getPreco()));
        for (ItemCatalogo item : itens) {
            sb.append("  -> ").append(item.toString()).append("\n");
        }
        return sb.toString();
    }
}