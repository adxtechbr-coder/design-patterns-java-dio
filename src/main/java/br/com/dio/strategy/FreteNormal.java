package br.com.dio.strategy;

public class FreteNormal implements Frete {
    @Override
    public double calcular(double valor) {
        return valor * 1.05;
    }
}