package exemplo.utilizando.vetor;

import java.util.Scanner;

public class Vet01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a[] = new int[5];

Scanner ler = new Scanner (System.in);

for (int i =0; i<5; i++) { 
	System.out.println("Informe um valor " + i+ "..:");
	a[i]= ler.nextInt();
}
for (int i =0; i<5; i++); {
int i = 0;
System.out.println(a[i]);
	
}
ler.close(); 
	}

}
