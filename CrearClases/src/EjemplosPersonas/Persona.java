/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package EjemplosPersonas;

public class Persona {
	private String nif;
	private int edad, numHijos;
	private char sexo;
	private boolean casado;
	private static int numPersonas = 0, bodas = 0, casados = 0;

	public Persona() {
		numPersonas++;
	}

	public Persona(char s) {
		nif = "";
		edad = 0;
		numHijos = 0;
		casado = false;
		sexo = s;
		numPersonas++;
	}

	public Persona(char s, String n, int e, int nh, boolean c) {
		nif = n;
		edad = e;
		numHijos = nh;
		sexo = s;
		casado = c;
		numPersonas++;
		if (c) {
			casados++;
		}
	}

	public void cumplirAnyos() {
		edad++;
	}

	public boolean casarse() {
		if (casado)
			return false;
		else {
			casado = true;
			bodas++;
			casados++;
			return true;
		}
	}

	public void tenerHijos(int nh) {
		numHijos = numHijos + nh;
	}

	@Override
	public String toString() {
		return "Persona{" + "nif=" + nif + ", edad=" + edad + ", numHijos=" + numHijos + ", sexo=" + sexo + ", casado="
				+ casado + '}';
	}

	public String getNif() {
		return nif;
	}

	public int getEdad() {
		return edad;
	}

	public char getSexo() {
		return sexo;
	}

	public static int getNumPersonas() {
		// un metodo que solo usa variables estáticas es statico
		return numPersonas;
	}

	public static int getNumBodas() {
		// un metodo que solo usa variables estáticas es statico
		return bodas;
	}

	public static int getNumCasados() {
		// un metodo que solo usa variables estáticas es statico
		return casados;
	}
}
