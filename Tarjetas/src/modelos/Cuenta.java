package modelos;

import java.time.LocalDate;

public class Cuenta {
	private int número;
	private String titular1, titular2, titular3;
	private double saldo;
	private LocalDate fecha;

	public Cuenta() {

	}

	public Cuenta(int número, String titular1, String titular2, String titular3, double saldo, LocalDate fecha) {
		this.número = número;
		this.titular1 = titular1;
		this.titular2 = titular2;
		this.titular3 = titular3;
		this.saldo = saldo;
		this.fecha = fecha;
	}

	public int getNúmero() {
		return número;
	}

	public String getTitular1() {
		return titular1;
	}

	public String getTitular2() {
		return titular2;
	}

	public String getTitular3() {
		return titular3;
	}

	public double getSaldo() {
		return saldo;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	@Override
	public String toString() {
		return "Cuenta [número=" + número + ", titular1=" + titular1 + ", titular2=" + titular2 + ", titular3="
				+ titular3 + ", saldo=" + saldo + ", fecha=" + fecha + "]";
	}



}
