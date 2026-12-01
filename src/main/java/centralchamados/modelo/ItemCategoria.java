package centralchamados.modelo;

public class ItemCategoria extends Categoria {

    public ItemCategoria(String nome) {
        super(nome);
    }

    @Override
    public String getEstrutura() {
        return getNome();
    }

}