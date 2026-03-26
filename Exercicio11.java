package prjLista02;

import java.util.Scanner;

public class Exercicio11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		Scanner receba = new Scanner(System.in); 
		int numero;
		
		numero = receba.nextInt();
		if (numero <= 10) {
			System.out.println("Pequeno");
		} else if (numero >= 10 && numero <= 50) {
			System.out.println("Médio");
		}else if (numero <= 50) {
			System.out.println("Grande");
		}
		
	}
}
