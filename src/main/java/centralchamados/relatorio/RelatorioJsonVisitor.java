package centralchamados.relatorio;

import centralchamados.modelo.TipoIncidente;
import centralchamados.modelo.TipoProblema;
import centralchamados.modelo.TipoRequisicao;

public class RelatorioJsonVisitor implements VisitorTipo {

    @Override
    public String visitarIncidente(TipoIncidente incidente) {
        return "{\"tipo\":\"" + incidente.getDescricao()
                + "\",\"prioridadePadrao\":\"" + incidente.getPrioridade() + "\"}";
    }

    @Override
    public String visitarProblema(TipoProblema problema) {
        return "{\"tipo\":\"" + problema.getDescricao()
                + "\",\"prioridadePadrao\":\"" + problema.getPrioridade() + "\"}";
    }

    @Override
    public String visitarRequisicao(TipoRequisicao requisicao) {
        return "{\"tipo\":\"" + requisicao.getDescricao()
                + "\",\"prioridadePadrao\":\"" + requisicao.getPrioridade() + "\"}";
    }

}