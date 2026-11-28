package centralchamados.atendimento;

import centralchamados.modelo.Chamado;
import centralchamados.modelo.Prioridade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NivelAtendimentoTest {

    AtendimentoEspecialista especialista;
    AtendimentoN2 n2;
    AtendimentoN1 n1;

    @BeforeEach
    void setUp() {
        especialista = new AtendimentoEspecialista(null);
        n2 = new AtendimentoN2(especialista);
        n1 = new AtendimentoN1(n2);
    }

    Chamado chamadoComPrioridade(Prioridade prioridade) {
        Chamado chamado = new Chamado();
        chamado.setPrioridade(prioridade);
        return chamado;
    }

    @Test
    void deveAtenderPrioridadeBaixaNoN1() {
        assertEquals("Suporte N1", n1.atender(chamadoComPrioridade(Prioridade.BAIXA)));
    }

    @Test
    void deveAtenderPrioridadeMediaNoN1() {
        assertEquals("Suporte N1", n1.atender(chamadoComPrioridade(Prioridade.MEDIA)));
    }

    @Test
    void deveEscalonarPrioridadeAltaParaN2() {
        assertEquals("Suporte N2", n1.atender(chamadoComPrioridade(Prioridade.ALTA)));
    }

    @Test
    void deveEscalonarPrioridadeCriticaParaEspecialista() {
        assertEquals("Especialista", n1.atender(chamadoComPrioridade(Prioridade.CRITICA)));
    }

    @Test
    void deveRetornarSemAtendimentoQuandoCadeiaNaoTemEspecialista() {
        AtendimentoN1 cadeiaSemEspecialista = new AtendimentoN1(new AtendimentoN2(null));

        assertEquals("Sem atendimento disponível", cadeiaSemEspecialista.atender(chamadoComPrioridade(Prioridade.CRITICA)));
    }

    @Test
    void naoDeveDescerNaCadeiaQuandoComecaNoN2() {
        assertEquals("Sem atendimento disponível", n2.atender(chamadoComPrioridade(Prioridade.BAIXA)));
    }

}
