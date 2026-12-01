package br.com.dio.strategy;

public class FreteExpresso implements Frete {
    @Override
    public double calcular(double valor) {
        return valor * 1.20;
    }
}