package exam_MontañaRusa;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Entrada implements Comparable<Entrada> {
	protected int edad;
	protected double altura;
	protected String tipoEntrada;
	protected double importe;
	protected static double recaudado;
	protected double costeEntradaAdulto = 4, costeEntradaMenor = 3;

	public Entrada(String fechaNac, double altura, String tipoEntrada, double importe) {
		super();
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("dd/LL/yyyy");
		LocalDate fechaNacimiento = LocalDate.parse(fechaNac, patron);

		// entre la más antigua y la más reciente
		this.edad = (int) ChronoUnit.YEARS.between(fechaNacimiento, LocalDate.now());
		this.altura = altura;
		this.tipoEntrada = tipoEntrada;
		this.importe = importe;
	}

	public void pagar() {
		if (this.edad < 18) {
			recaudado += costeEntradaMenor;
		}
		recaudado += costeEntradaAdulto;
		System.out.println("Pagando Normal");
	}

	public int getEdad() {
		return edad;
	}

	public double getAltura() {
		return altura;
	}

	public String getTipoEntrada() {
		return tipoEntrada;
	}

	public double getImporte() {
		return importe;
	}

	public void montarAtracción() throws GeisonTapiaException {
		if (altura >= 100 && altura <= 210) {
			pagar();
			return;
		}
		throw new GeisonTapiaException("Altura no aceptada");
	};

	@Override
	public String toString() {
		return "Entrada [edad=" + edad + ", altura=" + altura + ", tipoEntrada=" + tipoEntrada + ", importe=" + importe
				+ "]";
	}

	@Override
	public int compareTo(Entrada e2) {
		if (this.edad > e2.edad)
			return 1;
		if (this.edad == e2.edad) {
			if (this.altura > e2.altura)
				return 1;
			if (this.altura == e2.altura)
				return 0;
		}
		return -1;
	}

	public static double getRecaudado() {
		return recaudado;
	};

}
