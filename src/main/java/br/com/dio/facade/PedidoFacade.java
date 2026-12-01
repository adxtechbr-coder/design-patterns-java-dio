package br.com.dio.facade;

import br.com.dio.strategy.Frete;

public class PedidoFacade {
    private final Frete frete;

    public PedidoFacade(Frete frete) {
        this.frete = frete;
    }

    public String finalizarPedido(double valorProduto, String cupom) {
        double valorComDesconto = valorProduto;
        if ("DIO10".equals(cupom)) {
            valorComDesconto = valorProduto * 0.90;
        }
        double valorComFrete = frete.calcular(valorComDesconto);
        return String.format("R$ %.2f", valorComFrete);
    }
}