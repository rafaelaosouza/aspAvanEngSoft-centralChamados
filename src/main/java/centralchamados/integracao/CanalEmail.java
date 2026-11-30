package centralchamados.integracao;

import centralchamados.modelo.Usuario;

public class CanalEmail implements CanalNotificacao {

    private final Notificador notificador;

    public CanalEmail(Notificador notificador) {
        if (notificador == null) {
            throw new IllegalArgumentException("Notificador obrigatório");
        }
        this.notificador = notificador;
    }

    @Override
    public String enviar(Usuario destinatario, String mensagem) {
        return notificador.notificar(destinatario, mensagem);
    }

}