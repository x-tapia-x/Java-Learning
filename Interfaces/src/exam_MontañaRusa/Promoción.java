package exam_MontañaRusa;

public class Promoción extends Entrada {
	String codigo;

	public Promoción(String fechaNac, double altura, String tipoEntrada, double importe, String codigo) {
		super(fechaNac, altura, tipoEntrada, importe);
		this.codigo = codigo;
		this.costeEntradaAdulto = Integer.parseInt(codigo.substring(codigo.length() - 2, codigo.length()));
	}

	@Override
	public void pagar() {
		System.out.println("Pagando con Promocion");
		recaudado += costeEntradaAdulto;
	}

	@Override
	public String toString() {
		return "Promoción [edad=" + edad + ", altura=" + altura + ", tipoEntrada=" + tipoEntrada + ", importe="
				+ importe + ", costeEntradaAdulto=" + costeEntradaAdulto + ", costeEntradaMenor=" + costeEntradaMenor
				+ ", codigo=" + codigo + "]";
	}

}
