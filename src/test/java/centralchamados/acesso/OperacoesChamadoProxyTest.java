package centralchamados.acesso;

import centralchamados.ciclo.EstadoAberto;
import centralchamados.ciclo.EstadoFechado;
import centralchamados.modelo.Chamado;
import centralchamados.modelo.ChamadoBuilder;
import centralchamados.modelo.Perfil;
import centralchamados.modelo.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OperacoesChamadoProxyTest {

    private Chamado criarChamadoValido(Usuario solicitante) {
        return new ChamadoBuilder()
                .setTitulo("Ajuste de permissão de rede")
                .setSolicitante(solicitante)
                .build();
    }

    @Test
    void devePermitirAdministradorFecharChamadoResolvido() {
        Usuario admin = new Usuario("Darlan Silva", "darlan@empresa.com", Perfil.ADMINISTRADOR);
        Chamado chamado = criarChamadoValido(admin);

        assertTrue(chamado.getEstado().iniciarAtendimento(chamado));
        assertTrue(chamado.getEstado().resolver(chamado));

        OperacoesChamado operacoes = new OperacoesChamadoProxy();
        boolean fechado = operacoes.fechar(chamado, admin);

        assertTrue(fechado);
        assertEquals(EstadoFechado.getInstance(), chamado.getEstado());
    }

    @Test
    void deveDelegarAoEstadoERetornarFalseQuandoAdministradorTentarFecharChamadoAberto() {
        Usuario admin = new Usuario("Darlan Silva", "darlan@empresa.com", Perfil.ADMINISTRADOR);
        Chamado chamado = criarChamadoValido(admin);

        OperacoesChamado operacoes = new OperacoesChamadoProxy();
        boolean fechado = operacoes.fechar(chamado, admin);

        assertFalse(fechado);
        assertEquals(EstadoAberto.getInstance(), chamado.getEstado());
    }

    @Test
    void devePermitirAdministradorExcluirChamado() {
        Usuario admin = new Usuario("Darlan Silva", "darlan@empresa.com", Perfil.ADMINISTRADOR);
        Chamado chamado = criarChamadoValido(admin);

        OperacoesChamado operacoes = new OperacoesChamadoProxy();
        assertTrue(operacoes.excluir(chamado, admin));
    }

    @Test
    void deveBarrarOutrosPerfisAoFecharOuExcluirChamado() {
        Usuario solicitante = new Usuario("Ana Costa", "ana@empresa.com", Perfil.ADMINISTRADOR);
        Chamado chamado = criarChamadoValido(solicitante);
        OperacoesChamado operacoes = new OperacoesChamadoProxy();

        for (Perfil perfil : Perfil.values()) {
            if (perfil != Perfil.ADMINISTRADOR) {
                Usuario naoAutorizado = new Usuario("Usuário Comum", "comum@empresa.com", perfil);

                IllegalArgumentException exFechar = assertThrows(
                        IllegalArgumentException.class,
                        () -> operacoes.fechar(chamado, naoAutorizado)
                );
                assertEquals("Usuário não autorizado", exFechar.getMessage());

                IllegalArgumentException exExcluir = assertThrows(
                        IllegalArgumentException.class,
                        () -> operacoes.excluir(chamado, naoAutorizado)
                );
                assertEquals("Usuário não autorizado", exExcluir.getMessage());
            }
        }
    }

    @Test
    void deveBarrarUsuarioNulo() {
        Usuario solicitante = new Usuario("Ana Costa", "ana@empresa.com", Perfil.ADMINISTRADOR);
        Chamado chamado = criarChamadoValido(solicitante);
        OperacoesChamado operacoes = new OperacoesChamadoProxy();

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> operacoes.fechar(chamado, null)
        );
        assertEquals("Usuário não autorizado", ex.getMessage());
    }

    @Test
    void deveLancarExcecaoQuandoParametrosForemNulos() {
        Usuario admin = new Usuario("Darlan Silva", "darlan@empresa.com", Perfil.ADMINISTRADOR);
        OperacoesChamado operacoes = new OperacoesChamadoProxy();

        assertThrows(IllegalArgumentException.class, () -> new OperacoesChamadoProxy(null));
        assertThrows(IllegalArgumentException.class, () -> operacoes.fechar(null, admin));
        assertThrows(IllegalArgumentException.class, () -> operacoes.excluir(null, admin));
    }

}