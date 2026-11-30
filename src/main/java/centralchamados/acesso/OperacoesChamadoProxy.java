package centralchamados.acesso;

import centralchamados.modelo.Chamado;
import centralchamados.modelo.Perfil;
import centralchamados.modelo.Usuario;

public class OperacoesChamadoProxy implements OperacoesChamado {

    private final OperacoesChamado operacoesReais;

    public OperacoesChamadoProxy() {
        this(new OperacoesChamadoReal());
    }

    public OperacoesChamadoProxy(OperacoesChamado operacoesReais) {
        if (operacoesReais == null) {
            throw new IllegalArgumentException("Operações reais obrigatórias");
        }
        this.operacoesReais = operacoesReais;
    }

    private void validarPermissao(Usuario usuario) {
        if (usuario == null || usuario.getPerfil() != Perfil.ADMINISTRADOR) {
            throw new IllegalArgumentException("Usuário não autorizado");
        }
    }

    @Override
    public boolean fechar(Chamado chamado, Usuario usuario) {
        validarPermissao(usuario);
        return operacoesReais.fechar(chamado, usuario);
    }

    @Override
    public boolean excluir(Chamado chamado, Usuario usuario) {
        validarPermissao(usuario);
        return operacoesReais.excluir(chamado, usuario);
    }

}