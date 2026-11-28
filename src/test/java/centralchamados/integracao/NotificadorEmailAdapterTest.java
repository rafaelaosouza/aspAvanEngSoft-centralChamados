package centralchamados.integracao;

import centralchamados.acesso.Configuracao;
import centralchamados.modelo.Perfil;
import centralchamados.modelo.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificadorEmailAdapterTest {

    ServicoEmailExterno servicoEmail;
    Notificador notificador;

    @BeforeEach
    void setUp() {
        Configuracao.getInstance().setNomeEmpresa("Central de Chamados");
        Configuracao.getInstance().setEmailRemetente("suporte@centralchamados.com");
        servicoEmail = new ServicoEmailExterno();
        notificador = new NotificadorEmailAdapter(servicoEmail);
    }

    @Test
    void deveEnviarEmailAoNotificarUsuario() {
        Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);

        assertEquals("E-mail enviado para Ana", notificador.notificar(ana, "Seu chamado foi resolvido"));
    }

    @Test
    void deveConverterNotificacaoNoFormatoDoServicoExterno() {
        Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
        notificador.notificar(ana, "Seu chamado foi resolvido");

        assertEquals("De: suporte@centralchamados.com | Para: ana@empresa.com | Assunto: Central de Chamados - Atualização do chamado | Seu chamado foi resolvido",
                servicoEmail.getEnviados().get(0));
    }

    @Test
    void deveUsarRemetenteDaConfiguracao() {
        Configuracao.getInstance().setEmailRemetente("chamados@empresa1.com");
        Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
        notificador.notificar(ana, "Chamado aberto");

        assertTrue(servicoEmail.getEnviados().get(0).startsWith("De: chamados@empresa1.com"));
    }

    @Test
    void deveRetornarFalhaParaUsuarioSemEmail() {
        Usuario bruno = new Usuario("Bruno", null, Perfil.SOLICITANTE);

        assertEquals("Falha ao enviar e-mail para Bruno", notificador.notificar(bruno, "Chamado aberto"));
        assertTrue(servicoEmail.getEnviados().isEmpty());
    }

    @Test
    void deveRetornarFalhaParaEmailInvalido() {
        Usuario carla = new Usuario("Carla", "carla.empresa.com", Perfil.SOLICITANTE);

        assertEquals("Falha ao enviar e-mail para Carla", notificador.notificar(carla, "Chamado aberto"));
    }

}
