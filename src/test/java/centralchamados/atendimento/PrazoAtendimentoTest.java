package centralchamados.atendimento;

import centralchamados.modelo.Chamado;
import centralchamados.modelo.Prioridade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class PrazoAtendimentoTest {

    Chamado chamado;
    LocalDateTime abertura;

    @BeforeEach
    void setUp() {
        abertura = LocalDateTime.of(2026, 11, 2, 9, 0);
        chamado = new Chamado();
        chamado.setDataAbertura(abertura);
    }

    @Test
    void deveRetornarPrazoDe72HorasParaPrioridadeBaixa() {
        assertEquals(72, PrazoAtendimento.paraPrioridade(Prioridade.BAIXA).getPrazoHoras());
    }

    @Test
    void deveRetornarPrazoDe24HorasParaPrioridadeMedia() {
        assertEquals(24, PrazoAtendimento.paraPrioridade(Prioridade.MEDIA).getPrazoHoras());
    }

    @Test
    void deveRetornarPrazoDe8HorasParaPrioridadeAlta() {
        assertEquals(8, PrazoAtendimento.paraPrioridade(Prioridade.ALTA).getPrazoHoras());
    }

    @Test
    void deveRetornarPrazoDe4HorasParaPrioridadeCritica() {
        assertEquals(4, PrazoAtendimento.paraPrioridade(Prioridade.CRITICA).getPrazoHoras());
    }

    @Test
    void deveCalcularDataLimiteAPartirDaAbertura() {
        PrazoAtendimento prazo = PrazoAtendimento.paraPrioridade(Prioridade.ALTA);

        assertEquals(LocalDateTime.of(2026, 11, 2, 17, 0), prazo.calcularPrazo(chamado));
    }

    @Test
    void deveTrocarEstrategiaDeCalculo() {
        PrazoAtendimento prazo = new PrazoAtendimento(new SlaBaixa());
        prazo.setCalculoSla(new SlaCritica());

        assertEquals(LocalDateTime.of(2026, 11, 2, 13, 0), prazo.calcularPrazo(chamado));
    }

    @Test
    void naoDeveEstarAtrasadoExatamenteNoPrazo() {
        PrazoAtendimento prazo = PrazoAtendimento.paraPrioridade(Prioridade.CRITICA);

        assertFalse(prazo.estaAtrasado(chamado, LocalDateTime.of(2026, 11, 2, 13, 0)));
    }

    @Test
    void deveEstarAtrasadoUmMinutoAposOPrazo() {
        PrazoAtendimento prazo = PrazoAtendimento.paraPrioridade(Prioridade.CRITICA);

        assertTrue(prazo.estaAtrasado(chamado, LocalDateTime.of(2026, 11, 2, 13, 1)));
    }

}
