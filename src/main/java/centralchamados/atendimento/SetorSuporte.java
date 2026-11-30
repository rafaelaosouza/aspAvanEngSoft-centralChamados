package centralchamados.atendimento;

import centralchamados.integracao.Notificador;
import centralchamados.modelo.Perfil;
import centralchamados.modelo.Usuario;

public class SetorSuporte implements Setor {

    private final Usuario responsavel;

    public SetorSuporte() {
        this.responsavel = new Usuario("Equipe Suporte", "suporte@empresa.com", Perfil.ADMINISTRADOR);
    }

    @Override
    public String receberMensagem(Notificador notificador, Usuario solicitante, String tipoMensagem, String mensagem) {
        String conteudo = "[" + tipoMensagem + " - Setor de Suporte] Solicitante: "
                + solicitante.getNome() + " (" + solicitante.getEmail() + ") | Mensagem: " + mensagem;
        return notificador.notificar(responsavel, conteudo);
    }

}