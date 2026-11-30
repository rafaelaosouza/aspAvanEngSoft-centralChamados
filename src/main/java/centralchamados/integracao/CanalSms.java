package centralchamados.integracao;

import centralchamados.modelo.Usuario;

public class CanalSms implements CanalNotificacao {

    @Override
    public String enviar(Usuario destinatario, String mensagem) {
        if (destinatario == null) {
            throw new IllegalArgumentException("Destinatário obrigatório");
        }
        return "SMS para " + destinatario.getNome() + ": " + mensagem;
    }

}