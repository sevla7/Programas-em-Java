import java.util.Scanner;
public class Tabuada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um valor inteiro: ");
        int num = sc.nextInt();
        int copia;
        System.out.println("Tabuada do " + num);
        for (int i = 1; i <= 10; i++) {
            copia = num * i;
            System.out.println(num + " x " + i +  " = " + copia);
            }
    }
}

