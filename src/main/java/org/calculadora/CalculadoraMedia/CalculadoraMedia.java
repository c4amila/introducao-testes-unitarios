package org.calculadora.CalculadoraMedia;

import java.util.List;

public class CalculadoraMedia {
    List<Double> notas;

    public CalculadoraMedia(List<Double> notas) {
        this.notas = notas;
    }

    public double CalcularMedia(){
        if(notas.isEmpty()){
            throw new IllegalArgumentException("Inválido, a lista está vazia.");
        }

        double soma = 0;
        for (double nota : notas){
            if (nota < 0 || nota > 10){
                throw new IllegalArgumentException("Nota inválida");
            }
            soma += nota;
        }
        return soma / notas.size();
    }
}
