package centralchamados.relatorio;

import centralchamados.acesso.Configuracao;
import centralchamados.modelo.Chamado;
import centralchamados.modelo.ChamadoBuilder;
import centralchamados.modelo.Perfil;
import centralchamados.modelo.Prioridade;
import centralchamados.modelo.TipoIncidente;
import centralchamados.modelo.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RelatorioEncerramentoTest {

    @Test
    void deveGerarRelatorioResumidoComCabecalhoDetalhesERodape() {
        Usuario solicitante = new Usuario("Marco Antonio", "marco@empresa.com", Perfil.ADMINISTRADOR);
        Chamado chamado = new ChamadoBuilder()
                .setId(101)
                .setTitulo("Falha na VPN")
                .setPrioridade(Prioridade.ALTA)
                .setSolicitante(solicitante)
                .build();

        RelatorioEncerramento relatorio = new RelatorioResumido();
        String saida = relatorio.gerar(chamado);

        String empresa = Configuracao.getInstance().getNomeEmpresa();
        assertTrue(saida.startsWith("=== " + empresa + " - Relatório de Encerramento ==="));
        assertTrue(saida.contains("Chamado #101 | Título: Falha na VPN | Prioridade: ALTA"));
        assertTrue(saida.endsWith("=== Fim do Relatório ==="));
    }

    @Test
    void deveGerarRelatorioDetalhadoCompleto() {
        Usuario solicitante = new Usuario("Mariana Costa", "mariana@empresa.com", Perfil.ADMINISTRADOR);
        Usuario atendente = new Usuario("Lucas Pereira", "lucas@empresa.com", Perfil.ADMINISTRADOR);

        Chamado chamado = new ChamadoBuilder()
                .setId(202)
                .setTitulo("Queda no servidor ERP")
                .setDescricao("Serviço indisponível após atualização")
                .setCategoria("Sistemas")
                .setTipo(new TipoIncidente())
                .setPrioridade(Prioridade.CRITICA)
                .setSolicitante(solicitante)
                .setAtendente(atendente)
                .build();

        RelatorioEncerramento relatorio = new RelatorioDetalhado();
        String saida = relatorio.gerar(chamado);

        String empresa = Configuracao.getInstance().getNomeEmpresa();
        assertTrue(saida.startsWith("=== " + empresa + " - Relatório de Encerramento ==="));
        assertTrue(saida.contains("Chamado #202"));
        assertTrue(saida.contains("Título: Queda no servidor ERP"));
        assertTrue(saida.contains("Tipo: Incidente"));
        assertTrue(saida.contains("Categoria: Sistemas"));
        assertTrue(saida.contains("Prioridade: CRITICA"));
        assertTrue(saida.contains("Descrição: Serviço indisponível após atualização"));
        assertTrue(saida.contains("Solicitante: Mariana Costa"));
        assertTrue(saida.contains("Atendente: Lucas Pereira"));
        assertTrue(saida.endsWith("=== Fim do Relatório ==="));
    }

    @Test
    void deveGerarRelatorioDetalhadoComCamposOpcionaisNulos() {
        Chamado chamado = new Chamado();
        chamado.setId(303);
        chamado.setTitulo("Chamado básico");

        RelatorioEncerramento relatorio = new RelatorioDetalhado();
        String saida = relatorio.gerar(chamado);

        assertTrue(saida.contains("Chamado #303"));
        assertTrue(saida.contains("Título: Chamado básico"));
        assertTrue(saida.contains("Tipo: Não informado"));
        assertTrue(saida.contains("Categoria: Não informada"));
        assertTrue(saida.contains("Descrição: Sem descrição"));
        assertTrue(saida.contains("Solicitante: Não informado"));
        assertTrue(saida.contains("Atendente: Não atribuído"));
    }

    @Test
    void deveLancarExcecaoQuandoChamadoForNulo() {
        RelatorioEncerramento relatorio = new RelatorioResumido();

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> relatorio.gerar(null)
        );
        assertEquals("Chamado inválido", ex.getMessage());
    }
}