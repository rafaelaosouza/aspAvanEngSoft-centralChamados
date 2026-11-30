package centralchamados.atendimento;

import centralchamados.modelo.Prioridade;

public class AtendimentoN2 extends NivelAtendimento {

    public AtendimentoN2() {
        this(null);
    }

    public AtendimentoN2(NivelAtendimento superior) {
        prioridadesAtendidas.add(Prioridade.ALTA);
        setSuperior(superior);
    }

    public String getDescricaoNivel() {
        return "Suporte N2";
    }
}
