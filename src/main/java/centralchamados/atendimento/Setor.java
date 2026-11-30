package centralchamados.atendimento;

import centralchamados.integracao.Notificador;
import centralchamados.modelo.Usuario;

public interface Setor {

    String receberMensagem(Notificador notificador, Usuario solicitante, String tipoMensagem, String mensagem);

}