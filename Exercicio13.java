package prjLista02;

import java.util.Scanner;

public class Exercicio13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		Scanner receba = new Scanner(System.in);
		int numero;
		
		System.out.println("Digite sua nota");
		numero = receba.nextInt();
		if (numero >= 7) {
			System.out.println("Aprovado");
			numero = receba.nextInt();
	  } else if (numero >= 5 && numero <= 6) {
		  numero = receba.nextInt();
		  System.out.println("Recuperação");
		  numero = receba.nextInt();
	  } else if (numero <= 5) {
		  numero = receba.nextInt();
		  System.out.println("Reprovado");
	  }
	}
}