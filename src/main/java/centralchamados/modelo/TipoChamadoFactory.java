package centralchamados.modelo;

public class TipoChamadoFactory {
    @SuppressWarnings("unchecked")
    public static TipoChamado obter(String tipo) {
        String path = "centralchamados.modelo.Tipo" + tipo;
        Class<TipoChamado> classe = null;
        Object instancia = null;
        try {
            classe = (Class<TipoChamado>) Class.forName(path);
            instancia = classe.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new IllegalArgumentException("Tipo de chamado inválido: " + tipo);
        }
        return (TipoChamado) instancia;
    }
}
