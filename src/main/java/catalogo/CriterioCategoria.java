package catalogo;

public class CriterioCategoria implements Criterio {
    private String categoria;

    public CriterioCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public boolean avaliar(Produto produto) {
        return produto.getCategoria().equalsIgnoreCase(categoria);
    }
}
