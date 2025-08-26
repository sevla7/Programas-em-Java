import java.util.Scanner;

public class NúmeroPrimo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um valor inteiro: ");
        int num = sc.nextInt();
        int acm = 0;
        switch (num)
        {
            case 0: System.out.println("O número " + num + " não é primo ");
            System.exit(0);

            case 1: System.out.println("O número " + num + " não é primo ");
            System.exit(0);
        }
        for (int i = 1; i <= num; i++) {
            if (num % i == 0){
                acm++;
            }
        }
        if(acm > 2) {
            System.out.println("O número " + num + " não é primo ");
        }

        else {
            System.out.println("O número " + num + " é primo ");
        }
    }
}

