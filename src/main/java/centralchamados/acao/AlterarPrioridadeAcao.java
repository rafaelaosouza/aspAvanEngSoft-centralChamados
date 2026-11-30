package centralchamados.acao;

import centralchamados.modelo.Chamado;
import centralchamados.modelo.Prioridade;

import java.util.Objects;

public class AlterarPrioridadeAcao implements AcaoChamado {

    private final Chamado chamado;
    private final Prioridade prioridade;
    private Prioridade prioridadeAnterior;

    public AlterarPrioridadeAcao(Chamado chamado, Prioridade prioridade) {
        this.chamado = Objects.requireNonNull(chamado, "Chamado obrigatório");
        this.prioridade = prioridade;
    }

    @Override
    public void executar() {
        prioridadeAnterior = chamado.getPrioridade();
        chamado.setPrioridade(prioridade);
    }

    @Override
    public void desfazer() {
        chamado.setPrioridade(prioridadeAnterior);
    }

}
