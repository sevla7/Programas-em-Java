import java.util.Scanner;
import java.text.DecimalFormat;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite o nome do aluno: ");
        String aluno = entrada.next();
        System.out.println("Indique a nota 1: ");
        float nota1 = entrada.nextFloat();
        System.out.println("Informe a o peso da nota 1: ");
        float peso1 = entrada.nextFloat();
        System.out.println("Indique a nota 2: ");
        float nota2 = entrada.nextFloat();
        System.out.println("Informe a o peso da nota 2: ");
        float peso2 = entrada.nextFloat();
        System.out.println("Indique a nota 3: ");
        float nota3 = entrada.nextFloat();
        System.out.println("Informe a o peso da nota 3: ");
        float peso3 = entrada.nextFloat();

        float mediaPond = (nota1 * peso1 + nota2 * peso2 + nota3 * peso3) / (peso1 + peso2 + peso3);
        String situacao;
        float notaExame = 0;

        if (mediaPond >= 7f) {
            situacao = "Aprovado";
        } else if (mediaPond >= 4f && mediaPond < 7f) {
            situacao = "Exame";
            System.out.println("\n\nSituação do Aluno: : " + situacao);
            // (mediaPond + notaexame) / 2 >= 5
            notaExame = 10 - mediaPond;
        } else {
            situacao = "Reprovado";
        }

        System.out.println("\nBoletim: \nNome do Aluno: " + aluno + "\nMédia: " +
                mediaPond + "\nSituação: " + situacao);

        if (situacao.equals("Exame")) {
            System.out.println("Nota mínima no exame: " + notaExame);
        }

    }
}
