package catalogo;

public class CriterioPreco implements Criterio {
    private double precoMaximo;

    public CriterioPreco(double precoMaximo) { this.precoMaximo = precoMaximo; }

    @Override
    public boolean avaliar(Produto produto) {
        return produto.getPreco() <= precoMaximo;
    }
}
