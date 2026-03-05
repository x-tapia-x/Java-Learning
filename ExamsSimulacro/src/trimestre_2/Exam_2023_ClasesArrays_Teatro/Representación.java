package trimestre_2.Exam_2023_ClasesArrays_Teatro;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class Representación {
	private String cod;
	private String titulo;
	LocalDate fecha;
	int contVIP, contNormales;

	private static final int EntradasVIP = 15, EntradasNormales = 25;
	// static final int EntradasVIP = 7, EntradasNormales = 5;
	private static final double costeVIP = 20, costeNormal = 14;
	private static double totalRecaudado;
	char[][] butacas = new char[8][5];

	public Representación() {

	}

	
	public Representación(String titulo, LocalDate fecha) {
		this.titulo = titulo;
		this.fecha = fecha;
		this.cod = crearCodigo(titulo, fecha);

		for (int i = 0; i < butacas.length; i++) {
			Arrays.fill(butacas[i], 'D');
		}
	}

	private String crearCodigo(String titulo, LocalDate fecha) {
		String c = titulo.substring(0, 3).toUpperCase();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMdd");
		c += "-" + fecha.format(formatter);
		return c;
	}

	public double comprarEntradas(int eVIP, int eNormal) {
		if (contVIP + eVIP > EntradasVIP)
			return 0;
		if (contNormales + eNormal > EntradasNormales)
			return 0;
		contVIP += eVIP;
		contNormales += eNormal;
		double precio = costeNormal * eNormal + costeVIP * eVIP;
		totalRecaudado += precio;
		return precio;
	}

	public void mostrarButacas() {
		for (int i = 0; i < butacas.length; i++) {
			for (int j = 0; j < butacas[i].length; j++) {
				System.out.print(" |" + butacas[i][j] + "| ");
			}
			System.out.println();
		}
	}

	public boolean elegirButaca(int fila, int columna) {
		if (butacas[fila][columna] == 'O') {
			return false;
		}
		butacas[fila][columna] = 'O';
		return true;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getCod() {
		return cod;
	}

	public boolean entradasLibres() {
		if (contVIP >= EntradasVIP && contNormales >= EntradasNormales)
			return false;
		return true;
	}

	public static double getTotalRecaudado() {
		return totalRecaudado;
	}

	@Override
	public String toString() {
		return "Representación [cod=" + cod + ", titulo=" + titulo + ", fecha=" + fecha + ", contVIP=" + contVIP
				+ ", contNormales=" + contNormales + "]";
	}

}
