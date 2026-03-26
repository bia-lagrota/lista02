package prjLista02;

import java.util.Scanner;

public class Exercicio04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		Scanner receba = new Scanner(System.in);
		int numero;
		
		System.out.println("Digite um numero");
		numero = receba.nextInt();
		if (numero >= 60) {
		   System.out.println("É maior que 60");
	  }else {
		   System.out.println("É menor que 60");
	  
	  }
	}

}
