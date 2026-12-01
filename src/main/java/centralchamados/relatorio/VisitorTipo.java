package centralchamados.relatorio;

import centralchamados.modelo.TipoIncidente;
import centralchamados.modelo.TipoProblema;
import centralchamados.modelo.TipoRequisicao;

public interface VisitorTipo {

    String visitarIncidente(TipoIncidente incidente);

    String visitarProblema(TipoProblema problema);

    String visitarRequisicao(TipoRequisicao requisicao);

}