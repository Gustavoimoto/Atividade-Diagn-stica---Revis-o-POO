import java.util.Scanner;

public class ProgramaPrincipal {
    public static void main(String[] args0){
        Scanner sc = new Scanner(System.in);
        Cardapio cardapio = new Cardapio();

        while (true){
            System.out.println("\n1 - Fazer Pedido");
            System.out.println("2 - Sair");
            System.out.print("Escolha: ");
            int opcao = sc.nextInt();

            if(opcao == 2) {
                System.out.print("Programa se encerrando!");
                break;
            }
            if (opcao == 1) {
                Pedido pedido = new Pedido();
                pedido.fazerPedido(sc, cardapio);
            }
        }

        sc.close();
    }
}
