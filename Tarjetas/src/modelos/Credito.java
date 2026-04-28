package modelos;

import java.time.LocalDate;

public class Credito extends Tarjeta {
	
	
	
	public Credito(int numero, int cuenta, String titular, double limite, String clave) {
		super(numero, cuenta, titular, limite, 'C', LocalDate.now().plusYears(1), clave);

	}

	public Credito(int numero, int cuenta, String titular, double limite, char tipo, LocalDate caducidad, String clave,
			boolean bloqueada) {
		super(numero, cuenta, titular, limite, tipo, caducidad, clave, bloqueada);
	}

	@Override
	public int validaciónTarjeta(String contraseña, double dinero) {
		if (!comprobarContraseña(contraseña))
			return 2;
		if (isBloqueada())
			return 3;
		if (dinero > limite)
			return 4;
		return 1;
	}

}
