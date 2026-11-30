package centralchamados.relatorio;

import centralchamados.modelo.Chamado;

public class RelatorioDetalhado extends RelatorioEncerramento {

    @Override
    protected String detalhar(Chamado chamado) {
        String tipo = chamado.getTipo() != null ? chamado.getTipo().getDescricao() : "Não informado";
        String categoria = chamado.getCategoria() != null ? chamado.getCategoria() : "Não informada";
        String descricao = chamado.getDescricao() != null ? chamado.getDescricao() : "Sem descrição";
        String solicitante = chamado.getSolicitante() != null ? chamado.getSolicitante().getNome() : "Não informado";
        String atendente = chamado.getAtendente() != null ? chamado.getAtendente().getNome() : "Não atribuído";

        return "Chamado #" + chamado.getId()
                + "\nTítulo: " + chamado.getTitulo()
                + "\nTipo: " + tipo
                + "\nCategoria: " + categoria
                + "\nPrioridade: " + chamado.getPrioridade()
                + "\nDescrição: " + descricao
                + "\nSolicitante: " + solicitante
                + "\nAtendente: " + atendente;
    }
}