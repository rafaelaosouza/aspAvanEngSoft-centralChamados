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
import centralchamados.modelo.Categoria;
import centralchamados.modelo.Chamado;
import centralchamados.modelo.ChamadoBuilder;
import centralchamados.modelo.GrupoCategoria;
import centralchamados.modelo.ItemCategoria;
import centralchamados.modelo.Prioridade;
import centralchamados.modelo.TipoChamado;
import centralchamados.modelo.TipoChamadoFactory;
import centralchamados.modelo.Usuario;

import java.time.LocalDateTime;

public class CentralChamadosFacade {

    private final Notificador notificador;
    private final CanalNotificacao canalNotificacao;
    private final NivelAtendimento cadeiaAtendimento;
    private final Categoria arvoreCategorias;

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
        this.arvoreCategorias = montarArvoreCategorias();
    }

    private NivelAtendimento montarCadeiaAtendimento() {
        NivelAtendimento n1 = new AtendimentoN1();
        NivelAtendimento n2 = new AtendimentoN2();
        NivelAtendimento especialista = new AtendimentoEspecialista();
        n1.setSuperior(n2);
        n2.setSuperior(especialista);
        return n1;
    }

    private Categoria montarArvoreCategorias() {
        GrupoCategoria raiz = new GrupoCategoria("Categorias");

        GrupoCategoria infraestrutura = new GrupoCategoria("Infraestrutura");
        infraestrutura.adicionar(new ItemCategoria("Rede"));
        infraestrutura.adicionar(new ItemCategoria("Impressora"));

        GrupoCategoria sistemas = new GrupoCategoria("Sistemas");
        sistemas.adicionar(new ItemCategoria("ERP"));

        raiz.adicionar(infraestrutura);
        raiz.adicionar(sistemas);
        return raiz;
    }

    private boolean existeNaArvore(Categoria atual, String nomeCategoria) {
        if (atual.getNome().equalsIgnoreCase(nomeCategoria)) {
            return true;
        }
        if (atual instanceof GrupoCategoria grupo) {
            for (Categoria filha : grupo.getCategorias()) {
                if (existeNaArvore(filha, nomeCategoria)) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getEstruturaCategorias() {
        return arvoreCategorias.getEstrutura();
    }

    public Chamado abrirChamado(String titulo, String tipo, Prioridade prioridade, Usuario solicitante) {
        return abrirChamado(titulo, tipo, prioridade, null, solicitante);
    }

    @SuppressWarnings("deprecation")
    public Chamado abrirChamado(String titulo, String tipo, Prioridade prioridade, String categoria, Usuario solicitante) {
        // 1. Factory Method: instancia o tipo do chamado
        TipoChamado tipoChamado = TipoChamadoFactory.obter(tipo);

        // 2. Composite: valida se a categoria informada existe na árvore
        if (categoria != null && (categoria.isBlank() || !existeNaArvore(arvoreCategorias, categoria))) {
            throw new IllegalArgumentException("Categoria inválida: " + categoria);
        }

        // 3. Builder: constrói o chamado mantendo categoria como String
        ChamadoBuilder builder = new ChamadoBuilder()
                .setTitulo(titulo)
                .setTipo(tipoChamado)
                .setSolicitante(solicitante);

        if (categoria != null) {
            builder.setCategoria(categoria);
        }

        if (prioridade != null) {
            builder.setPrioridade(prioridade);
        }

        Chamado chamado = builder.build();

        // 4. Strategy: calcula o SLA com base na prioridade definida
        PrazoAtendimento prazoAtendimento = PrazoAtendimento.paraPrioridade(chamado.getPrioridade());
        this.ultimoPrazoSlaHoras = prazoAtendimento.getPrazoHoras();
        this.ultimoPrazoLimite = prazoAtendimento.calcularPrazo(chamado);

        // 5. Chain of Responsibility: escalona o chamado na cadeia de atendimento
        this.ultimoNivelAtendimento = cadeiaAtendimento.atender(chamado);

        // 6. Observer: inscreve o observador do solicitante para futuras mudanças de estado
        SolicitanteObserver observer = new SolicitanteObserver(notificador);
        chamado.addObserver(observer);

        // 7. Bridge: dispara a notificação inicial conforme a urgência da prioridade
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