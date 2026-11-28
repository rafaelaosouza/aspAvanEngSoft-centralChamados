package centralchamados.atendimento;

public class ClienteVipSla extends SlaDecorator {

    public ClienteVipSla(CalculoSla calculoSla) {
        super(calculoSla);
    }

    public int calcularPrazoHoras() {
        return super.calcularPrazoHoras() / 2;
    }
}
