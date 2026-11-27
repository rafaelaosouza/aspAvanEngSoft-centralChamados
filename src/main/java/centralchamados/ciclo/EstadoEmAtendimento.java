package centralchamados.ciclo;

import centralchamados.modelo.Chamado;

public class EstadoEmAtendimento extends EstadoChamado {

    private static EstadoChamado estado;
    private EstadoEmAtendimento(){}
    public static EstadoEmAtendimento getInstance() {
        if (estado == null) {
            estado = new EstadoEmAtendimento();
        }
        return (EstadoEmAtendimento) estado;
    }
    
    @Override
    String getNomeEstado() {
        return "Em Atendimento";
    }

    @Override 
    public boolean aguardar(Chamado chamado) {
        chamado.setEstado(EstadoAguardando.getInstance());
        return true;
    }

    @Override
    public boolean resolver(Chamado chamado) {
        chamado.setEstado(EstadoResolvido.getInstance());
        return true;
    }
    
}
