package centralchamados.atendimento;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import centralchamados.modelo.Chamado;
import centralchamados.modelo.Prioridade;

public class PainelAtendimentoTest {

    @Test
    public void testFilaVazia(){
        FilaAtendimento filaAtendimento = new FilaAtendimento();
        
        assertEquals(0, PainelAtendimento.totalChamados(filaAtendimento));
    }

    @Test
    void testTotalChamados() {
        Chamado chamado1 = new Chamado();
        chamado1.setPrioridade(Prioridade.ALTA);
        Chamado chamado2 = new Chamado();
        chamado2.setPrioridade(Prioridade.MEDIA);
        Chamado chamado3 = new Chamado();
        chamado3.setPrioridade(Prioridade.ALTA);
        FilaAtendimento filaAtendimento = new FilaAtendimento(chamado1, chamado2, chamado3);
        
        assertEquals(3, PainelAtendimento.totalChamados(filaAtendimento));
    }

    @Test
    void testTotalChamadosPorPrioridade() {
        Chamado chamado1 = new Chamado();
        chamado1.setPrioridade(Prioridade.ALTA);
        Chamado chamado2 = new Chamado();
        chamado2.setPrioridade(Prioridade.MEDIA);
        Chamado chamado3 = new Chamado();
        chamado3.setPrioridade(Prioridade.ALTA);
        FilaAtendimento filaAtendimento = new FilaAtendimento(chamado1, chamado2, chamado3);
        
        assertEquals(2, PainelAtendimento.totalChamadosPorPrioridade(filaAtendimento, Prioridade.ALTA));
    }

}
