package ejercicios.ejer03;

import java.util.HashSet;

public class Cuentón extends Cuenta {

	public Cuentón(double saldo, HashSet<String> titulares) throws crearCuentaException {
		super(saldo, titulares);
		if (saldo < 600) {
			this.cuentas = --cuentas;
			throw new crearCuentaException("Saldo no puede ser inferior a 600");
		}
		this.interes = 4;
		// this.saldo = saldo;
		// this.titulares = titulares;
	}

	@Override
	public String toString() {
		return "Cuentón [numero=" + numero + ", titulares=" + titulares + ", interes=" + interes + ", saldo=" + saldo
				+ "]";
	}

}
