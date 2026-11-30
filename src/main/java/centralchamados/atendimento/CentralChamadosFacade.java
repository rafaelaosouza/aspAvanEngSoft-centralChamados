package centralchamados.atendimento;

import centralchamados.integracao.CanalEmail;
import centralchamados.integracao.CanalNotificacao;
import centralchamados.integracao.Notificacao;
import centralchamados.integracao.NotificacaoSimples;
import centralchamados.integracao.NotificacaoUrgente;
import centralchamados.integracao.Notificador;
import centralchamados.integracao.NotificadorEmailAdapter;
import centralchamados.integracao.ServicoEmailExterno;
import centralchamados.integracao.SolicitanteObserver;
import centralchamados.modelo.Chamado;
import centralchamados.modelo.ChamadoBuilder;
import centralchamados.modelo.Prioridade;
import centralchamados.modelo.TipoChamado;
import centralchamados.modelo.TipoChamadoFactory;
import centralchamados.modelo.Usuario;

import java.time.LocalDateTime;

public class CentralChamadosFacade {

    private final Notificador notificador;
    private final CanalNotificacao canalNotificacao;
    private final NivelAtendimento cadeiaAtendimento;

    private int ultimoPrazoSlaHoras;
    private LocalDateTime ultimoPrazoLimite;
    private String ultimoNivelAtendimento;

    public CentralChamadosFacade() {
        this(new NotificadorEmailAdapter(new ServicoEmailExterno()));
    }

    public CentralChamadosFacade(NotificadorEmailAdapter adapter) {
        this(adapter, adapter != null ? new CanalEmail(adapter) : null);
    }

    public CentralChamadosFacade(Notificador notificador, CanalNotificacao canalNotificacao) {
        if (notificador == null || canalNotificacao == null) {
            throw new IllegalArgumentException("Notificador e canal de notificação são obrigatórios");
        }
        this.notificador = notificador;
        this.canalNotificacao = canalNotificacao;
        this.cadeiaAtendimento = montarCadeiaAtendimento();
    }

    private NivelAtendimento montarCadeiaAtendimento() {
        NivelAtendimento n1 = new AtendimentoN1();
        NivelAtendimento n2 = new AtendimentoN2();
        NivelAtendimento especialista = new AtendimentoEspecialista();
        n1.setSuperior(n2);
        n2.setSuperior(especialista);
        return n1;
    }

    @SuppressWarnings("deprecation")
    public Chamado abrirChamado(String titulo, String tipo, Prioridade prioridade, Usuario solicitante) {
        // 1. Factory Method: instancia o tipo do chamado
        TipoChamado tipoChamado = TipoChamadoFactory.obter(tipo);

        // 2. Builder: constrói o chamado (preserva prioridade padrão do tipo se prioridade for nula)
        ChamadoBuilder builder = new ChamadoBuilder()
                .setTitulo(titulo)
                .setTipo(tipoChamado)
                .setSolicitante(solicitante);

        if (prioridade != null) {
            builder.setPrioridade(prioridade);
        }

        Chamado chamado = builder.build();

        // 3. Strategy: calcula o SLA com base na prioridade definida
        PrazoAtendimento prazoAtendimento = PrazoAtendimento.paraPrioridade(chamado.getPrioridade());
        this.ultimoPrazoSlaHoras = prazoAtendimento.getPrazoHoras();
        this.ultimoPrazoLimite = prazoAtendimento.calcularPrazo(chamado);

        // 4. Chain of Responsibility: escalona o chamado na cadeia de atendimento
        this.ultimoNivelAtendimento = cadeiaAtendimento.atender(chamado);

        // 5. Observer: inscreve o observador do solicitante para futuras mudanças de estado
        SolicitanteObserver observer = new SolicitanteObserver(notificador);
        chamado.addObserver(observer);

        // 6. Bridge: dispara a notificação inicial conforme a urgência da prioridade
        Notificacao notificacao = (chamado.getPrioridade() == Prioridade.CRITICA
                || chamado.getPrioridade() == Prioridade.ALTA)
                ? new NotificacaoUrgente(canalNotificacao)
                : new NotificacaoSimples(canalNotificacao);

        String mensagem = "Chamado '" + chamado.getTitulo()
                + "' aberto | SLA: " + ultimoPrazoSlaHoras + "h"
                + " | Atendimento: " + ultimoNivelAtendimento;
        notificacao.enviar(solicitante, mensagem);

        return chamado;
    }

    public int getUltimoPrazoSlaHoras() {
        return ultimoPrazoSlaHoras;
    }

    public LocalDateTime getUltimoPrazoLimite() {
        return ultimoPrazoLimite;
    }

    public String getUltimoNivelAtendimento() {
        return ultimoNivelAtendimento;
    }
}