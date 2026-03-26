package prjLista02;

import java.util.Scanner;

public class Exercicio15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		Scanner receba = new Scanner(System.in);
		int numero;
		
		System.out.println("Informe a temperatura");
		numero = receba.nextInt();
		
		if (numero <= 15) {
			System.out.println("Frio");
	  } else if (numero >= 15 && numero <= 25) {
            System.out.println("Agradável");
	  } else if (numero >= 25) {
		    System.out.println("Quente");
	  }
	}
}