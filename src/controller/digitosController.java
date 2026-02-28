package controller;

public class digitosController {

	public digitosController() {
		super();
	}
	
	public int qtdDigitos(int n) {
//		Condição de parada
		if (n < 10) {
			return 1;
		} else {
			return 1 + qtdDigitos(n / 10); // Chamada da recursiva
		}
	}
}
