package modelos;

import java.time.LocalDate;

import banco.ErrorBaseDatos;

public abstract class Tarjeta {
	protected int numero, cuenta;
	protected String titular;
	protected double limite;
	protected char tipo;
	protected LocalDate caducidad;
	protected String clave;
	protected boolean bloqueada;

	public Tarjeta(int numero, int cuenta, String titular, double limite, char tipo, LocalDate caducidad,
			String clave) {
		this.numero = numero;
		this.cuenta = cuenta;
		this.titular = titular;
		this.limite = limite;
		this.tipo = tipo;
		this.caducidad = caducidad;
		this.clave = clave;
		this.bloqueada = bloqueada;
	}

	public Tarjeta(int numero, int cuenta, String titular, double limite, char tipo, LocalDate caducidad, String clave,
			boolean bloqueada) {
		super();
		this.numero = numero;
		this.cuenta = cuenta;
		this.titular = titular;
		this.limite = limite;
		this.tipo = tipo;
		this.caducidad = caducidad;
		this.clave = clave;
		this.bloqueada = bloqueada;
	}

	public abstract int sacarDinero(String contraseña, double dinero) throws ErrorBaseDatos;

	public boolean comprobarContraseña(String contraseña) {
		if (clave.equals(contraseña))
			return true;
		return false;
	};

	public boolean isBloqueada() {
		return bloqueada;
	}

	public int getNumero() {
		return numero;
	}

	public int getCuenta() {
		return cuenta;
	}

	public String getTitular() {
		return titular;
	}

	public double getLimite() {
		return limite;
	}

	public char getTipo() {
		return tipo;
	}

	public LocalDate getCaducidad() {
		return caducidad;
	}

	public String getClave() {
		return clave;
	}

	@Override
	public String toString() {
		return "Tarjeta [numero=" + numero + ", cuenta=" + cuenta + ", titular=" + titular + ", limite=" + limite
				+ ", tipo=" + tipo + ", caducidad=" + caducidad + ", clave=" + clave + ", bloqueada=" + bloqueada + "]";
	}

}
