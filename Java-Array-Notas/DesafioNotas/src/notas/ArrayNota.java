package notas;

import java.util.Scanner;

public class ArrayNota {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Quantas notas você quer informar? ");
        int quantidadeDeNotas = entrada.nextInt();


        double[] notas = new double[quantidadeDeNotas];

        for (int i = 0; i < notas.length; i++) {

            double nota;

            while (true) {
                System.out.println("Digite a nota " + (i + 1) );
                nota = entrada.nextDouble();

                if (nota >= 0 && nota <= 10) {
                    break;
                }

                System.out.println("Valor inválido. A nota deve estar entre 0 e 10.");
            }

            notas[i] = nota;
        }

        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }

        double media = soma / notas.length;
        System.out.printf("A média das notas é: %.2f%n", media);

        entrada.close();
    }
}
