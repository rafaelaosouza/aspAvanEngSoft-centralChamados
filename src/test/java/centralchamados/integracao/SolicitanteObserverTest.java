package centralchamados.integracao;

import centralchamados.ciclo.EstadoAberto;
import centralchamados.ciclo.EstadoEmAtendimento;
import centralchamados.modelo.Chamado;
import centralchamados.modelo.ChamadoBuilder;
import centralchamados.modelo.Perfil;
import centralchamados.modelo.Usuario;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SolicitanteObserverTest {

    private static class NotificadorFake implements Notificador {
        private final List<String> notificacoes = new ArrayList<>();

        @Override
        public String notificar(Usuario destinatario, String mensagem) {
            String registro = destinatario.getEmail() + " -> " + mensagem;
            notificacoes.add(registro);
            return registro;
        }

        public List<String> getNotificacoes() {
            return notificacoes;
        }
    }

    @Test
    void deveNotificarObservadorNaMudancaDeEstado() {
        NotificadorFake notificadorFake = new NotificadorFake();
        SolicitanteObserver observer = new SolicitanteObserver(notificadorFake);

        Usuario solicitante = new Usuario("Maria Silva", "maria@empresa.com", Perfil.ADMINISTRADOR);
        Chamado chamado = new ChamadoBuilder()
                .setTitulo("Erro no sistema ERP")
                .setSolicitante(solicitante)
                .build();

        chamado.addObserver(observer);

        boolean alterado = chamado.getEstado().iniciarAtendimento(chamado);

        assertTrue(alterado);
        assertEquals(EstadoEmAtendimento.getInstance(), chamado.getEstado());
        assertEquals(1, notificadorFake.getNotificacoes().size());
        assertTrue(notificadorFake.getNotificacoes().get(0).contains("maria@empresa.com"));
        assertTrue(notificadorFake.getNotificacoes().get(0).contains("Erro no sistema ERP"));
        assertTrue(notificadorFake.getNotificacoes().get(0).contains("EstadoEmAtendimento"));
    }

    @Test
    void deveNotificarVariosObservadoresNaMudancaDeEstado() {
        NotificadorFake notificador1 = new NotificadorFake();
        NotificadorFake notificador2 = new NotificadorFake();

        SolicitanteObserver observer1 = new SolicitanteObserver(notificador1);
        SolicitanteObserver observer2 = new SolicitanteObserver(notificador2);

        Usuario solicitante = new Usuario("João Souza", "joao@empresa.com", Perfil.ADMINISTRADOR);
        Chamado chamado = new ChamadoBuilder()
                .setTitulo("Impressora sem rede")
                .setSolicitante(solicitante)
                .build();

        chamado.addObserver(observer1);
        chamado.addObserver(observer2);

        chamado.setEstado(EstadoEmAtendimento.getInstance());

        assertEquals(1, notificador1.getNotificacoes().size());
        assertEquals(1, notificador2.getNotificacoes().size());
    }

    @Test
    void naoDeveNotificarQuandoTransicaoDeEstadoForInvalida() {
        NotificadorFake notificadorFake = new NotificadorFake();
        SolicitanteObserver observer = new SolicitanteObserver(notificadorFake);

        Usuario solicitante = new Usuario("Ana Costa", "ana@empresa.com", Perfil.ADMINISTRADOR);
        Chamado chamado = new ChamadoBuilder()
                .setTitulo("Troca de teclado")
                .setSolicitante(solicitante)
                .build();

        chamado.addObserver(observer);

        boolean alterado = chamado.getEstado().fechar(chamado);

        assertFalse(alterado);
        assertEquals(EstadoAberto.getInstance(), chamado.getEstado());
        assertTrue(notificadorFake.getNotificacoes().isEmpty());
    }

    @Test
    void naoDeveLancarExcecaoQuandoChamadoNaoTiverSolicitante() {
        NotificadorFake notificadorFake = new NotificadorFake();
        SolicitanteObserver observer = new SolicitanteObserver(notificadorFake);

        Chamado chamado = new Chamado();
        chamado.setTitulo("Chamado sem solicitante");
        chamado.addObserver(observer);

        assertDoesNotThrow(() -> chamado.setEstado(EstadoEmAtendimento.getInstance()));
        assertTrue(notificadorFake.getNotificacoes().isEmpty());
    }
}