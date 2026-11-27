package centralchamados.ciclo;

import centralchamados.modelo.Chamado;

public class EstadoAberto extends EstadoChamado {

    private static EstadoChamado estado;
    private EstadoAberto(){}
    public static EstadoAberto getInstance() {
        if (estado == null) {
            estado = new EstadoAberto();
        }
        return (EstadoAberto) estado;
    }

    @Override
    String getNomeEstado() {
        return "Aberto";
    }

    @Override
    public boolean iniciarAtendimento(Chamado chamado) {
        chamado.setEstado(EstadoEmAtendimento.getInstance());
        return true;
    }

}
