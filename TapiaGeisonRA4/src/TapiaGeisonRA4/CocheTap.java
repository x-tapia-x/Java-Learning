package TapiaGeisonRA4;

import java.time.LocalTime;
import java.util.Random;

public class CocheTap {
	private String matricula, codReserva;
	private double ganancias;
	private int estado;
	private LocalTime timeReserva;

	private static final double IMPORTE_PAGAR = 0.8;
	private static Random r = new Random();
	private static int contAlquilados, contReservados;

	public CocheTap() {
	}

	public CocheTap(String matricula) {
		this.matricula = matricula;
	}

	public int estado() {
		return estado;
	}

	public String getMatricula() {
		return matricula;
	}

	public String getCodReserva() {
		return codReserva;
	}

	public static int getContAlquilados() {
		return contAlquilados;
	}

	public static int getContReservados() {
		return contReservados;
	}

	public LocalTime getTimeReseva() {
		return timeReserva;
	}

	public String reservar() {
		String cR = "";
		if (estado == 0) {
			estado = 1;
			int alea = r.nextInt(10) + 1;
			cR = matricula.substring(4, 7) + alea;
			contReservados++;
			timeReserva = LocalTime.now();
		}
		codReserva = cR;
		return cR;
	}

	public boolean alquilar(String codR) {
		if (codReserva.equals(codR)) {
			timeReserva = null;
			estado = 2;
			contAlquilados++;
			contReservados--;
			// return true;
		}
		return false;

	}

	public void liberar() {
		codReserva = "";
		estado = 0;
		timeReserva = null;
		contAlquilados--;
	}

	public double estacionar() {
		double imp = 0;
		int segundos = r.nextInt(191) + 10;
		imp = IMPORTE_PAGAR * segundos;
		ganancias += imp;
		
		// falta ponerlo a libre estado = 0; liberar();
		return imp;
	}

	@Override
	public String toString() {
		return "CocheTap [matricula=" + matricula + ", codReserva=" + codReserva + ", ganancias=" + ganancias
				+ ", estado=" + estado + ", timeReserva=" + timeReserva + "]";
	}



}
