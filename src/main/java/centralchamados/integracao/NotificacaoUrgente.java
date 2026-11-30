package centralchamados.integracao;

import centralchamados.modelo.Usuario;

public class NotificacaoUrgente extends Notificacao {

    public NotificacaoUrgente(CanalNotificacao canal) {
        super(canal);
    }

    @Override
    public String enviar(Usuario destinatario, String mensagem) {
        return canal.enviar(destinatario, "[URGENTE] " + mensagem);
    }

}