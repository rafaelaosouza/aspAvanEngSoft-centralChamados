package centralchamados.relatorio;

import centralchamados.acesso.Configuracao;
import centralchamados.modelo.Chamado;

public abstract class RelatorioEncerramento {

    public final String gerar(Chamado chamado) {
        if (chamado == null) {
            throw new IllegalArgumentException("Chamado inválido");
        }
        return gerarCabecalho() + "\n" + detalhar(chamado) + "\n" + gerarRodape();
    }

    protected String gerarCabecalho() {
        String empresa = Configuracao.getInstance().getNomeEmpresa();
        return "=== " + empresa + " - Relatório de Encerramento ===";
    }

    protected abstract String detalhar(Chamado chamado);

    protected String gerarRodape() {
        return "=== Fim do Relatório ===";
    }
}