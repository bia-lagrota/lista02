package prjLista02;

import java.util.Scanner;

public class Exercicio07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		Scanner receba = new Scanner(System.in);
		int numero;
		
		System.out.println("Informe sua idade");
		numero = receba.nextInt ();
		if (numero >= 18) {
			System.out.println("Você está liberado");
		}else {
			System.out.println("Sinto muito, apenas acompanhado.");
		}
	}

}
