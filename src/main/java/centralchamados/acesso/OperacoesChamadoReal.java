package centralchamados.acesso;

import centralchamados.modelo.Chamado;
import centralchamados.modelo.Usuario;

public class OperacoesChamadoReal implements OperacoesChamado {

    @Override
    public boolean fechar(Chamado chamado, Usuario usuario) {
        if (chamado == null) {
            throw new IllegalArgumentException("Chamado inválido");
        }
        return chamado.getEstado().fechar(chamado);
    }

    @Override
    public boolean excluir(Chamado chamado, Usuario usuario) {
        if (chamado == null) {
            throw new IllegalArgumentException("Chamado inválido");
        }
        return true;
    }

}