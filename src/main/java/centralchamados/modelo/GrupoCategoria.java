package centralchamados.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GrupoCategoria extends Categoria {

    private final List<Categoria> categorias;

    public GrupoCategoria(String nome) {
        super(nome);
        this.categorias = new ArrayList<>();
    }

    public void adicionar(Categoria categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("Categoria obrigatória");
        }
        categorias.add(categoria);
    }

    public void remover(Categoria categoria) {
        categorias.remove(categoria);
    }

    public List<Categoria> getCategorias() {
        return Collections.unmodifiableList(categorias);
    }

    @Override
    public String getEstrutura() {
        StringBuilder sb = new StringBuilder(getNome());
        for (Categoria categoria : categorias) {
            String subEstrutura = categoria.getEstrutura().replace("\n", "\n  ");
            sb.append("\n  - ").append(subEstrutura);
        }
        return sb.toString();
    }

}