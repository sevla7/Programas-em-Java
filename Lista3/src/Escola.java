import java.util.Scanner;

public class Escola {
    public static void main(String[] args) {

        int cont = 1;
        float nota;
        Scanner sc = new Scanner(System.in);
        float soma = 0;
        while (cont <=5)
        {
            System.out.println("Informe a nota " + cont + ": ");
            nota = sc.nextFloat();
            soma += nota;
            cont++;
        }

        float media = soma / 5;
        System.out.println("Média: " + media);
    }
}