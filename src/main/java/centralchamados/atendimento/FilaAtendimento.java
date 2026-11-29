package centralchamados.atendimento;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import centralchamados.modelo.Chamado;

public class FilaAtendimento implements Iterable<Chamado> {

    private List<Chamado> chamados = new ArrayList<Chamado>();

    public FilaAtendimento(Chamado... chamados){
        this.chamados = Arrays.asList(chamados);
    }

    @Override
    public Iterator<Chamado> iterator() {
        return chamados.iterator();
    }
    
}
