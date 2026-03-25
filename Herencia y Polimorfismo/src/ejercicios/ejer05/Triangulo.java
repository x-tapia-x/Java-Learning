package ejercicios.ejer05;

public class Triangulo extends Poligono {
	private double ladoA, ladoB, ladoC, base, altura;

	public Triangulo(double ladoA, double ladoB, double ladoC, double base, double altura) {
		super(3);
		this.ladoA = ladoA;
		this.ladoB = ladoB;
		this.ladoC = ladoC;
		this.base = base;
		this.altura = altura;
	}

	public double area() {
		return (base * altura) / 2;
	}

	public double perimetro() {
		return lados * 3;
	}

}
