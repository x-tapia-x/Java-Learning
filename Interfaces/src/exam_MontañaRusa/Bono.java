package exam_MontañaRusa;

public class Bono extends Entrada {

	int multiviajes;

	public Bono(String fechaNac, double altura, String tipoEntrada, double importe, int multiviajes) {
		super(fechaNac, altura, tipoEntrada, importe);
		this.multiviajes = multiviajes;
		this.costeEntradaAdulto = 10;
		this.costeEntradaMenor = 4;
	}

}
