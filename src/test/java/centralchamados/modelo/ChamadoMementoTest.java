package centralchamados.modelo;

import centralchamados.ciclo.EstadoAberto;
import centralchamados.ciclo.EstadoAguardando;
import centralchamados.ciclo.EstadoEmAtendimento;
import centralchamados.ciclo.EstadoResolvido;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChamadoMementoTest {

    @Test
    void deveIniciarHistoricoComEstadoAberto() {
        Chamado chamado = new Chamado();
        assertEquals(1, chamado.getEstados().size());
        assertSame(EstadoAberto.getInstance(), chamado.getEstados().get(0));
    }

    @Test
    void deveArmazenarEstados() {
        Chamado chamado = new Chamado();
        chamado.getEstado().iniciarAtendimento(chamado);
        chamado.getEstado().resolver(chamado);
        assertEquals(3, chamado.getEstados().size());
    }

    @Test
    void deveRetornarEstadoInicial() {
        Chamado chamado = new Chamado();
        chamado.getEstado().iniciarAtendimento(chamado);
        chamado.getEstado().resolver(chamado);
        chamado.restauraEstado(0);
        assertSame(EstadoAberto.getInstance(), chamado.getEstado());
    }

    @Test
    void deveRetornarEstadoAnterior() {
        Chamado chamado = new Chamado();
        chamado.getEstado().iniciarAtendimento(chamado);
        chamado.getEstado().aguardar(chamado);
        chamado.getEstado().iniciarAtendimento(chamado);
        chamado.getEstado().resolver(chamado);
        chamado.restauraEstado(2);
        assertSame(EstadoAguardando.getInstance(), chamado.getEstado());
    }

    @Test
    void devePermitirTransicaoAposRestaurar() {
        Chamado chamado = new Chamado();
        chamado.getEstado().iniciarAtendimento(chamado);
        chamado.getEstado().resolver(chamado);
        chamado.restauraEstado(1);
        assertTrue(chamado.getEstado().resolver(chamado));
        assertSame(EstadoResolvido.getInstance(), chamado.getEstado());
    }

    @Test
    void deveNotificarObservadoresAoRestaurar() {
        Chamado chamado = new Chamado();
        chamado.getEstado().iniciarAtendimento(chamado);
        int[] notificacoes = {0};
        chamado.addObserver((o, arg) -> notificacoes[0]++);
        chamado.restauraEstado(0);
        assertEquals(1, notificacoes[0]);
    }

    @Test
    void deveManterHistoricoIndependenteNoClone() throws CloneNotSupportedException {
        Chamado chamado = new Chamado();
        chamado.getEstado().iniciarAtendimento(chamado);
        Chamado clone = chamado.clone();
        clone.getEstado().resolver(clone);
        assertEquals(2, chamado.getEstados().size());
        assertEquals(3, clone.getEstados().size());
        assertSame(EstadoEmAtendimento.getInstance(), chamado.getEstado());
    }

    @Test
    void deveRetornarExcecaoIndiceInvalido() {
        try {
            Chamado chamado = new Chamado();
            chamado.restauraEstado(1);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Índice inválido", e.getMessage());
        }
    }

}
