package modelos;

import java.time.LocalDate;

public class Debito extends Tarjeta {
	public Debito(int numero, int cuenta, String titular, String clave) {
		super(numero, cuenta, titular, 0, 'D', LocalDate.now().plusMonths(6), clave);
	}

	public Debito(int numero, int cuenta, String titular, double limite, char tipo, LocalDate caducidad, String clave,
			boolean bloqueada) {
		super(numero, cuenta, titular, limite, tipo, caducidad, clave, bloqueada);
	}

	@Override
	public int validaciónTarjeta(String contraseña, double dinero) {
		if (!comprobarContraseña(contraseña))
			return 2;
		if (isBloqueada())
			return 3;
		return 1;
	}

}
