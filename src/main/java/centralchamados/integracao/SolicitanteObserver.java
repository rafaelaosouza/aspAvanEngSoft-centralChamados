package centralchamados.integracao;

import centralchamados.modelo.Chamado;
import centralchamados.modelo.Usuario;

import java.util.Observable;
import java.util.Observer;

@SuppressWarnings("deprecation")
public class SolicitanteObserver implements Observer {

    private final Notificador notificador;

    public SolicitanteObserver(Notificador notificador) {
        this.notificador = notificador;
    }

    @Override
    public void update(Observable o, Object arg) {
        if (!(o instanceof Chamado chamado)) {
            return;
        }

        Usuario solicitante = chamado.getSolicitante();
        if (solicitante == null) {
            return;
        }

        String nomeEstado = chamado.getEstado() != null
                ? chamado.getEstado().getClass().getSimpleName()
                : "Indefinido";

        String mensagem = "O chamado '" + chamado.getTitulo()
                + "' mudou de estado para: " + nomeEstado;

        notificador.notificar(solicitante, mensagem);
    }
}