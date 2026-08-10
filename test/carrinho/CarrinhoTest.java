package carrinho;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import produto.Produto;
import produto.ProdutoNaoEncontradoException;

public class CarrinhoTest {

private Carrinho carrinho;

@BeforeEach
public void setup() {
    carrinho = new Carrinho();
}


// TEySTES DE ADIÇÃO DE ITENS

@Test
public void adicionarUmItemAoCarrinho() {
    Produto produto = new Produto();

    carrinho.addItem(produto);

    assertEquals(1, carrinho.getQtdeItems());
}

@Test
public void adicionarVariosItensAoCarrinho() {
    Produto produto1 = new Produto();
    Produto produto2 = new Produto();
    Produto produto3 = new Produto();

    carrinho.addItem(produto1);
    carrinho.addItem(produto2);
    carrinho.addItem(produto3);

    assertEquals(3, carrinho.getQtdeItems());
}


//TESTES DE QUANTIDADE DE ITENS

@Test
public void retornarZeroQuandoCarrinhoEstiverVazio() {
    assertEquals(0, carrinho.getQtdeItems());
}


// TESTES DE REMOÇÃO DE ITENs

@Test
public void removerItemExistenteDoCarrinho()
        throws ProdutoNaoEncontradoException {

    Produto produto = new Produto();

    carrinho.addItem(produto);
    carrinho.removeItem(produto);

    assertEquals(0, carrinho.getQtdeItems());
}

@Test
public void lancarExcecaoAoRemoverProdutoNaoExistente() {
    Produto produto = new Produto();

    assertThrows(
        ProdutoNaoEncontradoException.class,
        () -> carrinho.removeItem(produto)
    );
}


// TESTES DE ESVAZIAR CARRINHO

@Test
public void esvaziarCarrinho() {
    Produto produto1 = new Produto();
    Produto produto2 = new Produto();

    carrinho.addItem(produto1);
    carrinho.addItem(produto2);

    carrinho.esvazia();

    assertEquals(0, carrinho.getQtdeItems());
}


// TESTES DE VALOR TOTAL

@Test
public void retornarZeroQuandoCarrinhoEstiverVazio() {
    assertEquals(0.0, carrinho.getValorTotal());
}

@Test
public void calcularValorTotalDeUmProduto() {
    Produto produto = new Produto();

    produto.setPreco(10.0);

    carrinho.addItem(produto);

    assertEquals(10.0, carrinho.getValorTotal());
}

@Test
public void calcularValorTotalDeVariosProdutos() {
    Produto produto1 = new Produto();
    Produto produto2 = new Produto();
    Produto produto3 = new Produto();

    produto1.setPreco(10.0);
    produto2.setPreco(20.0);
    produto3.setPreco(30.0);

    carrinho.addItem(produto1);
    carrinho.addItem(produto2);
    carrinho.addItem(produto3);

    assertEquals(60.0, carrinho.getValorTotal());
}

@Test
public void atualizarValorTotalAposRemoverProduto()
        throws ProdutoNaoEncontradoException {

    Produto produto1 = new Produto();
    Produto produto2 = new Produto();

    produto1.setPreco(10.0);
    produto2.setPreco(20.0);

    carrinho.addItem(produto1);
    carrinho.addItem(produto2);

    carrinho.removeItem(produto1);

    assertEquals(20.0, carrinho.getValorTotal());
}

}