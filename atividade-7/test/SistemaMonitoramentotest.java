package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import loja.AgenteLogistica;
import loja.AgenteRecomendacao;
import loja.Categoria;
import loja.Produto;
import loja.SiteVendaProdutos;
import loja.TipoEvento;
import loja.Usuario;


public class SistemaMonitoramentotest {

    private AgenteLogistica logistica;
    private AgenteRecomendacao recomendacao;
    private SiteVendaProdutos site;
    private Categoria eletronicos;
    private Produto notebook;
    private Usuario usuario;

    @BeforeEach
    public void setUp() {
        logistica = new AgenteLogistica();
        recomendacao = new AgenteRecomendacao();
        site = new SiteVendaProdutos(logistica, recomendacao);
        eletronicos = new Categoria("CAT01", "Eletrônicos");
        notebook = new Produto("Notebook", 4500.00, 30.00, "https://loja.com/notebook", eletronicos);
        site.cadastrarProduto(notebook);

        usuario = new Usuario("U01", "Jally", "Campina Grande");
    }

    @Test
    public void testNotificacaoDisponibilidadeUsuario() {
        usuario.criarAlerta(notebook);
        notebook.setDisponivel(true);

        assertEquals(1, usuario.getNotificacoes().size());
        String msg = usuario.getNotificacoes().get(0);
        assertTrue(msg.contains("disponível"));
        assertTrue(msg.contains("https://loja.com/notebook"));
    }

    @Test
    public void testNotificacaoPromocaoComCupom() {
        usuario.criarAlerta(notebook);
        notebook.ativarPromocao(3999.90, "PROMO500");

        assertEquals(1, usuario.getNotificacoes().size());
        String msg = usuario.getNotificacoes().get(0);
        assertTrue(msg.contains("promoção"));
        assertTrue(msg.contains("PROMO500"));
        assertTrue(msg.contains("https://loja.com/notebook"));
    }

    @Test
    public void testAgenteRecomendacaoAtualizaApenasNaPromocao() {
        notebook.setDisponivel(true);
        assertTrue(recomendacao.getRecomendados(eletronicos).isEmpty());

        notebook.ativarPromocao(3999.90, "PROMO500");
        assertEquals(1, recomendacao.getRecomendados(eletronicos).size());
        assertEquals(notebook, recomendacao.getRecomendados(eletronicos).get(0));
    }

    @Test
    public void testUsuarioSemAlertaNaoRecebeNotificacao() {
        notebook.setDisponivel(true);
        notebook.ativarPromocao(3500.00, "CUPOM10");

        assertTrue(usuario.getNotificacoes().isEmpty());
    }


    @Test
public void testConsultarProdutosForaDeEstoque() {
    Produto monitorIndisponivel = new Produto("Monitor 4K", 1800.00, 40.00, "https://loja.com/monitor", eletronicos);
    site.cadastrarProduto(monitorIndisponivel);

    notebook.setDisponivel(true); // Apenas o notebook está disponível

    var disponiveis = site.pesquisarDisponiveisPorCategoria(eletronicos);
    assertEquals(1, disponiveis.size());
    assertEquals("Notebook", disponiveis.get(0).getNome());
    assertFalse(disponiveis.contains(monitorIndisponivel));

    var buscaGeral = site.pesquisarPorNomeOrdenadoPorPreco("Monitor");
    assertEquals(1, buscaGeral.size());
    assertFalse(buscaGeral.get(0).isDisponivel());
}

@Test
public void testAvisosSimultaneosParaMultiplosInteressados() {
    Usuario usuario2 = new Usuario("U02", "Maria", "João Pessoa");
    Usuario usuario3 = new Usuario("U03", "Carlos", "Recife");

    usuario.criarAlerta(notebook);
    usuario2.criarAlerta(notebook);
    usuario3.criarAlerta(notebook);

    notebook.setDisponivel(true);

    assertEquals(1, usuario.getNotificacoes().size());
    assertEquals(1, usuario2.getNotificacoes().size());
    assertEquals(1, usuario3.getNotificacoes().size());
    assertTrue(usuario2.getNotificacoes().get(0).contains("https://loja.com/notebook"));

    notebook.ativarPromocao(3799.90, "BLACK700");

    assertEquals(2, usuario.getNotificacoes().size());
    assertEquals(2, usuario2.getNotificacoes().size());
    assertEquals(2, usuario3.getNotificacoes().size());
    assertTrue(usuario3.getNotificacoes().get(1).contains("BLACK700"));
    assertEquals(1, recomendacao.getRecomendados(eletronicos).size());
}

    @Test
    public void testNaoNotificarDuasVezesSeJaEstavaDisponivel() {
        usuario.criarAlerta(notebook);
        notebook.setDisponivel(true);  // Primeira vez: dispara notificação
        notebook.setDisponivel(true);  // Já estava disponível: não deve disparar de novo
        assertEquals(1, usuario.getNotificacoes().size());
}
}