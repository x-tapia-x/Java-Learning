package ejercicios.ejer01;

public class Texto extends Libro {
	private String curso;
	private Double descuento;

	public Texto(String titulo, String autor, String editorial, double precio, String curso, Double descuento) {
		super(titulo, autor, editorial, precio);
		this.curso = curso;
		this.descuento = descuento;
	}

	@Override
	public String toString() {
		return "Texto [titulo=" + titulo + ", autor=" + autor + ", editorial=" + editorial + ", precio=" + precio
				+ ", curso=" + curso + ", descuento=" + descuento + "]";
	}

}
