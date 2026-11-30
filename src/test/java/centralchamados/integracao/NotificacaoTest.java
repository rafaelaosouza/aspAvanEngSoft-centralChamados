package centralchamados.integracao;

import centralchamados.modelo.Perfil;
import centralchamados.modelo.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificacaoTest {

    private static class NotificadorEmailFake implements Notificador {
        @Override
        public String notificar(Usuario destinatario, String mensagem) {
            return "E-mail para " + destinatario.getEmail() + ": " + mensagem;
        }
    }

    @Test
    void deveEnviarNotificacaoSimplesPorEmail() {
        Usuario destinatario = new Usuario("Carlos Lima", "carlos@empresa.com", Perfil.ADMINISTRADOR);
        CanalNotificacao canal = new CanalEmail(new NotificadorEmailFake());
        Notificacao notificacao = new NotificacaoSimples(canal);

        String resultado = notificacao.enviar(destinatario, "Chamado aberto");

        assertEquals("E-mail para carlos@empresa.com: [Simples] Chamado aberto", resultado);
    }

    @Test
    void deveEnviarNotificacaoSimplesPorSms() {
        Usuario destinatario = new Usuario("Carlos Lima", "carlos@empresa.com", Perfil.ADMINISTRADOR);
        CanalNotificacao canal = new CanalSms();
        Notificacao notificacao = new NotificacaoSimples(canal);

        String resultado = notificacao.enviar(destinatario, "Chamado aberto");

        assertEquals("SMS para Carlos Lima: [Simples] Chamado aberto", resultado);
    }

    @Test
    void deveEnviarNotificacaoUrgentePorEmail() {
        Usuario destinatario = new Usuario("Mariana Alves", "mariana@empresa.com", Perfil.ADMINISTRADOR);
        CanalNotificacao canal = new CanalEmail(new NotificadorEmailFake());
        Notificacao notificacao = new NotificacaoUrgente(canal);

        String resultado = notificacao.enviar(destinatario, "Servidor fora do ar");

        assertEquals("E-mail para mariana@empresa.com: [URGENTE] Servidor fora do ar", resultado);
    }

    @Test
    void deveEnviarNotificacaoUrgentePorSms() {
        Usuario destinatario = new Usuario("Mariana Alves", "mariana@empresa.com", Perfil.ADMINISTRADOR);
        CanalNotificacao canal = new CanalSms();
        Notificacao notificacao = new NotificacaoUrgente(canal);

        String resultado = notificacao.enviar(destinatario, "Servidor fora do ar");

        assertEquals("SMS para Mariana Alves: [URGENTE] Servidor fora do ar", resultado);
    }

    @Test
    void deveLancarExcecaoQuandoCanalForNulo() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new NotificacaoSimples(null)
        );
        assertEquals("Canal de notificação obrigatório", ex.getMessage());
    }

    @Test
    void deveLancarExcecaoQuandoNotificadorDoCanalEmailForNulo() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new CanalEmail(null)
        );
        assertEquals("Notificador obrigatório", ex.getMessage());
    }

    @Test
    void deveLancarExcecaoQuandoDestinatarioDoCanalSmsForNulo() {
        CanalNotificacao canal = new CanalSms();
        Notificacao notificacao = new NotificacaoSimples(canal);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> notificacao.enviar(null, "Teste")
        );
        assertEquals("Destinatário obrigatório", ex.getMessage());
    }

}