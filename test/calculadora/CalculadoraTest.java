package calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {

private Calculadora calculadora;

@BeforeEach
public void setup() {
    calculadora = new Calculadora();
}

//TESTES DE SOMA

@Test
public void somarDoisNumerosPositivos() {
    assertEquals(5, calculadora.soma(2, 3));
}

@Test
public void somarNumeroPositivoENegativo() {
    assertEquals(2, calculadora.soma(5, -3));
}

@Test
public void somarComZero() {
    assertEquals(10, calculadora.soma(10, 0));
}


// TESTES DE SUBTRAÇÃO

@Test
public void subtrairDoisNumeros() {
    assertEquals(2, calculadora.subtracao(5, 3));
}

@Test
public void retornarResultadoNegativoNaSubtracao() {
    assertEquals(-2, calculadora.subtracao(3, 5));
}

@Test
public void subtrairZero() {
    assertEquals(10, calculadora.subtracao(10, 0));
}


//TESTES DE MULTIPLICAÇÃO 

@Test
public void multiplicarDoisNumerosPositivos() {
    assertEquals(12, calculadora.multiplicacao(3, 4));
}

@Test
public void multiplicarNumeroNegativo() {
    assertEquals(-12, calculadora.multiplicacao(-3, 4));
}

@Test
public void multiplicarPorZero() {
    assertEquals(0, calculadora.multiplicacao(10, 0));
}


// TESTES DE DIVISÃO

@Test
public void dividirDoisNumeros() {
    assertEquals(5, calculadora.divisao(10, 2));
}

@Test
public void realizarDivisaoInteira() {
    assertEquals(3, calculadora.divisao(10, 3));
}

@Test
public void lancarExcecaoAoDividirPorZero() {
    assertThrows(
        ArithmeticException.class,
        () -> calculadora.divisao(10, 0)
    );
}


// TESTES DE SOMATÓRIA

@Test
public void calcularSomatoriaDeNumeroPositivo() {
    // 0 + 1 + 2 + 3 + 4 + 5 = 15
    assertEquals(15, calculadora.somatoria(5));
}

@Test
public void retornarZeroNaSomatoriaDeZero() {
    assertEquals(0, calculadora.somatoria(0));
}

@Test
public void retornarZeroNaSomatoriaDeNumeroNegativo() {
    assertEquals(0, calculadora.somatoria(-5));
}


//TESTES DE ehPositivo
@Test
public void retornarTrueParaNumeroPositivo() {
    assertTrue(calculadora.ehPositivo(10));
}

@Test
public void retornarTrueParaZero() {
    assertTrue(calculadora.ehPositivo(0));
}

@Test
public void retornarFalseParaNumeroNegativo() {
    assertFalse(calculadora.ehPositivo(-10));
}


// tESTES DE COMPARAÇÃO 
@Test
public void retornarZeroQuandoNumerosForemIguais() {
    assertEquals(0, calculadora.compara(5, 5));
}

@Test
public void retornarUmQuandoPrimeiroNumeroForMaior() {
    assertEquals(1, calculadora.compara(10, 5));
}

@Test
public void retornarMenosUmQuandoPrimeiroNumeroForMenor() {
    assertEquals(-1, calculadora.compara(5, 10));
}

}