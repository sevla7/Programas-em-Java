import java.util.Scanner;
public class Empresa {
    public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);

     System.out.println("Digite seu nome: ");
     String func = entrada.next();

     System.out.println("Digite suas horas trabalhadas: ");
     Float horas = entrada.nextFloat();

     System.out.println("Digite o valor da hora: ");
     Float valor = entrada.nextFloat();

     float salario = valor * horas;

     System.out.println("O funcionário " + func + " trabalhou " + horas +
            " e receberá R$" + salario);

    }
}
