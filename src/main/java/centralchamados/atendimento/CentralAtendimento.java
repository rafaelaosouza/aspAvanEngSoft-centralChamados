package centralchamados.atendimento;

import centralchamados.integracao.Notificador;
import centralchamados.integracao.NotificadorEmailAdapter;
import centralchamados.integracao.ServicoEmailExterno;
import centralchamados.modelo.Usuario;

public class CentralAtendimento {

    private static final CentralAtendimento INSTANCIA = new CentralAtendimento();

    private Notificador notificador;
    private final Setor setorSuporte;
    private final Setor setorMelhorias;
    private final Setor setorOuvidoria;

    private CentralAtendimento() {
        this.notificador = new NotificadorEmailAdapter(new ServicoEmailExterno());
        this.setorSuporte = new SetorSuporte();
        this.setorMelhorias = new SetorMelhorias();
        this.setorOuvidoria = new SetorOuvidoria();
    }

    public static CentralAtendimento getInstance() {
        return INSTANCIA;
    }

    public void setNotificador(Notificador notificador) {
        if (notificador == null) {
            throw new IllegalArgumentException("Notificador obrigatório");
        }
        this.notificador = notificador;
    }

    private void validarEntrada(Usuario solicitante, String mensagem) {
        if (solicitante == null) {
            throw new IllegalArgumentException("Solicitante obrigatório");
        }
        if (mensagem == null || mensagem.isBlank()) {
            throw new IllegalArgumentException("Mensagem inválida");
        }
    }

    public String receberReclamacao(Usuario solicitante, String mensagem) {
        validarEntrada(solicitante, mensagem);
        return setorSuporte.receberMensagem(notificador, solicitante, "Reclamação", mensagem);
    }

    public String receberSugestao(Usuario solicitante, String mensagem) {
        validarEntrada(solicitante, mensagem);
        return setorMelhorias.receberMensagem(notificador, solicitante, "Sugestão", mensagem);
    }

    public String receberElogio(Usuario solicitante, String mensagem) {
        validarEntrada(solicitante, mensagem);
        return setorOuvidoria.receberMensagem(notificador, solicitante, "Elogio", mensagem);
    }

}