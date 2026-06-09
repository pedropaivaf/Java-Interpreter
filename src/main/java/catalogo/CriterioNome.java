package catalogo;

public class CriterioNome implements Criterio {
    private String palavra;

    public CriterioNome(String palavra) { this.palavra = palavra.toLowerCase(); }

    @Override
    public boolean avaliar(Produto produto) {
        return produto.getNome().toLowerCase().contains(palavra);
    }
}
