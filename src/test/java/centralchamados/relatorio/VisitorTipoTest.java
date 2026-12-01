package centralchamados.relatorio;

import centralchamados.modelo.TipoChamado;
import centralchamados.modelo.TipoIncidente;
import centralchamados.modelo.TipoProblema;
import centralchamados.modelo.TipoRequisicao;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VisitorTipoTest {

    @Test
    void deveGerarRelatorioTextoParaIncidente() {
        TipoChamado tipo = new TipoIncidente();
        VisitorTipo visitor = new RelatorioTextoVisitor();

        String esperado = "Tipo: " + tipo.getDescricao() + " | Prioridade padrão: " + tipo.getPrioridade();
        assertEquals(esperado, tipo.aceitar(visitor));
    }

    @Test
    void deveGerarRelatorioTextoParaProblema() {
        TipoChamado tipo = new TipoProblema();
        VisitorTipo visitor = new RelatorioTextoVisitor();

        String esperado = "Tipo: " + tipo.getDescricao() + " | Prioridade padrão: " + tipo.getPrioridade();
        assertEquals(esperado, tipo.aceitar(visitor));
    }

    @Test
    void deveGerarRelatorioTextoParaRequisicao() {
        TipoChamado tipo = new TipoRequisicao();
        VisitorTipo visitor = new RelatorioTextoVisitor();

        assertEquals("Tipo: Requisição | Prioridade padrão: BAIXA", tipo.aceitar(visitor));
    }

    @Test
    void deveGerarRelatorioJsonParaIncidente() {
        TipoChamado tipo = new TipoIncidente();
        VisitorTipo visitor = new RelatorioJsonVisitor();

        String esperado = "{\"tipo\":\"" + tipo.getDescricao()
                + "\",\"prioridadePadrao\":\"" + tipo.getPrioridade() + "\"}";
        assertEquals(esperado, tipo.aceitar(visitor));
    }

    @Test
    void deveGerarRelatorioJsonParaProblema() {
        TipoChamado tipo = new TipoProblema();
        VisitorTipo visitor = new RelatorioJsonVisitor();

        String esperado = "{\"tipo\":\"" + tipo.getDescricao()
                + "\",\"prioridadePadrao\":\"" + tipo.getPrioridade() + "\"}";
        assertEquals(esperado, tipo.aceitar(visitor));
    }

    @Test
    void deveGerarRelatorioJsonParaRequisicao() {
        TipoChamado tipo = new TipoRequisicao();
        VisitorTipo visitor = new RelatorioJsonVisitor();

        assertEquals("{\"tipo\":\"Requisição\",\"prioridadePadrao\":\"BAIXA\"}", tipo.aceitar(visitor));
    }

}