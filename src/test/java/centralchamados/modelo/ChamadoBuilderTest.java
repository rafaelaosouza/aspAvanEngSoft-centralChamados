package centralchamados.modelo;

import centralchamados.ciclo.EstadoAberto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChamadoBuilderTest {

    Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);

    @Test
    void deveRetornarExcecaoParaChamadoSemTitulo() {
        try {
            new ChamadoBuilder()
                    .setSolicitante(ana)
                    .setDescricao("Sem acesso à internet")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Título inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaChamadoComTituloVazio() {
        try {
            new ChamadoBuilder()
                    .setTitulo("")
                    .setSolicitante(ana)
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Título inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaChamadoSemSolicitante() {
        try {
            new ChamadoBuilder()
                    .setTitulo("Impressora não imprime")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Solicitante obrigatório", e.getMessage());
        }
    }

    @Test
    void deveRetornarChamadoValido() {
        Chamado chamado = new ChamadoBuilder()
                .setId(1)
                .setTitulo("Impressora não imprime")
                .setDescricao("A impressora do 2º andar não responde")
                .setCategoria("Impressora")
                .setSolicitante(ana)
                .build();

        assertEquals(1, chamado.getId());
        assertEquals("Impressora não imprime", chamado.getTitulo());
        assertEquals("Impressora", chamado.getCategoria());
        assertSame(ana, chamado.getSolicitante());
        assertSame(EstadoAberto.getInstance(), chamado.getEstado());
    }

    @Test
    void deveUsarPrioridadeMediaSemTipoNemPrioridade() {
        Chamado chamado = new ChamadoBuilder()
                .setTitulo("Dúvida sobre o sistema")
                .setSolicitante(ana)
                .build();

        assertEquals(Prioridade.MEDIA, chamado.getPrioridade());
    }

    @Test
    void deveUsarPrioridadeDoTipoQuandoNaoInformada() {
        Chamado chamado = new ChamadoBuilder()
                .setTitulo("Servidor fora do ar")
                .setTipo(TipoChamadoFactory.obter("Incidente"))
                .setSolicitante(ana)
                .build();

        assertEquals(Prioridade.CRITICA, chamado.getPrioridade());
    }

    @Test
    void deveManterPrioridadeInformadaMesmoComTipo() {
        Chamado chamado = new ChamadoBuilder()
                .setTitulo("Instalar programa")
                .setTipo(TipoChamadoFactory.obter("Requisicao"))
                .setPrioridade(Prioridade.ALTA)
                .setSolicitante(ana)
                .build();

        assertEquals(Prioridade.ALTA, chamado.getPrioridade());
    }

}
