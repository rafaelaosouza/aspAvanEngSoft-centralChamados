package centralchamados.modelo;

public class TipoProblema implements TipoChamado {
    
    @Override
    public String getDescricao() {
        return "Problema";
    }

    @Override
    public Prioridade getPrioridade() {
        return Prioridade.ALTA;
    }

}
