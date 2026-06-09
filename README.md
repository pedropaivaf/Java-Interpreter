# Filtro de Produtos por Critérios

Sistema que combina critérios de busca de forma flexível para filtrar produtos de um catálogo.

## Domínio

Um e-commerce precisa filtrar produtos por nome, categoria e preço. As regras podem ser combinadas: "vestuário E preço até R$100" ou "eletrônicos OU tênis". Cada combinação nova não deve exigir mudança no código dos produtos.

## Padrão aplicado

**Interpreter** — a interface `Criterio` define `avaliar(Produto)`. Critérios terminais (`CriterioNome`, `CriterioCategoria`, `CriterioPreco`) avaliam uma condição simples. Critérios compostos (`CriterioE`, `CriterioOU`) combinam dois critérios usando AND/OR, formando uma árvore de expressões que pode ser aninhada livremente.

## Como rodar

```bash
cd Java-Interpreter
mvn test
```

7 testes passando.

## Diagrama de classes

![Diagrama de Classes](DiagramaDeClasses.png)
