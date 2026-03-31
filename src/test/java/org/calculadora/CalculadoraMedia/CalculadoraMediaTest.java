package org.calculadora.CalculadoraMedia;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculadoraMediaTest {
    private CalculadoraMedia calculadoraMedia;
    private List<Double> notas;

    @BeforeAll
    static void init(){System.out.println("Iniciando testes da Calculadora de Média...");}

    @BeforeEach
    void setUp(){
        System.out.println("Novo teste");
        notas = Arrays.asList(7.0, 8.0, 9.0);
        calculadoraMedia = new CalculadoraMedia(notas);
    }

    @Test
    void deveCalcularMediaCorretamente(){
        double media = calculadoraMedia.CalcularMedia();
        assertEquals(8.0, media);
    }

    @Test
    void deveLancarExcecaoParaListaVazia(){
        calculadoraMedia = new CalculadoraMedia(Collections.emptyList());

        assertThrows(IllegalArgumentException.class, () -> calculadoraMedia.CalcularMedia());
    }

    @Test
    void deveLancarExcecaoParaNotaMenorQueZero(){
        calculadoraMedia = new CalculadoraMedia(Arrays.asList(7.0, -8.0, 9.0));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> calculadoraMedia.CalcularMedia());
        assertEquals("Nota inválida", exception.getMessage());
    }

    @Test
    void deveLancarExcecaoParaNotaMaiorQueDez(){
        calculadoraMedia = new CalculadoraMedia(Arrays.asList(7.0, 8.0, 12.0));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> calculadoraMedia.CalcularMedia());
        assertEquals("Nota inválida", exception.getMessage());
    }
}
