package catalogo;

public class CriterioE implements Criterio {
    private Criterio esquerdo;
    private Criterio direito;

    public CriterioE(Criterio esquerdo, Criterio direito) {
        this.esquerdo = esquerdo;
        this.direito  = direito;
    }

    @Override
    public boolean avaliar(Produto produto) {
        return esquerdo.avaliar(produto) && direito.avaliar(produto);
    }
}
