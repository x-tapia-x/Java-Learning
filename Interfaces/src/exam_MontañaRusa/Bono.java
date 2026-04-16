package exam_MontañaRusa;

public class Bono extends Entrada {

	int multiviajes;
	int viajes = 3;

	public Bono(String fechaNac, double altura, String tipoEntrada, double importe, int multiviajes) {
		super(fechaNac, altura, tipoEntrada, importe);
		this.multiviajes = multiviajes;
		this.costeEntradaAdulto = 10;
		this.costeEntradaMenor = 4;
	}

	@Override
	public void pagar() {
		System.out.println("Pagando con Bono");
		if (viajes == 3)
			if (getEdad() < 18) {
				recaudado += costeEntradaMenor;
			} else {
				recaudado += costeEntradaAdulto;
			}
		viajes--;
	}

}
