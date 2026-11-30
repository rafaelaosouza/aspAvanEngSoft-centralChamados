package centralchamados.modelo;

public class Usuario implements Cloneable {

    private String nome;
    private String email;
    private Perfil perfil;

    public Usuario(String nome, String email, Perfil perfil) {
        this.nome = nome;
        this.email = email;
        this.perfil = perfil;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    @Override
    public Usuario clone() throws CloneNotSupportedException {
        return (Usuario) super.clone();
    }
}
