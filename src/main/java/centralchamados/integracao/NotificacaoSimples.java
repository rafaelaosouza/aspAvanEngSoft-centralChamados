package centralchamados.integracao;

import centralchamados.modelo.Usuario;

public class NotificacaoSimples extends Notificacao {

    public NotificacaoSimples(CanalNotificacao canal) {
        super(canal);
    }

    @Override
    public String enviar(Usuario destinatario, String mensagem) {
        return canal.enviar(destinatario, "[Simples] " + mensagem);
    }

}