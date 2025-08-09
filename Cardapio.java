public class Cardapio {
    String[] itens = {"Hambúrguer", "Pizza", "Refrigerante"};
    double[] precos = {20.0, 35.0, 8.0};

    public void mostrarCardapio(){
        System.out.println("\n--- CARDÁPIO ---");

        for (int i = 0; i < itens.length; i++){
            System.out.println((i + 1) + " - " + itens[i] + " (R$ " + precos[i] + ")");
        }

        System.out.println("0 - Finalizar Pedido");
    }

}
