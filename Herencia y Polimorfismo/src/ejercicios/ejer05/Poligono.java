package ejercicios.ejer05;

public abstract class Poligono {

	protected int lados;

	public Poligono(int lados) {
		this.lados = lados;
	}

	public abstract double area();
	public abstract double perimetro();

}
