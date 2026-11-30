package centralchamados.modelo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChamadoPrototypeTest {

    @Test
    void deveClonarChamadoComCopiaProfundaSemAlterarOriginal() throws CloneNotSupportedException {
        Usuario solicitanteOriginal = new Usuario("Darlan Silva", "darlan@empresa.com", Perfil.ADMINISTRADOR);
        Usuario atendenteOriginal = new Usuario("Lucas Pereira", "lucas@empresa.com", Perfil.ADMINISTRADOR);

        Chamado chamadoModelo = new ChamadoBuilder()
                .setId(1)
                .setTitulo("Troca de senha")
                .setDescricao("Solicitação padrão de redefinição de senha de rede")
                .setCategoria("Acesso")
                .setPrioridade(Prioridade.BAIXA)
                .setTipo(new TipoRequisicao())
                .setSolicitante(solicitanteOriginal)
                .setAtendente(atendenteOriginal)
                .build();

        Chamado chamadoClonado = chamadoModelo.clone();

        assertNotSame(chamadoModelo, chamadoClonado);
        assertNotSame(chamadoModelo.getSolicitante(), chamadoClonado.getSolicitante());
        assertNotSame(chamadoModelo.getAtendente(), chamadoClonado.getAtendente());

        // Altera dados diretos e objetos aninhados no clone
        chamadoClonado.setId(2);
        chamadoClonado.setTitulo("Troca de senha - Urgente");
        chamadoClonado.setPrioridade(Prioridade.ALTA);
        chamadoClonado.getSolicitante().setNome("Mariana Costa");
        chamadoClonado.getSolicitante().setEmail("mariana@empresa.com");
        chamadoClonado.getAtendente().setNome("Carlos Lima");

        // Garante que o chamado-modelo original permanece intacto
        assertEquals(1, chamadoModelo.getId());
        assertEquals("Troca de senha", chamadoModelo.getTitulo());
        assertEquals(Prioridade.BAIXA, chamadoModelo.getPrioridade());
        assertEquals("Darlan Silva", chamadoModelo.getSolicitante().getNome());
        assertEquals("darlan@empresa.com", chamadoModelo.getSolicitante().getEmail());
        assertEquals("Lucas Pereira", chamadoModelo.getAtendente().getNome());

        // Garante que as alterações foram aplicadas apenas ao clone
        assertEquals(2, chamadoClonado.getId());
        assertEquals("Troca de senha - Urgente", chamadoClonado.getTitulo());
        assertEquals(Prioridade.ALTA, chamadoClonado.getPrioridade());
        assertEquals("Mariana Costa", chamadoClonado.getSolicitante().getNome());
        assertEquals("mariana@empresa.com", chamadoClonado.getSolicitante().getEmail());
        assertEquals("Carlos Lima", chamadoClonado.getAtendente().getNome());
    }

    @Test
    void deveClonarChamadoQuandoSolicitanteEAtendenteForemNulos() throws CloneNotSupportedException {
        Chamado chamadoOriginal = new Chamado();
        chamadoOriginal.setTitulo("Chamado sem usuários");

        Chamado chamadoClonado = chamadoOriginal.clone();

        assertNotSame(chamadoOriginal, chamadoClonado);
        assertEquals("Chamado sem usuários", chamadoClonado.getTitulo());
        assertNull(chamadoClonado.getSolicitante());
        assertNull(chamadoClonado.getAtendente());
    }

}