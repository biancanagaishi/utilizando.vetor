package exemplo.utilizando.vetor;

import java.util.Scanner;

public class Atividade01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ler = new Scanner(System.in);

        // Criação do vetor com 5 posições
        int[] numeros = new int[5];

        int soma = 0;

        // Entrada dos valores
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º valor: ");
            numeros[i] = ler.nextInt();

            // Soma dos valores
            soma = soma + numeros[i];
        }

        // Verifica se a soma é maior que 30
        if (soma > 30) {
            System.out.println("\nA soma dos valores é: " + soma);
        } else {
            System.out.println("\nA soma não é maior que 30.");
        }

        ler.close();
	}

}
