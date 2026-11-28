package centralchamados.integracao;

import centralchamados.acesso.Configuracao;
import centralchamados.modelo.Usuario;

public class NotificadorEmailAdapter implements Notificador {

    private ServicoEmailExterno servicoEmail;

    public NotificadorEmailAdapter(ServicoEmailExterno servicoEmail) {
        this.servicoEmail = servicoEmail;
    }

    public String notificar(Usuario destinatario, String mensagem) {
        String remetente = Configuracao.getInstance().getEmailRemetente();
        String assunto = Configuracao.getInstance().getNomeEmpresa() + " - Atualização do chamado";
        if (servicoEmail.enviar(remetente, destinatario.getEmail(), assunto, mensagem)) {
            return "E-mail enviado para " + destinatario.getNome();
        }
        return "Falha ao enviar e-mail para " + destinatario.getNome();
    }
}
