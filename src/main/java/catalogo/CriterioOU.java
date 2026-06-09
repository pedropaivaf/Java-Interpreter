package catalogo;

public class CriterioOU implements Criterio {
    private Criterio esquerdo;
    private Criterio direito;

    public CriterioOU(Criterio esquerdo, Criterio direito) {
        this.esquerdo = esquerdo;
        this.direito  = direito;
    }

    @Override
    public boolean avaliar(Produto produto) {
        return esquerdo.avaliar(produto) || direito.avaliar(produto);
    }
}
