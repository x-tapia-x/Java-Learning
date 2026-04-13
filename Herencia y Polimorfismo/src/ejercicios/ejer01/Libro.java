package ejercicios.ejer01;

public class Libro implements Comparable<Libro> {
	protected String titulo, autor, editorial;
	protected double precio;

	public Libro(String titulo, String autor, String editorial, double precio) {
		this.titulo = titulo;
		this.autor = autor;
		this.editorial = editorial;
		this.precio = precio;
	}

	@Override
	public String toString() {
		return "Libro [titulo=" + titulo + ", autor=" + autor + ", editorial=" + editorial + ", precio=" + precio + "]";
	}

	public double getPrecio() {
		return precio;
	}

	@Override
	public int compareTo(Libro l) {
		return titulo.compareTo(l.titulo);
	}

}
