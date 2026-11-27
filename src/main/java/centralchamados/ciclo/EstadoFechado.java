package centralchamados.ciclo;

public class EstadoFechado extends EstadoChamado {

    private static EstadoChamado estado;
    private EstadoFechado(){}
    public static EstadoFechado getInstance() {
        if (estado == null) {
            estado = new EstadoFechado();
        }
        return (EstadoFechado) estado;
    }

    @Override
    String getNomeEstado() {
        return "Fechado";
    }

}
