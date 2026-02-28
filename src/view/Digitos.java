package view;

import controller.digitosController;
import java.util.Scanner;

public class Digitos {

	public static void main(String[] args) {
		digitosController dc = new digitosController();
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Insira um número inteiro:");
		int n = ler.nextInt();
		
		int resultado = dc.qtdDigitos(n);
		System.out.println("A quantidade de dígitos no número inserido é: " + resultado);
		
		ler.close();
	}
}
