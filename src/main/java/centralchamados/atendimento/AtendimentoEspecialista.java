package centralchamados.atendimento;

import centralchamados.modelo.Prioridade;

public class AtendimentoEspecialista extends NivelAtendimento {

    public AtendimentoEspecialista() {
        this(null);
    }

    public AtendimentoEspecialista(NivelAtendimento superior) {
        prioridadesAtendidas.add(Prioridade.CRITICA);
        setSuperior(superior);
    }

    public String getDescricaoNivel() {
        return "Especialista";
    }
}
