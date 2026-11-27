package centralchamados.ciclo;

import centralchamados.modelo.Chamado;

public abstract class EstadoChamado {

    abstract String getNomeEstado();

    public boolean iniciarAtendimento(Chamado chamado) { return false; }
    public boolean aguardar(Chamado chamado) { return false; }
    public boolean resolver(Chamado chamado) { return false; }
    public boolean reabrir(Chamado chamado) { return false; }
    public boolean fechar(Chamado chamado) { return false; }

}
