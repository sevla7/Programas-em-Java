import java.util.Scanner;

public class CaixaSupermercado {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite o nome do produto: ");
        String produto = entrada.next();
        System.out.println("Indique a quantidade: ");
        int qtde = entrada.nextInt();
        System.out.println("Informe o preço unitário: ");
        float precoUnit = entrada.nextFloat();
        System.out.println("Forma de pagamento: ");
        System.out.println("Pix (1) | Cartão (2) | Boleto (3)");
        int pagamento = entrada.nextInt();

        float subtotal = qtde * precoUnit;
        double total = 0;
        double ajuste = 0;

        if (subtotal >= 100 && subtotal < 300) {
            total = subtotal * 0.95;
        }

        else if (subtotal >= 300) {
            total = subtotal * 0.9;
        }


        if (pagamento == 1) {
            ajuste = total * 0.98;
        }

        else if (pagamento == 2)
        {
            ajuste = total * 1.015;
        }

        double desconto =  (1-(total/subtotal)) * 100;
        double conta = (ajuste/total);

        System.out.println("\nProduto:  " + produto + "\nQuantidade: " + qtde + "\nSubtotal: " +
                subtotal + "\nDesconto aplicado: " + desconto + "\nForma de pagamento: " + pagamento
                + "\nAjuste: " + conta + "\nTotal final: " + ajuste);

    }
}


