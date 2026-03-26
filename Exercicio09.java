package prjLista02;

import java.util.Scanner;

public class Exercicio09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		Scanner receba = new Scanner(System.in);
		int num1;
		int num2;
		
		System.out.println("Digite um numero ");
		num1 = receba.nextInt (); 
		System.out.println("Digite outro numero ");
		num2 = receba.nextInt ();
		
		if (num1 > num2) {
		System.out.println("O numero maior é " + num1);
	}else {
		System.out.println("O numero menor é " + num2);
	
	}
	}
}
