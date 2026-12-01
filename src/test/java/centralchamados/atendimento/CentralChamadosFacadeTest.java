package centralchamados.atendimento;

import centralchamados.ciclo.EstadoEmAtendimento;
import centralchamados.integracao.CanalNotificacao;
import centralchamados.integracao.CanalSms;
import centralchamados.integracao.NotificacaoSimples;
import centralchamados.integracao.NotificacaoUrgente;
import centralchamados.integracao.NotificadorEmailAdapter;
import centralchamados.integracao.ServicoEmailExterno;
import centralchamados.modelo.Chamado;
import centralchamados.modelo.Perfil;
import centralchamados.modelo.Prioridade;
import centralchamados.modelo.TipoIncidente;
import centralchamados.modelo.Usuario;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class CentralChamadosFacadeTest {

    private String formatarEsperadoUrgente(Usuario destinatario, String mensagemBase) {
        AtomicReference<String> capturado = new AtomicReference<>();
        CanalNotificacao canalCaptura = (user, msg) -> {
            capturado.set(msg);
            return msg;
        };
        new NotificacaoUrgente(canalCaptura).enviar(destinatario, mensagemBase);
        return capturado.get();
    }

    private String formatarEsperadoSimples(Usuario destinatario, String mensagemBase) {
        AtomicReference<String> capturado = new AtomicReference<>();
        CanalNotificacao canalCaptura = (user, msg) -> {
            capturado.set(msg);
            return msg;
        };
        new NotificacaoSimples(canalCaptura).enviar(destinatario, mensagemBase);
        return capturado.get();
    }

    @Test
    void deveAbrirChamadoCriticoDePontaAPontaENotificarMudancaDeEstado() {
        ServicoEmailExterno servicoEmail = new ServicoEmailExterno();
        NotificadorEmailAdapter adapter = new NotificadorEmailAdapter(servicoEmail);
        CentralChamadosFacade facade = new CentralChamadosFacade(adapter);

        Usuario solicitante = new Usuario("Marco Antonio", "marco@empresa.com", Perfil.ADMINISTRADOR);

        Chamado chamado = facade.abrirChamado(
                "Queda no servidor principal",
                "Incidente",
                Prioridade.CRITICA,
                solicitante
        );

        assertNotNull(chamado);
        assertEquals("Queda no servidor principal", chamado.getTitulo());
        assertInstanceOf(TipoIncidente.class, chamado.getTipo());
        assertEquals(Prioridade.CRITICA, chamado.getPrioridade());
        assertEquals(solicitante, chamado.getSolicitante());
        assertEquals(4, facade.getUltimoPrazoSlaHoras());
        assertEquals(chamado.getDataAbertura().plusHours(4), facade.getUltimoPrazoLimite());
        assertEquals("Especialista", facade.getUltimoNivelAtendimento());

        String baseEsperada = "Chamado 'Queda no servidor principal' aberto | SLA: 4h | Atendimento: Especialista";
        String mensagemUrgenteEsperada = formatarEsperadoUrgente(solicitante, baseEsperada);

        assertEquals(1, servicoEmail.getEnviados().size());
        assertTrue(servicoEmail.getEnviados().get(0).contains(mensagemUrgenteEsperada));

        boolean iniciou = chamado.getEstado().iniciarAtendimento(chamado);
        assertTrue(iniciou);
        assertEquals(EstadoEmAtendimento.getInstance(), chamado.getEstado());
        assertEquals(2, servicoEmail.getEnviados().size());
        assertTrue(servicoEmail.getEnviados().get(1).contains("EstadoEmAtendimento"));
    }

    @Test
    void deveAbrirChamadoAltaComNotificacaoUrgente() {
        ServicoEmailExterno servicoEmail = new ServicoEmailExterno();
        CentralChamadosFacade facade = new CentralChamadosFacade(new NotificadorEmailAdapter(servicoEmail));
        Usuario solicitante = new Usuario("Mariana Costa", "mariana@empresa.com", Perfil.ADMINISTRADOR);

        Chamado chamado = facade.abrirChamado(
                "Lentidão no banco de dados",
                "Problema",
                Prioridade.ALTA,
                solicitante
        );

        String baseEsperada = "Chamado 'Lentidão no banco de dados' aberto | SLA: 8h | Atendimento: Suporte N2";
        String mensagemUrgenteEsperada = formatarEsperadoUrgente(solicitante, baseEsperada);

        assertEquals(8, facade.getUltimoPrazoSlaHoras());
        assertEquals("Suporte N2", facade.getUltimoNivelAtendimento());
        assertEquals(1, servicoEmail.getEnviados().size());
        assertTrue(servicoEmail.getEnviados().get(0).contains(mensagemUrgenteEsperada));
        assertEquals(Prioridade.ALTA, chamado.getPrioridade());
    }

    @Test
    void deveAbrirChamadoBaixaComNotificacaoSimples() {
        ServicoEmailExterno servicoEmail = new ServicoEmailExterno();
        CentralChamadosFacade facade = new CentralChamadosFacade(new NotificadorEmailAdapter(servicoEmail));
        Usuario solicitante = new Usuario("Carlos Lima", "carlos@empresa.com", Perfil.ADMINISTRADOR);

        Chamado chamado = facade.abrirChamado(
                "Instalação de leitor PDF",
                "Requisicao",
                Prioridade.BAIXA,
                solicitante
        );

        String baseEsperada = "Chamado 'Instalação de leitor PDF' aberto | SLA: 72h | Atendimento: Suporte N1";
        String mensagemSimplesEsperada = formatarEsperadoSimples(solicitante, baseEsperada);

        assertEquals(72, facade.getUltimoPrazoSlaHoras());
        assertEquals("Suporte N1", facade.getUltimoNivelAtendimento());
        assertEquals(1, servicoEmail.getEnviados().size());
        assertTrue(servicoEmail.getEnviados().get(0).contains(mensagemSimplesEsperada));
        assertEquals(Prioridade.BAIXA, chamado.getPrioridade());
    }

    @Test
    void deveUsarPrioridadePadraoDoTipoQuandoPrioridadeForNulaEConstrutorPadrao() {
        CentralChamadosFacade facade = new CentralChamadosFacade();
        Usuario solicitante = new Usuario("Ana Souza", "ana@empresa.com", Perfil.ADMINISTRADOR);

        Chamado chamado = facade.abrirChamado(
                "Solicitação de acesso",
                "Requisicao",
                null,
                solicitante
        );

        assertNotNull(chamado.getPrioridade());
        assertTrue(facade.getUltimoPrazoSlaHoras() > 0);
    }

    @Test
    void deveLancarExcecaoQuandoDependenciasDoConstrutorForemNulas() {
        NotificadorEmailAdapter adapter = new NotificadorEmailAdapter(new ServicoEmailExterno());

        assertThrows(IllegalArgumentException.class, () -> new CentralChamadosFacade(null));
        assertThrows(IllegalArgumentException.class, () -> new CentralChamadosFacade(null, new CanalSms()));
        assertThrows(IllegalArgumentException.class, () -> new CentralChamadosFacade(adapter, null));
    }

    @Test
    void devePropagarExcecaoQuandoTipoDeChamadoForInvalido() {
        CentralChamadosFacade facade = new CentralChamadosFacade();
        Usuario solicitante = new Usuario("João Pedro", "joao@empresa.com", Perfil.ADMINISTRADOR);

        assertThrows(
                IllegalArgumentException.class,
                () -> facade.abrirChamado("Erro genérico", "TipoInexistente", Prioridade.MEDIA, solicitante)
        );
    }

    @Test
    void deveExporEstruturaDaArvoreDeCategorias() {
        CentralChamadosFacade facade = new CentralChamadosFacade();
        String estrutura = facade.getEstruturaCategorias();

        assertTrue(estrutura.contains("Infraestrutura"));
        assertTrue(estrutura.contains("Rede"));
        assertTrue(estrutura.contains("Impressora"));
        assertTrue(estrutura.contains("Sistemas"));
        assertTrue(estrutura.contains("ERP"));
    }

    @Test
    void deveAbrirChamadoComCategoriaValidaDaArvore() {
        CentralChamadosFacade facade = new CentralChamadosFacade();
        Usuario solicitante = new Usuario("Darlan Silva", "darlan@empresa.com", Perfil.ADMINISTRADOR);

        Chamado chamado = facade.abrirChamado(
                "Sem acesso ao Wi-Fi",
                "Incidente",
                Prioridade.MEDIA,
                "Rede",
                solicitante
        );

        assertEquals("Rede", chamado.getCategoria());
    }

    @Test
    void deveLancarExcecaoQuandoCategoriaNaoExistirNaArvoreOuForEmBranco() {
        CentralChamadosFacade facade = new CentralChamadosFacade();
        Usuario solicitante = new Usuario("Darlan Silva", "darlan@empresa.com", Perfil.ADMINISTRADOR);

        IllegalArgumentException exInexistente = assertThrows(
                IllegalArgumentException.class,
                () -> facade.abrirChamado("Erro financeiro", "Problema", Prioridade.ALTA, "Financeiro", solicitante)
        );
        assertEquals("Categoria inválida: Financeiro", exInexistente.getMessage());

        IllegalArgumentException exEmBranco = assertThrows(
                IllegalArgumentException.class,
                () -> facade.abrirChamado("Erro financeiro", "Problema", Prioridade.ALTA, "   ", solicitante)
        );
        assertEquals("Categoria inválida:    ", exEmBranco.getMessage());
    }
}