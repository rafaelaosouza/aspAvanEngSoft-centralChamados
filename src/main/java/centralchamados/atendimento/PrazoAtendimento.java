package centralchamados.atendimento;

import centralchamados.modelo.Chamado;
import centralchamados.modelo.Prioridade;

import java.time.LocalDateTime;

public class PrazoAtendimento {

    private CalculoSla calculoSla;

    public PrazoAtendimento(CalculoSla calculoSla) {
        this.calculoSla = calculoSla;
    }

    public static PrazoAtendimento paraPrioridade(Prioridade prioridade) {
        switch (prioridade) {
            case BAIXA:
                return new PrazoAtendimento(new SlaBaixa());
            case ALTA:
                return new PrazoAtendimento(new SlaAlta());
            case CRITICA:
                return new PrazoAtendimento(new SlaCritica());
            default:
                return new PrazoAtendimento(new SlaMedia());
        }
    }

    public void setCalculoSla(CalculoSla calculoSla) {
        this.calculoSla = calculoSla;
    }

    public int getPrazoHoras() {
        return calculoSla.calcularPrazoHoras();
    }

    public LocalDateTime calcularPrazo(Chamado chamado) {
        return chamado.getDataAbertura().plusHours(calculoSla.calcularPrazoHoras());
    }

    public boolean estaAtrasado(Chamado chamado, LocalDateTime momento) {
        return momento.isAfter(calcularPrazo(chamado));
    }
}
