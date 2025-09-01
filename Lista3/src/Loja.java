import java.util.Scanner;
public class Loja {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double valor;
        System.out.println("Informe o valor da compra: ");
        valor = sc.nextDouble();
        double soma = 0;
        float qtde = 0;
        while (valor > 0)
        {
            soma = soma + valor;
            qtde++;
            System.out.println("Informe o valor da compra: ");
            valor = sc.nextDouble();
        }

        double media = 0;
        if (qtde != 0) {
            media = soma / qtde;
        }
        System.out.println("Total de vendas: " + soma);
        System.out.println("Quantidade de clientes:: " + qtde);
        System.out.println("Valor médio gasto por cliente : " + media);
    }
}
