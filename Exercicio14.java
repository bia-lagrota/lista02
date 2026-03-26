package prjLista02;

import java.util.Scanner;

public class Exercicio14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		Scanner receba = new Scanner(System.in);
		int numero;
		
		numero = receba.nextInt();
		if (numero < 0) {
			System.out.println("Negativo");
		}else {
			System.out.println("Positivo");
		}
	}
}
