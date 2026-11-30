package centralchamados.acao;

import java.util.ArrayDeque;
import java.util.Deque;

public class GerenciadorAcoes {

    private final Deque<AcaoChamado> acoesExecutadas = new ArrayDeque<>();

    public void executar(AcaoChamado acao) {
        acao.executar();
        acoesExecutadas.push(acao);
    }

    public void desfazerUltima() {
        if (!acoesExecutadas.isEmpty()) {
            acoesExecutadas.pop().desfazer();
        }
    }

}
