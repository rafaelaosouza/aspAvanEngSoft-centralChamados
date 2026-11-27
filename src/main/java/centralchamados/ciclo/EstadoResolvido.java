package centralchamados.ciclo;

import centralchamados.modelo.Chamado;

public class EstadoResolvido  extends EstadoChamado {

    private static EstadoChamado estado;
    private EstadoResolvido(){}
    public static EstadoResolvido getInstance() {
        if (estado == null) {
            estado = new EstadoResolvido();
        }
        return (EstadoResolvido) estado;
    }

    @Override
    String getNomeEstado() {
        return "Resolvido";
    }

    @Override
    public boolean reabrir(Chamado chamado) {
        chamado.setEstado(EstadoAberto.getInstance());
        return true;
    }

    @Override
    public boolean fechar(Chamado chamado) {
        chamado.setEstado(EstadoFechado.getInstance());
        return true;
    }

}
