package Ejercicios;

import java.time.LocalDate;
import java.util.Objects;

public class Usuario {
	private String nombre;
	private String password;
	private int minsConectado;

	public Usuario() {
	}

	public Usuario(String nombre, String password) {
		this.nombre = nombre;
		this.password = password;
	}

	public Usuario(String nombre, String password, int minsConectado) {
		this.nombre = nombre;
		this.password = password;
		this.minsConectado = minsConectado;
	}

	public int getMinsConectado() {
		return minsConectado;
	}

	public String getNombre() {
		return nombre;
	}

	public boolean comprobarContraseña(String passIntento) {
		if (passIntento.equals(password)) {
			return true;
		}
		return false;
	}

	@Override
	public String toString() {
		return "Usuario [nombre=" + nombre + ", password=" + password + ", minsConectado=" + minsConectado + "]";
	}

}
