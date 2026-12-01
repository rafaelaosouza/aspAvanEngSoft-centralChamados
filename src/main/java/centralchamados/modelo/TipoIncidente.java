package centralchamados.modelo;

import centralchamados.relatorio.VisitorTipo;

public class TipoIncidente implements TipoChamado {
    
    @Override
    public String getDescricao() {
        return "Incidente";
    }

    @Override
    public Prioridade getPrioridade() {
        return Prioridade.CRITICA;
    }

    @Override
    public String aceitar(VisitorTipo visitor) {
        return visitor.visitarIncidente(this);
    }

}
