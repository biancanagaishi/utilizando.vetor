package exemplo.utilizando.vetor;

import java.util.ArrayList;
import java.util.Scanner;

public class Atividade03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ler = new Scanner(System.in);

        // Criação do ArrayList
        ArrayList<Integer> numeros = new ArrayList<>();

        // Leitura dos 5 números
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            int valor = ler.nextInt();

            numeros.add(valor);
        }

        // Exibição dos números pares
        System.out.println("\nNúmeros pares:");

        for (int numero : numeros) {
            if (numero % 2 == 0) {
                System.out.println(numero);
            }
        }

        ler.close();
	}

}
