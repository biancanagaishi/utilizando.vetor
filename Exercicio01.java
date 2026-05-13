package exemplo.utilizando.vetor;

import java.util.Scanner;

public class Exercicio01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ler = new Scanner(System.in);

        // Criação do vetor para armazenar 5 nomes
        String[] nomes = new String[5];

        // Entrada de dados
        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º nome: ");
            nomes[i] = ler.nextLine();
        }

        // Exibição dos valores armazenados no vetor
        System.out.println("\nNomes armazenados no vetor:");

        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }

        ler.close();
	}

}
