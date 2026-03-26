package prjLista02;

import java.util.Scanner;

public class Exercicio12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		Scanner receba = new Scanner(System.in);
		int numero;
		
		System.out.println("Digite sua idade");
		numero = receba.nextInt();
		if (numero <= 12) {
			System.out.println("Criança");
			numero = receba.nextInt();
	  } else if (numero >= 13 && numero <= 17) {
		  numero = receba.nextInt();
		  System.out.println("Adolescente");
		  numero = receba.nextInt();
	  } else if (numero >= 18) {
		  numero = receba.nextInt();
		  System.out.println("Adulto");
	  }
	}
}
