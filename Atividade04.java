package exemplo.utilizando.vetor;

import java.util.ArrayList;
import java.util.Scanner;

public class Atividade04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner ler = new Scanner(System.in);

	        // Criação do ArrayList
	        ArrayList<Integer> numeros = new ArrayList<>();

	        boolean todosPositivos = true;

	        // Leitura de 5 números
	        for (int i = 0; i < 5; i++) {
	            System.out.print("Digite o " + (i + 1) + "º número: ");
	            int valor = ler.nextInt();

	            numeros.add(valor);

	            // Verifica se o número é negativo
	            if (valor < 0) {
	                todosPositivos = false;
	            }
	        }

	        // Resultado
	        if (todosPositivos) {
	            System.out.println("\nTodos os números são positivos.");
	        } else {
	            System.out.println("\nNem todos os números são positivos.");
	        }

	        ler.close();
	}

}
