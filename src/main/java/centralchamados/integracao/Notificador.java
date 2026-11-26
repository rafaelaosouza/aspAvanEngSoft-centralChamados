package centralchamados.integracao;

import centralchamados.modelo.Usuario;

public interface Notificador {

    String notificar(Usuario destinatario, String mensagem);

}
