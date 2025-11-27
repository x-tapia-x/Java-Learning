package Debugger;

public class EjercicioDebuggerP6 {
	public static void main(String[] args) {
		int limite = 10;
		int contadorPrimos = 0;

		System.out.println("Iniciando la búsqueda de números primos hasta " + limite);
		for (int i = 1; i <= limite; i++) {
			boolean esPrimo;
			if (i == 1) {
				esPrimo = false;
			} else {
				esPrimo = true;
				for (int j = 2; j < i; j++) {
					if (i % j == 0) {
						esPrimo = false;
						break;
					}
				}
				if (esPrimo) {
					contadorPrimos++;
				}
			}
		}
		System.out.println("Resultado Final: Se encontraron " + contadorPrimos + " números primos.");
	}
}
