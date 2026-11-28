package centralchamados.modelo;

import centralchamados.ciclo.EstadoAberto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChamadoTest {

    @Test
    void deveCriarChamadoComValoresPadrao() {
        Chamado chamado = new Chamado();

        assertEquals(0, chamado.getId());
        assertEquals("", chamado.getTitulo());
        assertEquals(Prioridade.MEDIA, chamado.getPrioridade());
        assertNotNull(chamado.getDataAbertura());
        assertSame(EstadoAberto.getInstance(), chamado.getEstado());
    }

    @Test
    void deveGuardarSolicitanteEAtendente() {
        Usuario solicitante = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
        Usuario atendente = new Usuario("Bruno", "bruno@empresa.com", Perfil.ATENDENTE);
        Chamado chamado = new Chamado();
        chamado.setSolicitante(solicitante);
        chamado.setAtendente(atendente);

        assertSame(solicitante, chamado.getSolicitante());
        assertSame(atendente, chamado.getAtendente());
        assertEquals(Perfil.ATENDENTE, chamado.getAtendente().getPerfil());
    }

}
