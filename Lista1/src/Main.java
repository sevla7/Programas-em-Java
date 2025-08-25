import java.util.Scanner;

public class Main {
    // definição da função main, executada quabdo executa um programa
    public static void main(String[] args) {

        char letra = 'A';
        int idade = 24;
        float nota = 6.5f;
        boolean resposta = true;
        String nome = "Miguel";
        System.out.println("Letra: " + letra + " \nNota: " + nota +
                " \nIdade: " + idade + "\nResposta: " + resposta);

        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite uma nota: ");
        float nota1 = entrada.nextFloat();
        System.out.println("Digite uma outra nota: ");
        float nota2 = entrada.nextFloat();
        System.out.println("Digite um nome: ");
        String aluno = entrada.next();

        float total = nota1 + nota2;
        float media = total / 2;
        System.out.println("A soma das notas é: " + total);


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