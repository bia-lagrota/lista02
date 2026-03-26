package prjLista02;

import java.util.Scanner;

public class Exercicio05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		Scanner receba = new Scanner(System.in);
		double numero;
		
		System.out.println("Digite a temperatura");
		numero = receba.nextInt();
		if (numero > 30) {
			System.out.println("É maior que 30");
		}else {
			System.out.println("É menor que 30");
		}
		
	}
}
