package catalogo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CriterioTest {

    Produto notebook;
    Produto camiseta;
    Produto tenis;

    @BeforeEach
    public void setUp() {
        notebook = new Produto("Notebook Gamer",  "Eletronicos", 4500.0);
        camiseta = new Produto("Camiseta Branca",  "Vestuario",    89.90);
        tenis    = new Produto("Tenis Esportivo", "Vestuario",   350.0);
    }

    // Criterio simples: nome

    @Test
    public void deveAvaliarCriterioNomeVerdadeiro() {
        Criterio c = new CriterioNome("notebook");
        System.out.println("[INTERPRETER] CriterioNome('notebook') | produto: " + notebook);
        boolean r = c.avaliar(notebook);
        System.out.println("  -> retornou: " + r + " (esperado: true)");
        assertTrue(r);
    }

    @Test
    public void deveAvaliarCriterioNomeFalso() {
        Criterio c = new CriterioNome("notebook");
        System.out.println("[INTERPRETER] CriterioNome('notebook') | produto: " + camiseta);
        boolean r = c.avaliar(camiseta);
        System.out.println("  -> retornou: " + r + " (esperado: false)");
        assertFalse(r);
    }

    // Criterio simples: categoria

    @Test
    public void deveAvaliarCriterioCategoria() {
        Criterio c = new CriterioCategoria("Vestuario");
        System.out.println("[INTERPRETER] CriterioCategoria('Vestuario') | camiseta e tenis");
        System.out.println("  -> camiseta: " + c.avaliar(camiseta) + " | tenis: " + c.avaliar(tenis) + " | notebook: " + c.avaliar(notebook));
        assertTrue(c.avaliar(camiseta));
        assertTrue(c.avaliar(tenis));
        assertFalse(c.avaliar(notebook));
    }

    // Criterio simples: preco

    @Test
    public void deveAvaliarCriterioPreco() {
        Criterio c = new CriterioPreco(400.0);
        System.out.println("[INTERPRETER] CriterioPreco(400.0) | camiseta=89.90, tenis=350.0, notebook=4500.0");
        System.out.println("  -> camiseta: " + c.avaliar(camiseta) + " | tenis: " + c.avaliar(tenis) + " | notebook: " + c.avaliar(notebook));
        assertTrue(c.avaliar(camiseta));
        assertTrue(c.avaliar(tenis));
        assertFalse(c.avaliar(notebook));
    }

    // Composicao AND

    @Test
    public void deveAvaliarCriterioE() {
        Criterio c = new CriterioE(
            new CriterioCategoria("Vestuario"),
            new CriterioPreco(100.0)
        );
        System.out.println("[INTERPRETER] CriterioE(Vestuario AND preco<=100) | camiseta=89.90, tenis=350.0");
        System.out.println("  -> camiseta: " + c.avaliar(camiseta) + " (esperado: true)");
        System.out.println("  -> tenis: "    + c.avaliar(tenis)    + " (esperado: false)");
        assertTrue(c.avaliar(camiseta));
        assertFalse(c.avaliar(tenis));
    }

    // Composicao OR

    @Test
    public void deveAvaliarCriterioOU() {
        Criterio c = new CriterioOU(
            new CriterioNome("tenis"),
            new CriterioCategoria("Eletronicos")
        );
        System.out.println("[INTERPRETER] CriterioOU(nome=tenis OR Eletronicos)");
        System.out.println("  -> notebook: " + c.avaliar(notebook) + " (esperado: true)");
        System.out.println("  -> tenis: "    + c.avaliar(tenis)    + " (esperado: true)");
        System.out.println("  -> camiseta: " + c.avaliar(camiseta) + " (esperado: false)");
        assertTrue(c.avaliar(notebook));
        assertTrue(c.avaliar(tenis));
        assertFalse(c.avaliar(camiseta));
    }

    // Composicao aninhada

    @Test
    public void deveAvaliarCriterioAninhadoEOU() {
        Criterio vestuarioBarato = new CriterioE(
            new CriterioCategoria("Vestuario"),
            new CriterioPreco(100.0)
        );
        Criterio filtro = new CriterioOU(vestuarioBarato, new CriterioCategoria("Eletronicos"));
        System.out.println("[INTERPRETER] (Vestuario AND preco<=100) OR Eletronicos");
        System.out.println("  -> camiseta: " + filtro.avaliar(camiseta) + " (esperado: true)");
        System.out.println("  -> notebook: " + filtro.avaliar(notebook) + " (esperado: true)");
        System.out.println("  -> tenis: "    + filtro.avaliar(tenis)    + " (esperado: false)");
        assertTrue(filtro.avaliar(camiseta));
        assertTrue(filtro.avaliar(notebook));
        assertFalse(filtro.avaliar(tenis));
    }
}
