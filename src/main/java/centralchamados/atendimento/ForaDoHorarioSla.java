package centralchamados.atendimento;

public class ForaDoHorarioSla extends SlaDecorator {

    public ForaDoHorarioSla(CalculoSla calculoSla) {
        super(calculoSla);
    }

    public int calcularPrazoHoras() {
        return super.calcularPrazoHoras() + 12;
    }
}
