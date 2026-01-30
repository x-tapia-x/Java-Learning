package Ejer_05_Tarjetas;

import java.time.LocalDate;

public class Tarjeta {
	private int numero;
	private String titular;
	private String clave;
	private double saldo;
	private int mes, año;
	private boolean bloqueada;
	private static int pagos, recargas;
	private static int tarjetasBloqueadas;

	public Tarjeta() {

	}

	public Tarjeta(int numero, String titular, String clave, double saldo) {
		this.numero = numero;
		this.titular = titular;
		this.clave = clave;
		this.saldo = saldo;
		LocalDate fecha = LocalDate.now();
		fecha = fecha.plusYears(5);
		this.mes = fecha.getMonthValue();
		this.año = fecha.getYear();
	}

	public boolean pagar(double importe, String clave, int mes, int año) {
		if (mes == 0)
			return false;
		if (this.año < año)
			return false;
		if (this.año == año && this.mes < mes)
			return false;
		if (!this.clave.equals(clave))
			return false;
		if (bloqueada)
			return false;
		if (saldo - importe < 0)
			return false;
		saldo -= importe;
		pagos++;
		return true;
	}

	public boolean recargar(double importe, String clave, int mes, int año) {
		if (mes == 0)
			return false;
		if (this.año < año)
			return false;
		if (this.año == año && this.mes < mes)
			return false;
		if (!this.clave.equals(clave))
			return false;
		if (bloqueada)
			return false;
		saldo += importe;
		recargas++;
		return true;
	}

	public void bloquearDesbloquear() {
		bloqueada = !bloqueada;
		if (bloqueada)
			tarjetasBloqueadas++;
		else
			tarjetasBloqueadas--;
	}

	public static boolean mismaTarjeta(Tarjeta t1, Tarjeta t2) {
		return t1.titular.equals(t2.titular);
	}

	public static int getPagos() {
		return pagos;
	}

	public static int getRecargas() {
		return recargas;
	}

	private String ocultarClave(String c) {
		String cl = "";
		for (int i = 0; i < c.length(); i++) {
			cl += "*";
		}
		return cl;
	}

	public int getNumero() {
		return numero;
	}

	public static int getTarjetasBloqueadas() {
		return tarjetasBloqueadas;
	}

	public int getMes() {
		return mes;
	}

	public int getAño() {
		return año;
	}

	@Override
	public String toString() {
		return "Tarjeta [numero=" + numero + ", titular=" + titular + ", clave=" + ocultarClave(clave) + ", saldo="
				+ saldo + ", mes=" + mes + ", año=" + año + ", bloqueada=" + bloqueada + "]";
	}

}
