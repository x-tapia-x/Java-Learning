package ejercicios.ejer05;

public class Cuadrado extends Poligono {
	private double tamLado;

	public Cuadrado(double tamLado) {
		super(4);
		this.tamLado = tamLado;
	}

	public double area() {
		return tamLado * tamLado;
	}

	public double perimetro() {
		return tamLado * 4;
	}

}
