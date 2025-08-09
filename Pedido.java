import java.util.Scanner;

public class Pedido {
    String cliente;
    double total = 0;

    public void fazerPedido(Scanner sc, Cardapio cardapio){
        System.out.print("Digite o nome do cliente: ");
        sc.nextLine();
        cliente = sc.nextLine();

        while (true){
            cardapio.mostrarCardapio();
            System.out.print("Escolha: ");
            int escolha = sc.nextInt();

            if (escolha == 0) break;

            if (escolha >=1 && escolha <= cardapio.itens.length){
                total += cardapio.precos[escolha - 1];
            }else {
                System.out.println("Opção inválida.");
            }
        }

        mostrarNota(sc);
    }

    public void mostrarNota(Scanner sc){
        double taxa = total*0.10;
        double valorFinal = total+taxa;

        System.out.println("\n--- NOTA FISCAL ---");
        System.out.println("Cliente: " + cliente);
        System.out.println("Total sem taxa: R$ " + total);
        System.out.println("Taxa de serviço (10%): R$ " + taxa);
        System.out.println("Total a pagar: R$ " + valorFinal);
        System.out.print("Valor recebido: R$ ");
        double recebido = sc.nextDouble();
        System.out.println("Troco: R$ " + (recebido - valorFinal));
    }

}
