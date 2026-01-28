package trimestre_2.Exam_2023_ClasesArrays_Teatro;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Representación {
	private String cod;
	private String titulo;
	LocalDate fecha;
	int contVIP, contNormales;

	// static final int EntradasVIP = 15, EntradasNormales = 25;
	static final int EntradasVIP = 7, EntradasNormales = 5;
	static final double costeVIP = 20, costeNormal = 14;
	static double totalRecaudado;

	public Representación() {

	}

	public Representación(String titulo, LocalDate fecha) {
		this.titulo = titulo;
		this.fecha = fecha;
		this.cod = crearCodigo(titulo, fecha);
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
		// aqui se debeia poner lo de la matriz CREO

		contVIP += eVIP;
		contNormales += eNormal;
		double precio = costeNormal * eNormal + costeVIP * eVIP;
		totalRecaudado += precio;
		return precio;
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
