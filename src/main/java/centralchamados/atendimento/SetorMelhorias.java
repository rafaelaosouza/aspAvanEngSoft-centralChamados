package centralchamados.atendimento;

import centralchamados.integracao.Notificador;
import centralchamados.modelo.Perfil;
import centralchamados.modelo.Usuario;

public class SetorMelhorias implements Setor {

    private final Usuario responsavel;

    public SetorMelhorias() {
        this.responsavel = new Usuario("Equipe Melhorias", "melhorias@empresa.com", Perfil.ADMINISTRADOR);
    }

    @Override
    public String receberMensagem(Notificador notificador, Usuario solicitante, String tipoMensagem, String mensagem) {
        String conteudo = "[" + tipoMensagem + " - Setor de Melhorias] Solicitante: "
                + solicitante.getNome() + " (" + solicitante.getEmail() + ") | Mensagem: " + mensagem;
        return notificador.notificar(responsavel, conteudo);
    }

}