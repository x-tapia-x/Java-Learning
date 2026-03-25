package ejercicios.ejer05;

public class Circulo extends Poligono {
	private double radio;
	private static final double PI = 3.14;

	public Circulo(double radio) {
		super(0);
		this.radio = radio;
	}

	public double area() {
		return PI * (radio * radio);
	}

	public double perimetro() {
		return 2 * PI * radio;
	}
}
