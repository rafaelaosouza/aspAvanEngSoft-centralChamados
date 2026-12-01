package centralchamados.atendimento;

import centralchamados.integracao.Notificador;
import centralchamados.modelo.Perfil;
import centralchamados.modelo.Usuario;

public class SetorOuvidoria implements Setor {

    private final Usuario responsavel;

    public SetorOuvidoria() {
        this.responsavel = new Usuario("Equipe Ouvidoria", "ouvidoria@empresa.com", Perfil.ADMINISTRADOR);
    }

    @Override
    public String receberMensagem(Notificador notificador, Usuario solicitante, String tipoMensagem, String mensagem) {
        String conteudo = "[" + tipoMensagem + " - Setor de Ouvidoria] Solicitante: "
                + solicitante.getNome() + " (" + solicitante.getEmail() + ") | Mensagem: " + mensagem;
        return notificador.notificar(responsavel, conteudo);
    }

}