package centralchamados.atendimento;

import java.util.Iterator;
import centralchamados.modelo.Chamado;
import centralchamados.modelo.Prioridade;

public class PainelAtendimento {

    public static int totalChamadosPorPrioridade(FilaAtendimento filaAtendimento, Prioridade prioridade){
        int quantidade = 0;
        for (Chamado c : filaAtendimento) if (c.getPrioridade() == prioridade) quantidade++;
        return quantidade;
    }

    public static int totalChamados(FilaAtendimento filaAtendimento){
        int quantidade = 0;
        for (Iterator<Chamado> iterator = filaAtendimento.iterator(); iterator.hasNext(); ) {
            quantidade++;
            iterator.next();
        }
        return quantidade;
    }

}
