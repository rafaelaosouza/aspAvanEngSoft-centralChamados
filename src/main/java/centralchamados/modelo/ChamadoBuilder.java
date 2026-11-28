package centralchamados.modelo;

public class ChamadoBuilder {

    private Chamado chamado;
    private boolean prioridadeInformada;

    public ChamadoBuilder() {
        chamado = new Chamado();
    }

    public Chamado build() {
        if (chamado.getTitulo() == null || chamado.getTitulo().equals("")) {
            throw new IllegalArgumentException("Título inválido");
        }
        if (chamado.getSolicitante() == null) {
            throw new IllegalArgumentException("Solicitante obrigatório");
        }
        if (chamado.getTipo() != null && !prioridadeInformada) {
            chamado.setPrioridade(chamado.getTipo().getPrioridade());
        }
        return chamado;
    }

    public ChamadoBuilder setId(int id) {
        chamado.setId(id);
        return this;
    }

    public ChamadoBuilder setTitulo(String titulo) {
        chamado.setTitulo(titulo);
        return this;
    }

    public ChamadoBuilder setDescricao(String descricao) {
        chamado.setDescricao(descricao);
        return this;
    }

    public ChamadoBuilder setPrioridade(Prioridade prioridade) {
        chamado.setPrioridade(prioridade);
        prioridadeInformada = true;
        return this;
    }

    public ChamadoBuilder setTipo(TipoChamado tipo) {
        chamado.setTipo(tipo);
        return this;
    }

    public ChamadoBuilder setCategoria(String categoria) {
        chamado.setCategoria(categoria);
        return this;
    }

    public ChamadoBuilder setSolicitante(Usuario solicitante) {
        chamado.setSolicitante(solicitante);
        return this;
    }

    public ChamadoBuilder setAtendente(Usuario atendente) {
        chamado.setAtendente(atendente);
        return this;
    }
}
