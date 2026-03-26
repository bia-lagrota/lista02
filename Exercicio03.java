package prjLista02;

import java.util.Scanner;

public class Exercicio03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		Scanner receba = new Scanner(System.in);
		int numero;
		
		System.out.println("Digite um numero");
		numero = receba.nextInt();
		if (numero < 100) {
			System.out.println("É menor que 100");
		}else {
			System.out.println("Não é menor que 100");
		}
	}

}
