package centralchamados.modelo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CategoriaTest {

    @Test
    void deveRetornarEstruturaCompletaDaArvore() {
        GrupoCategoria raiz = new GrupoCategoria("Categorias");

        GrupoCategoria infraestrutura = new GrupoCategoria("Infraestrutura");
        infraestrutura.adicionar(new ItemCategoria("Rede"));
        infraestrutura.adicionar(new ItemCategoria("Impressora"));

        GrupoCategoria sistemas = new GrupoCategoria("Sistemas");
        sistemas.adicionar(new ItemCategoria("ERP"));

        raiz.adicionar(infraestrutura);
        raiz.adicionar(sistemas);

        String esperado = String.join("\n",
                "Categorias",
                "  - Infraestrutura",
                "    - Rede",
                "    - Impressora",
                "  - Sistemas",
                "    - ERP"
        );

        assertEquals(esperado, raiz.getEstrutura());
        assertEquals(2, raiz.getCategorias().size());
    }

    @Test
    void deveRetornarApenasNomeParaGrupoVazio() {
        GrupoCategoria grupoVazio = new GrupoCategoria("Telefonia");

        assertEquals("Telefonia", grupoVazio.getNome());
        assertEquals("Telefonia", grupoVazio.getEstrutura());
        assertTrue(grupoVazio.getCategorias().isEmpty());
    }

    @Test
    void deveRetornarApenasNomeParaFolhaSozinha() {
        Categoria folha = new ItemCategoria("Impressora");

        assertEquals("Impressora", folha.getNome());
        assertEquals("Impressora", folha.getEstrutura());
    }

    @Test
    void deveRemoverCategoriaDoGrupo() {
        GrupoCategoria grupo = new GrupoCategoria("Infraestrutura");
        Categoria rede = new ItemCategoria("Rede");
        Categoria impressora = new ItemCategoria("Impressora");

        grupo.adicionar(rede);
        grupo.adicionar(impressora);
        grupo.remover(rede);

        assertEquals(1, grupo.getCategorias().size());
        assertEquals("Infraestrutura\n  - Impressora", grupo.getEstrutura());
    }

    @Test
    void deveLancarExcecaoParaParametrosInvalidos() {
        GrupoCategoria grupo = new GrupoCategoria("Sistemas");

        assertThrows(IllegalArgumentException.class, () -> new ItemCategoria(null));
        assertThrows(IllegalArgumentException.class, () -> new GrupoCategoria("   "));
        assertThrows(IllegalArgumentException.class, () -> grupo.adicionar(null));
    }

}