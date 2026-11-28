package centralchamados.modelo;

public class TipoRequisicao implements TipoChamado {

    @Override
    public String getDescricao() {
        return "Requisição";
    }

    @Override
    public Prioridade getPrioridade() {
        return Prioridade.BAIXA;
    }

}
