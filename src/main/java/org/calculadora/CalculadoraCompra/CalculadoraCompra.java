package org.calculadora.CalculadoraCompra;

import java.util.List;

public class CalculadoraCompra {
    private List<Double> valoresItens;
    private double desconto;

    public CalculadoraCompra(List<Double> valoresItens, double desconto) {
        this.valoresItens = valoresItens;
        this.desconto = desconto;
    }

    public double calcularTotal(){
        if(valoresItens.isEmpty()){
            throw new IllegalArgumentException("A lista está vazia.");
        }

        double soma = 0;
        for(double valor : valoresItens){
            if (valor < 0){
                throw new IllegalArgumentException("Valor inválido");
            }
            soma += valor;
        }

        if (desconto < 0){
            throw new IllegalArgumentException("Desconto inválido");
        }else{
            soma -= desconto;
        }
        return soma;
    }

}
