package centralchamados.modelo;

public abstract class Categoria {

    private final String nome;

    protected Categoria(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome da categoria inválido");
        }
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public abstract String getEstrutura();

}