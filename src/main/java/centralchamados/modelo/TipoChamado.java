package centralchamados.modelo;

import centralchamados.relatorio.VisitorTipo;

public interface TipoChamado {
    String getDescricao();
    Prioridade getPrioridade();
    String aceitar(VisitorTipo visitor);
}
