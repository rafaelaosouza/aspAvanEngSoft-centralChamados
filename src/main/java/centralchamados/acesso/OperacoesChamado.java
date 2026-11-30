package centralchamados.acesso;

import centralchamados.modelo.Chamado;
import centralchamados.modelo.Usuario;

public interface OperacoesChamado {

    boolean fechar(Chamado chamado, Usuario usuario);

    boolean excluir(Chamado chamado, Usuario usuario);

}