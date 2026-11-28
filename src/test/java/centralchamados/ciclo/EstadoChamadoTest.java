package centralchamados.ciclo;

import centralchamados.modelo.Chamado;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EstadoChamadoTest {

    @Test
    public void testIniciarAtendimentoValido1() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoAberto.getInstance());

        assertTrue(chamado.getEstado().iniciarAtendimento(chamado));
        assertSame(EstadoEmAtendimento.getInstance(), chamado.getEstado());
    }

    @Test 
    public void testIniciarAtendimentoInvalido() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoResolvido.getInstance());

        assertFalse(chamado.getEstado().iniciarAtendimento(chamado));
        assertSame(EstadoResolvido.getInstance(), chamado.getEstado());
    }

    @Test
    public void testAguardarValido() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoEmAtendimento.getInstance());

        assertTrue(chamado.getEstado().aguardar(chamado));
        assertEquals(EstadoAguardando.getInstance(), chamado.getEstado());
    }

    @Test 
    public void testAguardarInvalido() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoResolvido.getInstance());

        assertFalse(chamado.getEstado().aguardar(chamado));
        assertSame(EstadoResolvido.getInstance(), chamado.getEstado());
    }

    @Test 
    public void testIniciarAtendimentoValido2() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoAguardando.getInstance());

        assertTrue(chamado.getEstado().iniciarAtendimento(chamado));
        assertEquals(EstadoEmAtendimento.getInstance(), chamado.getEstado());
    }

    @Test 
    public void testResolverValido() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoEmAtendimento.getInstance());

        assertTrue(chamado.getEstado().resolver(chamado));
        assertEquals(EstadoResolvido.getInstance(), chamado.getEstado());
    }

    @Test
    public void testResolverInvalido() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoAberto.getInstance());

        assertFalse(chamado.getEstado().resolver(chamado));
        assertSame(EstadoAberto.getInstance(), chamado.getEstado());
    }


    @Test
    public void testReabrirValido() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoResolvido.getInstance());

        assertTrue(chamado.getEstado().reabrir(chamado));
        assertEquals(EstadoAberto.getInstance(), chamado.getEstado());
    }

    @Test
    public void testReabrirInvalido() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoFechado.getInstance());

        assertFalse(chamado.getEstado().reabrir(chamado));
        assertSame(EstadoFechado.getInstance(), chamado.getEstado());
    }

    @Test 
    public void testFecharValido() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoResolvido.getInstance());

        assertTrue(chamado.getEstado().fechar(chamado));
        assertEquals(EstadoFechado.getInstance(), chamado.getEstado());
    }

    @Test 
    public void testFecharInvalido() {
        Chamado chamado = new Chamado();
        chamado.setEstado(EstadoAberto.getInstance());

        assertFalse(chamado.getEstado().fechar(chamado));
        assertSame(EstadoAberto.getInstance(), chamado.getEstado());
    }

}
