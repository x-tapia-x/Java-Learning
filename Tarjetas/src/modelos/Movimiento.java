package modelos;

import java.time.LocalDate;

public class Movimiento {
	private int numero, tarjeta;
	private double importe;
	private LocalDate fecha;
	private boolean cargado;

	public Movimiento() {
	}

	public Movimiento(int numero, int tarjeta, boolean cargado, double importe, LocalDate fecha) {
		this.numero = numero;
		this.tarjeta = tarjeta;
		this.cargado = cargado;
		this.importe = importe;
		this.fecha = fecha;
	}

	public Movimiento(int numero, int tarjeta, boolean cargado, double importe) {
		this.numero = numero;
		this.tarjeta = tarjeta;
		this.cargado = cargado;
		this.importe = importe;
		this.fecha = LocalDate.now();
	}

	public Movimiento(int tarjeta, boolean cargado, double importe, LocalDate fecha) {
		this.numero = numero;
		this.tarjeta = tarjeta;
		this.cargado = cargado;
		this.importe = importe;
		this.fecha = fecha;
	}

	public Movimiento(int tarjeta, double importe) {
		this.tarjeta = tarjeta;
		this.importe = importe;
		this.cargado = false;
		this.fecha = LocalDate.now();
	}

	public int getNumero() {
		return numero;
	}

	public int getTarjeta() {
		return tarjeta;
	}

	public boolean isCargado() {
		return cargado;
	}

	public double getImporte() {
		return importe;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	@Override
	public String toString() {
		return "Movimiento [numero=" + numero + ", tarjeta=" + tarjeta + ", cargado=" + cargado + ", importe=" + importe
				+ ", fecha=" + fecha + "]";
	}

}
