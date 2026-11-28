package centralchamados.acesso;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class ConfiguracaoTest {

    @BeforeEach
    void setUp() {
        Configuracao.getInstance().setInicioAtendimento(LocalTime.of(8, 0));
        Configuracao.getInstance().setFimAtendimento(LocalTime.of(18, 0));
    }

    @Test
    void deveRetornarSempreAMesmaInstancia() {
        assertSame(Configuracao.getInstance(), Configuracao.getInstance());
    }

    @Test
    void deveRetornarNomeEmpresa() {
        Configuracao.getInstance().setNomeEmpresa("Empresa 1");
        assertEquals("Empresa 1", Configuracao.getInstance().getNomeEmpresa());
    }

    @Test
    void deveRetornarEmailRemetente() {
        Configuracao.getInstance().setEmailRemetente("chamados@empresa1.com");
        assertEquals("chamados@empresa1.com", Configuracao.getInstance().getEmailRemetente());
    }

    @Test
    void naoDeveEstarNoHorarioUmMinutoAntesDoInicio() {
        assertFalse(Configuracao.getInstance().estaNoHorarioDeAtendimento(LocalTime.of(7, 59)));
    }

    @Test
    void deveEstarNoHorarioNoInicioDoAtendimento() {
        assertTrue(Configuracao.getInstance().estaNoHorarioDeAtendimento(LocalTime.of(8, 0)));
    }

    @Test
    void deveEstarNoHorarioUmMinutoAntesDoFim() {
        assertTrue(Configuracao.getInstance().estaNoHorarioDeAtendimento(LocalTime.of(17, 59)));
    }

    @Test
    void naoDeveEstarNoHorarioNoFimDoAtendimento() {
        assertFalse(Configuracao.getInstance().estaNoHorarioDeAtendimento(LocalTime.of(18, 0)));
    }

    @Test
    void deveUsarNovoHorarioDeAtendimento() {
        Configuracao.getInstance().setInicioAtendimento(LocalTime.of(6, 0));
        assertTrue(Configuracao.getInstance().estaNoHorarioDeAtendimento(LocalTime.of(7, 0)));
    }

}
