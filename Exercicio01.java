package prjLista02;

import java.util.Scanner;

public class Exercicio01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner receba = new Scanner(System.in);
		int numero;
		System.out.println("Digite um número: ");
		numero = receba.nextInt();

		if (numero > 20) {
			System.out.println("É maior que 20");
		} else {
			System.out.println("Não é maior que 20");
		}
	}
}
