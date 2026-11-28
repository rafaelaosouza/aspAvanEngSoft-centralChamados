package centralchamados.integracao;

import java.util.ArrayList;
import java.util.List;

public class ServicoEmailExterno {

    private List<String> enviados = new ArrayList<String>();

    public boolean enviar(String remetente, String destinatario, String assunto, String corpo) {
        if (destinatario == null || !destinatario.contains("@")) {
            return false;
        }
        enviados.add("De: " + remetente + " | Para: " + destinatario + " | Assunto: " + assunto + " | " + corpo);
        return true;
    }

    public List<String> getEnviados() {
        return enviados;
    }
}
