package ejem_Aserciones;

public class Aser_Ejem_02 {

	public static void main(String[] args) {
		int x = 6, y = 2;
		int resultado = dividir(x, y);
		System.out.println(resultado);
	}

	public static int dividir(int a, int b) {
		int resultado = a / b;
		assert resultado >= 0 : "El resultado no puede ser negativo";
		return resultado;
	}
}
