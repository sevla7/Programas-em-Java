import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Clínica {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite o nome do paciente: ");
        String paciente = entrada.next();
        System.out.println("Digite o peso (kg): ");
        float peso = entrada.nextFloat();
        System.out.println("Digite a altura (m): ");
        float altura = entrada.nextFloat();

        float IMC = peso/(altura*altura);
        String Classificacao = "";
        if (IMC < 18.5) {
            Classificacao = "Abaixo do peso";
        }
        else if (IMC >= 18.5 && IMC < 25) {
            Classificacao = "Peso normal";
        }

        else if (IMC >= 25 && IMC< 30) {
            Classificacao = "Sobrepeso";
        }

        else if (IMC >= 30) {
            Classificacao = "Obesidade";
        }

        else {
            System.out.println("Digite um número válido!");
            System.exit(0);
        }

        System.out.println("Paciente " + paciente + " tem IMC = " + IMC + " e está " +
                "classificado como: " + Classificacao);

    }
}