package centralchamados.acao;

import centralchamados.modelo.Chamado;
import centralchamados.modelo.Perfil;
import centralchamados.modelo.Prioridade;
import centralchamados.modelo.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GerenciadorAcoesTest {

    @Test
    void testExecutarAtribuicaoDeAtendente() {
        Chamado chamado = new Chamado();
        Usuario atendente = new Usuario("Bruno", "bruno@empresa.com", Perfil.ATENDENTE);
        GerenciadorAcoes gerenciador = new GerenciadorAcoes();

        gerenciador.executar(new AtribuirAtendenteAcao(chamado, atendente));

        assertSame(atendente, chamado.getAtendente());
    }

    @Test
    void testDesfazerAtribuicaoEAlteracaoDePrioridade() {
        Chamado chamado = new Chamado();
        Usuario atendenteAnterior = new Usuario("Ana", "ana@empresa.com", Perfil.ATENDENTE);
        Usuario novoAtendente = new Usuario("Bruno", "bruno@empresa.com", Perfil.ATENDENTE);
        chamado.setAtendente(atendenteAnterior);
        GerenciadorAcoes gerenciador = new GerenciadorAcoes();

        gerenciador.executar(new AtribuirAtendenteAcao(chamado, novoAtendente));
        gerenciador.executar(new AlterarPrioridadeAcao(chamado, Prioridade.ALTA));
        assertSame(novoAtendente, chamado.getAtendente());
        assertSame(Prioridade.ALTA, chamado.getPrioridade());

        gerenciador.desfazerUltima();
        gerenciador.desfazerUltima();

        assertSame(Prioridade.MEDIA, chamado.getPrioridade());
        assertSame(atendenteAnterior, chamado.getAtendente());
    }

    @Test
    void testDesfazerSemAcoesNaoAlteraChamado() {
        Chamado chamado = new Chamado();
        GerenciadorAcoes gerenciador = new GerenciadorAcoes();

        gerenciador.desfazerUltima();

        assertSame(Prioridade.MEDIA, chamado.getPrioridade());
        assertNull(chamado.getAtendente());
    }

}
