package prjLista02;

import java.util.Scanner;

public class Exercicio08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		Scanner receba = new Scanner(System.in);
		int numero;
		
		System.out.println("Digite um numero: ");
		numero = receba.nextInt ();
		if (numero > 0) {
			System.out.println("É negativo");
	}else {
		System.out.println("É positivo");
	}
		
		
	}
}
