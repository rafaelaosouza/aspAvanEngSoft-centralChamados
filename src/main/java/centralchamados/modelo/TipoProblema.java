package centralchamados.modelo;

import centralchamados.relatorio.VisitorTipo;

public class TipoProblema implements TipoChamado {
    
    @Override
    public String getDescricao() {
        return "Problema";
    }

    @Override
    public Prioridade getPrioridade() {
        return Prioridade.ALTA;
    }

    @Override
    public String aceitar(VisitorTipo visitor) {
        return visitor.visitarProblema(this);
    }

}
