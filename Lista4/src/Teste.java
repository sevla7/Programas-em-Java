import java.util.Scanner;

public class Teste {
    public static void main(String[] args) {
        Scanner sca = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int num = sca.nextInt();
        int soma;
        if (num % 2 == 0){
            soma = ((2 + num)/2)*(num/2);
            System.out.println("Soma dos números pares: " + soma);
        }
        else {
            soma = (2 + (num - 1))/2*((num - 1)/2);
            System.out.println("Soma dos números pares: " + soma);
        }
    }
}


