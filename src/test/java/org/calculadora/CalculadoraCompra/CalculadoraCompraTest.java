package org.calculadora.CalculadoraCompra;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculadoraCompraTest {
    private CalculadoraCompra calculadoraCompra;
    List<Double> valoresItens;

    @BeforeAll
    static void init(){System.out.println("Iniciando teste..."); }

    @BeforeEach
    void setUp(){
        System.out.println("Novo teste");
        valoresItens = Arrays.asList(20.0, 15.0, 30.0);
        calculadoraCompra = new CalculadoraCompra(valoresItens, 0);
    }

    @Test
    void deveCalcularValorTotalSemDesconto(){
        double total = calculadoraCompra.calcularTotal();
        assertEquals(65.0, total);
    }

    @Test
    void deveCalcularValorTotalComDesconto(){
        calculadoraCompra = new CalculadoraCompra(valoresItens, 10.0);
        double total = calculadoraCompra.calcularTotal();
        assertEquals(55.0, total);
    }

    @Test
    void deveLancarExcecaoParaListaVazia(){
        calculadoraCompra = new CalculadoraCompra(Collections.emptyList(), 10.0);
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> calculadoraCompra.calcularTotal());
        assertEquals("A lista está vazia.", exception.getMessage());
    }

    @Test
    void deveLancarExcecaoParaPrecoInvalido(){
        calculadoraCompra = new CalculadoraCompra(Arrays.asList(20.0, -15.0, -30.0), 0);
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> calculadoraCompra.calcularTotal());

        assertEquals("Valor inválido", exception.getMessage());
    }

    @Test
    void deveLancarExcecaoParaDescontoInvalido(){
        calculadoraCompra = new CalculadoraCompra(Arrays.asList(20.0, 15.0, 30.0), -10.0);
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> calculadoraCompra.calcularTotal());
        assertEquals("Desconto inválido", exception.getMessage());
    }
}
