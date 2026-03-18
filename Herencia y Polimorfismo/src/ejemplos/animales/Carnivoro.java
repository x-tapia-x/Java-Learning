/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package ejemplos.animales;

public class Carnivoro extends Animal {
	private double KgCarne;

	public Carnivoro(String n, int e, double kC) {
		super(n, e);
		KgCarne = kC;
	}

	@Override // significa que este método YA EXISTE EN EL PADRE // SOBREESCRIBE
	public String toString() {
		// String cadena=super.toString();
		// return cadena + "\nKg. Carne: "+ KgCarne;
		return "Carnivoro:\n" + super.toString() + "\nKg. Carne: " + KgCarne;
	}
}
