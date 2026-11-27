package centralchamados.ciclo;

import centralchamados.modelo.Chamado;

public class EstadoAguardando extends EstadoChamado {

    private static EstadoChamado estado;
    private EstadoAguardando(){}
    public static EstadoAguardando getInstance() {
        if (estado == null) {
            estado = new EstadoAguardando();
        }
        return (EstadoAguardando) estado;
    }

    @Override
    String getNomeEstado() {
        return "Aguardando";
    }

    @Override
    public boolean iniciarAtendimento(Chamado chamado) {
        chamado.setEstado(EstadoEmAtendimento.getInstance());
        return true;
    }
    
}
