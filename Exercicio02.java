package prjLista02;

import java.util.Scanner;

public class Exercicio02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner receba = new Scanner(System.in);
		double numero;
		
		System.out.println("Digite um número: ");
		numero = receba.nextInt();
		if (numero == 0) {
			System.out.println("É igual a 0");
		}else {
			System.out.println("Não é 0");
		}
		
		
	}
}