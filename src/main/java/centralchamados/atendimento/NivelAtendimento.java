package centralchamados.atendimento;

import centralchamados.modelo.Chamado;
import centralchamados.modelo.Prioridade;

import java.util.ArrayList;
import java.util.List;

public abstract class NivelAtendimento {

    protected List<Prioridade> prioridadesAtendidas = new ArrayList<Prioridade>();
    private NivelAtendimento superior;

    public NivelAtendimento getSuperior() {
        return superior;
    }

    public void setSuperior(NivelAtendimento superior) {
        this.superior = superior;
    }

    public abstract String getDescricaoNivel();

    public String atender(Chamado chamado) {
        if (prioridadesAtendidas.contains(chamado.getPrioridade())) {
            return getDescricaoNivel();
        }
        if (superior != null) {
            return superior.atender(chamado);
        }
        return "Sem atendimento disponível";
    }
}
