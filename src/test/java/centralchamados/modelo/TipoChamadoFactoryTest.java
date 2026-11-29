package centralchamados.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TipoChamadoFactoryTest {

    @Test
    public void testObterIncidente() {
        TipoChamado tipoChamado = TipoChamadoFactory.obter("Incidente");

        assertEquals(Prioridade.CRITICA, tipoChamado.getPrioridade());
        assertEquals("Incidente", tipoChamado.getDescricao());
    }

    @Test
    public void testObterProblema() {
        TipoChamado tipoChamado = TipoChamadoFactory.obter("Problema");

        assertEquals(Prioridade.ALTA, tipoChamado.getPrioridade());
        assertEquals("Problema", tipoChamado.getDescricao());
    }

    @Test 
    public void testObterRequisicao() {
        TipoChamado tipoChamado = TipoChamadoFactory.obter("Requisicao");

        assertEquals(Prioridade.BAIXA, tipoChamado.getPrioridade());
        assertEquals("Requisição", tipoChamado.getDescricao());
    }

    @Test 
    public void testObterTipoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> TipoChamadoFactory.obter("Invalido"));
    }

}
