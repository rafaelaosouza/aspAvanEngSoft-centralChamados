package centralchamados.modelo;

import centralchamados.relatorio.VisitorTipo;

public class TipoRequisicao implements TipoChamado {

    @Override
    public String getDescricao() {
        return "Requisição";
    }

    @Override
    public Prioridade getPrioridade() {
        return Prioridade.BAIXA;
    }

    @Override
    public String aceitar(VisitorTipo visitor) {
        return visitor.visitarRequisicao(this);
    }

}
