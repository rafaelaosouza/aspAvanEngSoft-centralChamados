package centralchamados.atendimento;

import centralchamados.modelo.Chamado;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class SlaDecoratorTest {

    @Test
    void deveReduzirPrazoPelaMetadeParaClienteVip() {
        CalculoSla sla = new ClienteVipSla(new SlaMedia());

        assertEquals(12, sla.calcularPrazoHoras());
    }

    @Test
    void deveSomarDozeHorasParaChamadoForaDoHorario() {
        CalculoSla sla = new ForaDoHorarioSla(new SlaAlta());

        assertEquals(20, sla.calcularPrazoHoras());
    }

    @Test
    void deveAplicarForaDoHorarioAntesDoVip() {
        CalculoSla sla = new ClienteVipSla(new ForaDoHorarioSla(new SlaAlta()));

        assertEquals(10, sla.calcularPrazoHoras());
    }

    @Test
    void deveAplicarVipAntesDoForaDoHorario() {
        CalculoSla sla = new ForaDoHorarioSla(new ClienteVipSla(new SlaAlta()));

        assertEquals(16, sla.calcularPrazoHoras());
    }

    @Test
    void deveManterPrazoOriginalNoComponenteDecorado() {
        SlaCritica critica = new SlaCritica();
        new ClienteVipSla(critica);

        assertEquals(4, critica.calcularPrazoHoras());
    }

    @Test
    void deveCalcularDataLimiteComPrazoDecorado() {
        Chamado chamado = new Chamado();
        chamado.setDataAbertura(LocalDateTime.of(2026, 11, 2, 9, 0));
        PrazoAtendimento prazo = new PrazoAtendimento(new ClienteVipSla(new SlaBaixa()));

        assertEquals(LocalDateTime.of(2026, 11, 3, 21, 0), prazo.calcularPrazo(chamado));
    }

}
