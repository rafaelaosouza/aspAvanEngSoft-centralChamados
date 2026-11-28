package centralchamados.acesso;

import java.time.LocalTime;

public class Configuracao {

    private Configuracao() {};
    private static Configuracao instance = new Configuracao();
    public static Configuracao getInstance() {
        return instance;
    }

    private String nomeEmpresa = "Central de Chamados";
    private String emailRemetente = "suporte@centralchamados.com";
    private LocalTime inicioAtendimento = LocalTime.of(8, 0);
    private LocalTime fimAtendimento = LocalTime.of(18, 0);

    public String getNomeEmpresa() {
        return nomeEmpresa;
    }

    public void setNomeEmpresa(String nomeEmpresa) {
        this.nomeEmpresa = nomeEmpresa;
    }

    public String getEmailRemetente() {
        return emailRemetente;
    }

    public void setEmailRemetente(String emailRemetente) {
        this.emailRemetente = emailRemetente;
    }

    public LocalTime getInicioAtendimento() {
        return inicioAtendimento;
    }

    public void setInicioAtendimento(LocalTime inicioAtendimento) {
        this.inicioAtendimento = inicioAtendimento;
    }

    public LocalTime getFimAtendimento() {
        return fimAtendimento;
    }

    public void setFimAtendimento(LocalTime fimAtendimento) {
        this.fimAtendimento = fimAtendimento;
    }

    public boolean estaNoHorarioDeAtendimento(LocalTime horario) {
        return !horario.isBefore(inicioAtendimento) && horario.isBefore(fimAtendimento);
    }
}
