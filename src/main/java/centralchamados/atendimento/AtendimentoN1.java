package centralchamados.atendimento;

import centralchamados.modelo.Prioridade;

public class AtendimentoN1 extends NivelAtendimento {

    public AtendimentoN1() {
        this(null);
    }

    public AtendimentoN1(NivelAtendimento superior) {
        prioridadesAtendidas.add(Prioridade.BAIXA);
        prioridadesAtendidas.add(Prioridade.MEDIA);
        setSuperior(superior);
    }

    public String getDescricaoNivel() {
        return "Suporte N1";
    }
}
