package centralchamados.acao;

import centralchamados.modelo.Chamado;
import centralchamados.modelo.Usuario;

import java.util.Objects;

public class AtribuirAtendenteAcao implements AcaoChamado {

    private final Chamado chamado;
    private final Usuario atendente;
    private Usuario atendenteAnterior;

    public AtribuirAtendenteAcao(Chamado chamado, Usuario atendente) {
        this.chamado = Objects.requireNonNull(chamado, "Chamado obrigatório");
        this.atendente = atendente;
    }

    @Override
    public void executar() {
        atendenteAnterior = chamado.getAtendente();
        chamado.setAtendente(atendente);
    }

    @Override
    public void desfazer() {
        chamado.setAtendente(atendenteAnterior);
    }

}
