package centralchamados.relatorio;

import centralchamados.modelo.TipoIncidente;
import centralchamados.modelo.TipoProblema;
import centralchamados.modelo.TipoRequisicao;

public class RelatorioTextoVisitor implements VisitorTipo {

    @Override
    public String visitarIncidente(TipoIncidente incidente) {
        return "Tipo: " + incidente.getDescricao() + " | Prioridade padrão: " + incidente.getPrioridade();
    }

    @Override
    public String visitarProblema(TipoProblema problema) {
        return "Tipo: " + problema.getDescricao() + " | Prioridade padrão: " + problema.getPrioridade();
    }

    @Override
    public String visitarRequisicao(TipoRequisicao requisicao) {
        return "Tipo: " + requisicao.getDescricao() + " | Prioridade padrão: " + requisicao.getPrioridade();
    }

}