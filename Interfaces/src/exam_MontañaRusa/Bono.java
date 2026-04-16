package exam_MontañaRusa;

public class Bono extends Entrada {

	private int multiViajes = 3;

	public Bono(String fechaNac, double altura, String tipoEntrada, double importe) {
		super(fechaNac, altura, tipoEntrada, importe);
		this.costeEntradaAdulto = 10;
		this.costeEntradaMenor = 4;
	}

	@Override
	public void pagar() {
		System.out.println("Pagando con Bono");
		if (multiViajes == 3)
			if (getEdad() < 18) {
				recaudado += costeEntradaMenor;
			} else {
				recaudado += costeEntradaAdulto;
			}
		multiViajes--;
	}

	public boolean tieneViajes() {
		return multiViajes > 0;
	}

	@Override
	public String toString() {
		return "Bono [edad=" + edad + ", altura=" + altura + ", tipoEntrada=" + tipoEntrada + ", importe=" + importe
				+ ", costeEntradaAdulto=" + costeEntradaAdulto + ", costeEntradaMenor=" + costeEntradaMenor
				+ ", multiViajes=" + multiViajes + "]";
	}
	
	
}
