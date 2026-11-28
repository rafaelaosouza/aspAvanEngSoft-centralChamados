package centralchamados.modelo;

public class TipoIncidente implements TipoChamado {
    
    @Override
    public String getDescricao() {
        return "Incidente";
    }

    @Override
    public Prioridade getPrioridade() {
        return Prioridade.CRITICA;
    }

}
