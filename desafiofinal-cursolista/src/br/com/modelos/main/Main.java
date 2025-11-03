package br.com.modelos.main;

import br.com.modelos.modos.CartaoCredito;
import br.com.modelos.modos.Compra;

import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Informe o limite do Cartão: ");
        double limite = leitura.nextDouble();
        CartaoCredito cartao = new CartaoCredito(limite);

        int sair = 1;
        while (sair != 0){
            System.out.println("Informe a Descrição da Compra: ");
            String descricao = leitura.next();

            System.out.println("Informe o Valor da Compra: ");
            double valor = leitura.nextDouble();

            Compra compra = new Compra(descricao,valor);
            boolean compraRealizada = cartao.lancaCompra(compra);
            if(compraRealizada){
                System.out.println("Compra realizada com sucesso!");
                System.out.println("Digite 0 para SAIR ou 1 para CONTINUAR: ");
                sair = leitura.nextInt();
            }else {
                System.out.println("-------------------------------------------");
                System.out.println("Saldo Insuficiente!");
                System.out.println("-------------------------------------------");
                sair = 0;
            }
        }
        System.out.println("-------------------------------------------");
        System.out.println("Compras Realizadas: ");
        Collections.sort(cartao.getCompras());
        for(Compra c : cartao.getCompras()){
            System.out.println(c.getDescricao() + " - " + c.getValor());
        }
        System.out.println("-------------------------------------------");
        System.out.println("\n Saldo do Cartão: " + cartao.getSaldo());
    }
}
