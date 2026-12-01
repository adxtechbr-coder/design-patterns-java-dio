package br.com.dio;

import br.com.dio.facade.PedidoFacade;
import br.com.dio.singleton.ConfiguracaoSingleton;
import br.com.dio.strategy.FreteExpresso;

public class Main {
    public static void main(String[] args) {
        ConfiguracaoSingleton config = ConfiguracaoSingleton.getInstancia();
        System.out.println("Versao do sistema: " + config.getVersaoSistema());

        PedidoFacade facade = new PedidoFacade(new FreteExpresso());
        String total = facade.finalizarPedido(100.0, "DIO10");
        System.out.println("Total do pedido: " + total);
    }
}