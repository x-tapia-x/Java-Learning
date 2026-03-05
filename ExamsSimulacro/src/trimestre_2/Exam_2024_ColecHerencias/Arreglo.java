package trimestre_2.Exam_2024_ColecHerencias;

import java.time.LocalDate;

public class Arreglo {
	private int numArreglo;
	private String codEmpleado;
	private double importe;
	private boolean finalizado;

	private int tipo;
	private LocalDate fchaEntrega;

	private static int numArregloNow = 100;

	public Arreglo(String codEmpleado, int tipo) {
		// de momento este no lo uso y en el otro al contruir le pongo null si no es
		// urgente
		numArreglo = numArregloNow++;
		this.codEmpleado = codEmpleado;
		this.tipo = tipo;
	}

	public Arreglo(String codEmpleado, int tipo, LocalDate fchaEntrega) {
		// arreglo urgente
		numArreglo = numArregloNow++;
		this.codEmpleado = codEmpleado;
		this.tipo = tipo;
		this.fchaEntrega = fchaEntrega;
	}

	@Override
	public String toString() {
		return "Arreglo [numArreglo=" + numArreglo + ", codEmpleado=" + codEmpleado + ", importe=" + importe
				+ ", finalizado=" + finalizado + ", tipo=" + tipo + ", fecha=" + fchaEntrega + "]";
	}

}
