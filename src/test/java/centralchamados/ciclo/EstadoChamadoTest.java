package centralchamados.ciclo;

import centralchamados.modelo.Chamado;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EstadoChamadoTest {

    @Test
    public void testIniciarAtendimento1() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoAberto.getInstance());

        assertTrue(chamado.getEstado().iniciarAtendimento(chamado));
        assertSame(EstadoEmAtendimento.getInstance(), chamado.getEstado());
    }

    @Test 
    public void testIniciarAtendimento2() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoResolvido.getInstance());

        assertFalse(chamado.getEstado().iniciarAtendimento(chamado));
        assertSame(EstadoResolvido.getInstance(), chamado.getEstado());
    }

    @Test
    public void testAguardar() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoEmAtendimento.getInstance());

        assertTrue(chamado.getEstado().aguardar(chamado));
        assertEquals(EstadoAguardando.getInstance(), chamado.getEstado());
    }

    @Test 
    public void testIniciarAtendimento3() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoAguardando.getInstance());

        assertTrue(chamado.getEstado().iniciarAtendimento(chamado));
        assertEquals(EstadoEmAtendimento.getInstance(), chamado.getEstado());
    }

    @Test 
    public void testResolver() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoEmAtendimento.getInstance());

        assertTrue(chamado.getEstado().resolver(chamado));
        assertEquals(EstadoResolvido.getInstance(), chamado.getEstado());
    }

    @Test
    public void testReabrir() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoResolvido.getInstance());

        assertTrue(chamado.getEstado().reabrir(chamado));
        assertEquals(EstadoAberto.getInstance(), chamado.getEstado());
    }

    @Test 
    public void testFechar() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoResolvido.getInstance());

        assertTrue(chamado.getEstado().fechar(chamado));
        assertEquals(EstadoFechado.getInstance(), chamado.getEstado());
    }

}
