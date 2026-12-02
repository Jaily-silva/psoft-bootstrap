package test.java;


import catalogo.ItemCatalogo;
import catalogo.ProdutoSimples;
import catalogo.Kit;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CatalogoTest {

    private ItemCatalogo livro;
    private ItemCatalogo computador;
    private ItemCatalogo mouse;
    private ItemCatalogo teclado;

    @BeforeEach
    void setUp() {
        livro = new ProdutoSimples("Clean Code", "Livro de Arquitetura e Código Limpo", 120.00);
        computador = new ProdutoSimples("Notebook Pro", "16GB RAM, SSD 512GB", 4500.00);
        mouse = new ProdutoSimples("Mouse Sem Fio", "Óptico USB", 80.00);
        teclado = new ProdutoSimples("Teclado Mecânico", "Switch Brown", 250.00);
    }

    @Test
    void testConsultarProdutoIndividual() {
        assertEquals("Clean Code", livro.getNome());
        assertEquals("Livro de Arquitetura e Código Limpo", livro.getDescricao());
        assertEquals(120.00, livro.getPreco(), 0.001);
    }

    @Test
    void testCalcularPrecoKitSimples() {
        Kit kitPerifericos = new Kit("Kit Periféricos", "Mouse + Teclado");
        kitPerifericos.adicionar(mouse);
        kitPerifericos.adicionar(teclado);

        assertEquals(330.00, kitPerifericos.getPreco(), 0.001);
        assertEquals(2, kitPerifericos.getComposicao().size());
    }

    @Test
    void testCalcularPrecoKitCompostoEmDiferentesNiveis() {
        Kit kitPerifericos = new Kit("Kit Periféricos", "Mouse + Teclado");
        kitPerifericos.adicionar(mouse);
        kitPerifericos.adicionar(teclado);

        Kit kitEstacaoTrabalho = new Kit("Kit Estação de Trabalho", "Notebook + Kit Periféricos + Livro");
        kitEstacaoTrabalho.adicionar(computador);
        kitEstacaoTrabalho.adicionar(kitPerifericos);
        kitEstacaoTrabalho.adicionar(livro);

        // 4500.00 + (80.00 + 250.00) + 120.00 = 4950.00
        assertEquals(4950.00, kitEstacaoTrabalho.getPreco(), 0.001);
        assertEquals(3, kitEstacaoTrabalho.getComposicao().size());
    }

    @Test
    void testAdicionarERemoverProdutosDoKit() {
        Kit kit = new Kit("Kit Escritório", "Itens básicos");
        kit.adicionar(mouse);
        kit.adicionar(teclado);
        assertEquals(330.00, kit.getPreco(), 0.001);

        kit.remover(mouse);
        assertEquals(250.00, kit.getPreco(), 0.001);
        assertEquals(1, kit.getComposicao().size());
        assertFalse(kit.getComposicao().contains(mouse));
        assertTrue(kit.getComposicao().contains(teclado));
    }

    @Test
    void testExtensibilidadeNovoTipoDeProduto() {
        // Simula a incorporação de um novo tipo de item (ex: Produto Digital) sem alterar o Kit
        ItemCatalogo ebook = new ItemCatalogo() {
            @Override
            public String getNome() { return "E-book Design Patterns"; }
            @Override
            public String getDescricao() { return "PDF Digital"; }
            @Override
            public double getPreco() { return 65.00; }
        };

        Kit kitLeitura = new Kit("Kit Leitura", "Livro físico + E-book");
        kitLeitura.adicionar(livro);
        kitLeitura.adicionar(ebook);

        assertEquals(185.00, kitLeitura.getPreco(), 0.001);
    }

    @Test
    void testExcecoesEntradasInvalidas() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProdutoSimples("Produto Inválido", "Preço negativo", -50.00);
        });

        Kit kit = new Kit("Kit Teste", "Validação");
        assertThrows(IllegalArgumentException.class, () -> kit.adicionar(null));
        assertThrows(IllegalArgumentException.class, () -> kit.adicionar(kit));
    }

    @Test
    void testMontagemKitMultinivelTresNiveis() {
        ItemCatalogo mousepad = new ProdutoSimples("Mousepad XL", "Base emborrachada", 45.00);
        ItemCatalogo suporteNotebook = new ProdutoSimples("Suporte Ergonômico", "Alumínio regulável", 95.00);
        
        Kit kitErgonomia = new Kit("Kit Ergonomia", "Mousepad + Suporte");
        kitErgonomia.adicionar(mousepad);
        kitErgonomia.adicionar(suporteNotebook); // Subtotal: 140.00

        Kit kitPerifericosCompleto = new Kit("Kit Periféricos Completo", "Periféricos + Ergonomia");
        kitPerifericosCompleto.adicionar(mouse);          // 80.00
        kitPerifericosCompleto.adicionar(teclado);        // 250.00
        kitPerifericosCompleto.adicionar(kitErgonomia);   // 140.00 -> Subtotal: 470.00

        Kit kitCorporativo = new Kit("Kit Corporativo", "Setup completo para colaborador");
        kitCorporativo.adicionar(computador);             // 4500.00
        kitCorporativo.adicionar(kitPerifericosCompleto); // 470.00
        kitCorporativo.adicionar(livro);                  // 120.00

        // Total esperado: 4500.00 + 470.00 + 120.00 = 5090.00
        assertEquals(5090.00, kitCorporativo.getPreco(), 0.001);
        assertEquals(3, kitCorporativo.getComposicao().size());
        assertTrue(kitCorporativo.getComposicao().contains(kitPerifericosCompleto));
    }

    @Test
    void testAlteracaoDinamicaEmSubKitRefleteNoKitPrincipal() {
        Kit kitPerifericos = new Kit("Kit Periféricos", "Mouse + Teclado");
        kitPerifericos.adicionar(mouse);   // 80.00
        kitPerifericos.adicionar(teclado); // 250.00 -> Subtotal: 330.00

        Kit kitEstacao = new Kit("Kit Estação", "Computador + Kit Periféricos");
        kitEstacao.adicionar(computador);     // 4500.00
        kitEstacao.adicionar(kitPerifericos); // 330.00 -> Total inicial: 4830.00

        assertEquals(4830.00, kitEstacao.getPreco(), 0.001);

        ItemCatalogo webcam = new ProdutoSimples("Webcam Full HD", "1080p USB", 220.00);
        kitPerifericos.adicionar(webcam);

        assertEquals(5050.00, kitEstacao.getPreco(), 0.001);


        kitEstacao.remover(kitPerifericos);
        assertEquals(4500.00, kitEstacao.getPreco(), 0.001);
    }
}