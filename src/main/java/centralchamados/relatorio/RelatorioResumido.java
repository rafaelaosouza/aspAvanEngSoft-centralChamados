package centralchamados.relatorio;

import centralchamados.modelo.Chamado;

public class RelatorioResumido extends RelatorioEncerramento {

    @Override
    protected String detalhar(Chamado chamado) {
        return "Chamado #" + chamado.getId()
                + " | Título: " + chamado.getTitulo()
                + " | Prioridade: " + chamado.getPrioridade();
    }
}