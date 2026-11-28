package centralchamados.atendimento;

public abstract class SlaDecorator implements CalculoSla {

    private CalculoSla calculoSla;

    public SlaDecorator(CalculoSla calculoSla) {
        this.calculoSla = calculoSla;
    }

    public CalculoSla getCalculoSla() {
        return calculoSla;
    }

    public int calcularPrazoHoras() {
        return calculoSla.calcularPrazoHoras();
    }
}
