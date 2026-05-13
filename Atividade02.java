package exemplo.utilizando.vetor;

import java.util.ArrayList;
import java.util.Scanner;

public class Atividade02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner ler = new Scanner(System.in);

	        // Criação do ArrayList
	        ArrayList<Integer> numeros = new ArrayList<>();

	        int soma = 0;

	        // Leitura dos 5 números
	        for (int i = 0; i < 5; i++) {
	            System.out.print("Digite o " + (i + 1) + "º número: ");
	            int valor = ler.nextInt();

	            numeros.add(valor);

	            soma = soma + valor;
	        }

	        // Exibe os números armazenados
	        System.out.println("\nNúmeros no ArrayList: " + numeros);

	        // Exibe a soma
	        System.out.println("Soma de todos os números: " + soma);

	        ler.close();
	}

}
