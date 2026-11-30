package centralchamados.integracao;

import centralchamados.modelo.Usuario;

public abstract class Notificacao {

    protected CanalNotificacao canal;

    protected Notificacao(CanalNotificacao canal) {
        if (canal == null) {
            throw new IllegalArgumentException("Canal de notificação obrigatório");
        }
        this.canal = canal;
    }

    public abstract String enviar(Usuario destinatario, String mensagem);

}