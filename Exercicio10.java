package prjLista02;

import java.util.Scanner;

public class Exercicio10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		Scanner receba = new Scanner(System.in);
		int numero;
		
		System.out.println("Digite sua nota");
		numero = receba.nextInt ();
		if (numero < 7) {
			System.out.println("Você foi REPROVADO");
		}else {
			System.out.println("Você foi APROVADO");
			
		}
	}
}
