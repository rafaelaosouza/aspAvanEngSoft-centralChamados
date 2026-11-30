package centralchamados.integracao;

import centralchamados.modelo.Usuario;

public interface CanalNotificacao {

    String enviar(Usuario destinatario, String mensagem);

}