package ejercicios.ejer03;

import java.util.HashSet;

public class Cuenta {
	protected int numero;
	protected HashSet<String> titulares = new HashSet<String>();
	protected double interes, saldo;

	protected static int cuentas = 0;

	public Cuenta(double saldo, HashSet<String> titulares) throws crearCuentaException {
		if (titulares.size() > 3 || titulares.size() < 1) {
			throw new crearCuentaException("Numero de titulares no correcto");
		}
		this.interes = 3;
		this.saldo = saldo;
		this.numero = ++cuentas;
		this.titulares = titulares;
	}



	public int getNumero() {
		return numero;
	}



	public HashSet<String> getTitulares() {
		return titulares;
	}



	public double getInteres() {
		return interes;
	}



	public static int getCuentas() {
		return cuentas;
	}



	public double getSaldo() {
		return saldo;
	}



	@Override
	public String toString() {
		return "Cuenta [numero=" + numero + ", titulares=" + titulares + ", interes=" + interes + ", saldo=" + saldo
				+ "]";
	}

}
