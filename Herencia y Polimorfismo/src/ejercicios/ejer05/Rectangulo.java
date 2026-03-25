package ejercicios.ejer05;

public class Rectangulo extends Poligono {
	private double base, altura;

	public Rectangulo(double base, double altura) {
		super(4);
		this.base = base;
		this.altura = altura;
	}

	public double area() {
		return base * altura;
	}

	public double perimetro() {
		return (base + altura) * 2;
	}
}
