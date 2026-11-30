package centralchamados.atendimento;

import centralchamados.integracao.Notificador;
import centralchamados.integracao.NotificadorEmailAdapter;
import centralchamados.integracao.ServicoEmailExterno;
import centralchamados.modelo.Perfil;
import centralchamados.modelo.Usuario;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CentralAtendimentoTest {

    private static class NotificadorFake implements Notificador {
        private final List<String> registros = new ArrayList<>();

        @Override
        public String notificar(Usuario destinatario, String mensagem) {
            String envio = destinatario.getEmail() + " -> " + mensagem;
            registros.add(envio);
            return envio;
        }

        public List<String> getRegistros() {
            return registros;
        }
    }

    private NotificadorFake notificadorFake;

    @BeforeEach
    void setUp() {
        notificadorFake = new NotificadorFake();
        CentralAtendimento.getInstance().setNotificador(notificadorFake);
    }

    @AfterEach
    void tearDown() {
        CentralAtendimento.getInstance().setNotificador(
                new NotificadorEmailAdapter(new ServicoEmailExterno())
        );
    }

    @Test
    void deveRetornarAMesmaInstanciaSingleton() {
        CentralAtendimento instancia1 = CentralAtendimento.getInstance();
        CentralAtendimento instancia2 = CentralAtendimento.getInstance();

        assertSame(instancia1, instancia2);
    }

    @Test
    void deveRepassarReclamacaoParaSetorDeSuporte() {
        Usuario solicitante = new Usuario("Darlan Silva", "darlan@empresa.com", Perfil.ADMINISTRADOR);

        String retorno = CentralAtendimento.getInstance()
                .receberReclamacao(solicitante, "Sistema apresentando lentidão");

        assertEquals(1, notificadorFake.getRegistros().size());
        assertTrue(retorno.contains("suporte@empresa.com"));
        assertTrue(retorno.contains("[Reclamação - Setor de Suporte]"));
        assertTrue(retorno.contains("Darlan Silva"));
        assertTrue(retorno.contains("Sistema apresentando lentidão"));
    }

    @Test
    void deveRepassarSugestaoParaSetorDeMelhorias() {
        Usuario solicitante = new Usuario("Mariana Costa", "mariana@empresa.com", Perfil.ADMINISTRADOR);

        String retorno = CentralAtendimento.getInstance()
                .receberSugestao(solicitante, "Adicionar filtro por data nos chamados");

        assertEquals(1, notificadorFake.getRegistros().size());
        assertTrue(retorno.contains("melhorias@empresa.com"));
        assertTrue(retorno.contains("[Sugestão - Setor de Melhorias]"));
        assertTrue(retorno.contains("Mariana Costa"));
        assertTrue(retorno.contains("Adicionar filtro por data nos chamados"));
    }

    @Test
    void deveRepassarElogioParaSetorDeOuvidoria() {
        Usuario solicitante = new Usuario("Carlos Lima", "carlos@empresa.com", Perfil.ADMINISTRADOR);

        String retorno = CentralAtendimento.getInstance()
                .receberElogio(solicitante, "Atendimento rápido da equipe técnica");

        assertEquals(1, notificadorFake.getRegistros().size());
        assertTrue(retorno.contains("ouvidoria@empresa.com"));
        assertTrue(retorno.contains("[Elogio - Setor de Ouvidoria]"));
        assertTrue(retorno.contains("Carlos Lima"));
        assertTrue(retorno.contains("Atendimento rápido da equipe técnica"));
    }

    @Test
    void deveLancarExcecaoQuandoParametrosForemInvalidos() {
        Usuario solicitante = new Usuario("Ana Souza", "ana@empresa.com", Perfil.ADMINISTRADOR);
        CentralAtendimento central = CentralAtendimento.getInstance();

        assertThrows(IllegalArgumentException.class, () -> central.setNotificador(null));
        assertThrows(IllegalArgumentException.class, () -> central.receberReclamacao(null, "Teste"));
        assertThrows(IllegalArgumentException.class, () -> central.receberSugestao(solicitante, null));
        assertThrows(IllegalArgumentException.class, () -> central.receberElogio(solicitante, "   "));
    }

}