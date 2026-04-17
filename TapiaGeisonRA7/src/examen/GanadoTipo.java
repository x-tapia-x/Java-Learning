package examen;

import java.util.Comparator;

public class GanadoTipo implements Comparator<Comercial> {

	@Override
	public int compare(Comercial o1, Comercial o2) {
		if (o1.totalVendido > o2.totalVendido) {
			return -1;
		}
		if (o1.totalVendido < o2.totalVendido) {
			return 1;
		}
		if (o1 instanceof SueldoFijo)
			return -1;
		return 0;
	}

}
